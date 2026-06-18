package com.example.ui.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

enum class Screen {
    Splash,
    Onboarding,
    Login,
    Register,
    Dashboard,
    Exams,
    ExamDetail, // specific exam subject list
    TopicPath, // Mathematics -> Percentage details
    QuizSolver, // AI Question Solver
    PdfUpload, // PDF Extractor
    ImportantQuestions, // AI Important Detection
    PreviousYearQuestions,
    AiAssistant, // Chat
    StudyPlanner,
    BookmarkPage,
    HistoryPage,
    LeaderboardPage,
    ProfilePage,
    SettingsPage,
    AdminPanel,
    MockTestSetup, // select mode & difficulty
    TestInterface, // active exam screen
    ResultScreen, // result statistics
    AnswerReviewScreen, // review answers block
    MistakeBookScreen,
    CurrentAffairsScreen
}

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = AppRepository(application.applicationContext)

    // --- Localization and Theme ---
    var isEnglish by mutableStateOf(true)
    var isDarkTheme by mutableStateOf(true)

    // --- Authentication Profile ---
    var userName by mutableStateOf("Sumit Sen")
    var userEmail by mutableStateOf("sumit.sen@aistudio.com")
    var userMobile by mutableStateOf("+91 98765 43210")
    var testsCount by mutableStateOf(14)
    var accuracyPercent by mutableStateOf(82)
    var averageScorePercent by mutableStateOf(78)
    var dailyStreak by mutableStateOf(7)

    // --- Navigation Flow ---
    var currentScreen by mutableStateOf(Screen.Splash)
    var selectedExamCategory by mutableStateOf("Railway")
    var selectedExamName by mutableStateOf("RRB NTPC")
    var selectedSubject by mutableStateOf("Mathematics")
    var selectedTopic by mutableStateOf("Percentage")

    // --- Room Database Flows ---
    val bookmarks: StateFlow<List<BookmarkEntity>> = repository.bookmarkDao.getAllBookmarks()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val mistakes: StateFlow<List<MistakeEntity>> = repository.mistakeDao.getAllMistakes()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val testResults: StateFlow<List<MockTestResultEntity>> = repository.mockTestResultDao.getAllResults()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val extractedPDFs: StateFlow<List<PDFEntity>> = repository.pdfDao.getAllPDFs()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val studyPlans: StateFlow<List<StudyPlanEntity>> = repository.studyPlanDao.getAllPlans()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // --- Mock Test State Machine ---
    var testMode by mutableStateOf("Practice") // "Practice" or "Exam"
    var testDifficulty by mutableStateOf("Medium") // "Easy", "Medium", "Hard"
    var activeTestQuestions by mutableStateOf<List<Question>>(emptyList())
    var currentQuestionIndex by mutableStateOf(0)
    var selectedAnswersMap by mutableStateOf<Map<String, Int>>(emptyMap()) // QuestionId -> OptionIndex SELECTED
    var bookmarkedQuestionsSet by mutableStateOf<Set<String>>(emptySet())
    var activeTestTimeElapsedSeconds by mutableStateOf(0L)
    var activeTestTimeTotalSeconds by mutableStateOf(600L) // 10 minutes default
    var lastSavedResultId by mutableStateOf(-1)
    var activeResultEntity by mutableStateOf<MockTestResultEntity?>(null)

    // --- Solver and Assistant text values ---
    var aiSolverInputQuestion by mutableStateOf("")
    var aiSolverInputOptionA by mutableStateOf("")
    var aiSolverInputOptionB by mutableStateOf("")
    var aiSolverInputOptionC by mutableStateOf("")
    var aiSolverInputOptionD by mutableStateOf("")
    var aiSolverSolvingInProgress by mutableStateOf(false)
    var aiSolverResponseText by mutableStateOf("")

    // --- AI Assistant Chat ---
    var aiAssistantPrompt by mutableStateOf("")
    var aiAssistantLoading by mutableStateOf(false)
    var aiAssistantChatLog by mutableStateOf<List<Pair<String, String>>>(
        listOf(
            "AI Assistant" to "Hello! Ask me any competitive exam questions, syllabus queries, or write 'Generate Railway MCQ' to test your knowledge!"
        )
    )

    // --- Study Planner inputs ---
    var aiStudyPlanResponse by mutableStateOf("")
    var aiStudyPlanLoading by mutableStateOf(false)

    // --- PDF Extractor inputs ---
    var pdfExtractionResultText by mutableStateOf("")
    var pdfExtractionLoading by mutableStateOf(false)

    init {
        // Load default checklist items for planner
        viewModelScope.launch {
            repository.studyPlanDao.clearPlans()
            repository.studyPlanDao.insertPlan(StudyPlanEntity(title = "Revise Percentage Short Tricks for SSC CGL", type = "Daily"))
            repository.studyPlanDao.insertPlan(StudyPlanEntity(title = "Complete Ancient Indian History Mock Quiz", type = "Daily"))
            repository.studyPlanDao.insertPlan(StudyPlanEntity(title = "Master Indus Valley dockyard concept", type = "Weekly"))
            repository.studyPlanDao.insertPlan(StudyPlanEntity(title = "Attempt SBI PO Prelims Adaptive Mock Test", type = "Weekly"))
        }
    }

    // --- Repository Access Methods ---
    fun toggleBookmark(question: Question) {
        viewModelScope.launch {
            val isAlreadyBookmarked = repository.bookmarkDao.isBookmarked(question.id)
            if (isAlreadyBookmarked) {
                repository.bookmarkDao.deleteBookmarkById(question.id)
            } else {
                val json = """
                    {"id":"${question.id}","textEn":"${question.textEn}","textBn":"${question.textBn}",
                    "optionsEn":["${question.optionsEn.joinToString("\",\"")}"],
                    "optionsBn":["${question.optionsBn.joinToString("\",\"")}"],
                    "correctIndex":${question.correctIndex},
                    "explanationEn":"${question.explanationEn}","explanationBn":"${question.explanationBn}",
                    "shortcutEn":"${question.shortcutEn}","shortcutBn":"${question.shortcutBn}",
                    "subject":"${question.subject}","topic":"${question.topic}","importance":${question.importance},"year":"${question.year}"}
                """.trimIndent()
                repository.bookmarkDao.insertBookmark(BookmarkEntity(question.id, json))
            }
        }
    }

    fun isBookmarked(questionId: String, callback: (Boolean) -> Unit) {
        viewModelScope.launch {
            val exists = repository.bookmarkDao.isBookmarked(questionId)
            callback(exists)
        }
    }

    fun solveWithAI() {
        if (aiSolverInputQuestion.isBlank()) return
        aiSolverSolvingInProgress = true
        aiSolverResponseText = ""
        viewModelScope.launch {
            val options = listOf(
                aiSolverInputOptionA,
                aiSolverInputOptionB,
                aiSolverInputOptionC,
                aiSolverInputOptionD
            )
            val result = repository.solveQuestionAI(
                questionText = aiSolverInputQuestion,
                options = options,
                isBengali = !isEnglish
            )
            aiSolverResponseText = result
            aiSolverSolvingInProgress = false
        }
    }

    fun submitAssistantPrompt() {
        if (aiAssistantPrompt.isBlank()) return
        val userPrompt = aiAssistantPrompt
        aiAssistantPrompt = ""
        aiAssistantChatLog = aiAssistantChatLog + ("User" to userPrompt)
        aiAssistantLoading = true

        viewModelScope.launch {
            val response = repository.getGeminiAIResponse(userPrompt)
            aiAssistantChatLog = aiAssistantChatLog + ("AI Assistant" to response)
            aiAssistantLoading = false
        }
    }

    fun generateStudyPlanWithAI() {
        aiStudyPlanLoading = true
        viewModelScope.launch {
            val response = repository.generateAIDevelStudyPlan(
                weakTopics = listOf("Percentage Word Problems", "Ratio Mixtures", "Indus Valley Geography", "Atmosphere Pressure Layers"),
                isBengali = !isEnglish
            )
            aiStudyPlanResponse = response
            aiStudyPlanLoading = false
        }
    }

    fun mockExtractPdfQuestions(fileName: String, sampleRawText: String) {
        pdfExtractionLoading = true
        pdfExtractionResultText = ""
        viewModelScope.launch {
            val response = repository.extractQuestionsFromPDFText(sampleRawText, !isEnglish)
            pdfExtractionResultText = response
            repository.pdfDao.insertPDF(PDFEntity(fileName = fileName, extractedQuestionsJson = response))
            pdfExtractionLoading = false
        }
    }

    fun togglePlannerTask(task: StudyPlanEntity) {
        viewModelScope.launch {
            repository.studyPlanDao.updatePlanStatus(task.id, !task.isCompleted)
        }
    }

    // --- Mock Test Execution ---
    fun startNewMockTest(category: String, topicName: String) {
        // Find static questions matching the subject/topic or pick general ones
        val matched = repository.staticQuestions.filter {
            it.topic.equals(topicName, ignoreCase = true) || it.subject.equals(topicName, ignoreCase = true)
        }
        val pool = if (matched.isNotEmpty()) matched else repository.staticQuestions
        
        activeTestQuestions = pool
        currentQuestionIndex = 0
        selectedAnswersMap = emptyMap()
        activeTestTimeElapsedSeconds = 0
        currentScreen = Screen.TestInterface
    }

    fun submitMockTest() {
        val totalQ = activeTestQuestions.size
        var correct = 0
        var wrong = 0
        var unassigned = 0

        val detailsList = mutableListOf<String>()

        activeTestQuestions.forEachIndexed { index, question ->
            val userSel = selectedAnswersMap[question.id]
            if (userSel == null) {
                unassigned++
                detailsList.add("""{"id":"${question.id}","selected":-1,"correct":${question.correctIndex}}""")
            } else if (userSel == question.correctIndex) {
                correct++
                detailsList.add("""{"id":"${question.id}","selected":$userSel,"correct":${question.correctIndex}}""")
            } else {
                wrong++
                detailsList.add("""{"id":"${question.id}","selected":$userSel,"correct":${question.correctIndex}}""")
                // Record in Mistake Book
                viewModelScope.launch {
                    val json = """
                        {"id":"${question.id}","textEn":"${question.textEn}","textBn":"${question.textBn}",
                        "optionsEn":["${question.optionsEn.joinToString("\",\"")}"],
                        "optionsBn":["${question.optionsBn.joinToString("\",\"")}"],
                        "correctIndex":${question.correctIndex},
                        "explanationEn":"${question.explanationEn}","explanationBn":"${question.explanationBn}",
                        "shortcutEn":"${question.shortcutEn}","shortcutBn":"${question.shortcutBn}",
                        "subject":"${question.subject}","topic":"${question.topic}","importance":${question.importance},"year":"${question.year}"}
                    """.trimIndent()
                    repository.mistakeDao.insertMistake(
                        MistakeEntity(
                            id = question.id,
                            questionJson = json,
                            userAnswer = if (isEnglish) question.optionsEn.getOrNull(userSel) ?: "" else question.optionsBn.getOrNull(userSel) ?: "",
                            subject = question.subject,
                            topic = question.topic
                        )
                    )
                }
            }
        }

        // Compute Marks: 2 marks per correct, -0.5 per wrong
        val maxScore = totalQ * 2.0
        val rawScore = (correct * 2.0) - (wrong * 0.5)
        val finalScore = if (rawScore < 0.0) 0.0 else rawScore

        val accuracy = if (totalQ - unassigned > 0) ((correct.toDouble() / (totalQ - unassigned)) * 100).toInt() else 0

        val level = when {
            accuracy >= 85 -> "Excellent"
            accuracy >= 70 -> "Good"
            accuracy >= 50 -> "Average"
            else -> "Needs Improvement"
        }

        val answersJson = "[" + detailsList.joinToString(",") + "]"

        val resultEntity = MockTestResultEntity(
            testTitle = "$selectedExamName - $selectedTopic Mock Test",
            examCategory = selectedExamCategory,
            totalDurationSeconds = activeTestTimeTotalSeconds,
            timeTakenSeconds = activeTestTimeElapsedSeconds,
            totalQuestions = totalQ,
            correctAnswers = correct,
            wrongAnswers = wrong,
            unattemptedQuestions = unassigned,
            scoreObtained = finalScore,
            maxScore = maxScore,
            feedback = level,
            answersJson = answersJson
        )

        // Increment cumulative stats
        testsCount += 1
        dailyStreak += 1

        viewModelScope.launch {
            repository.mockTestResultDao.insertResult(resultEntity)
            activeResultEntity = resultEntity
            currentScreen = Screen.ResultScreen
        }
    }
}
