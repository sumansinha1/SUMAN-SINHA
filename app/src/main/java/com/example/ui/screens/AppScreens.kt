package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.BookmarkEntity
import com.example.data.MistakeEntity
import com.example.data.Question
import com.example.data.StudyPlanEntity
import com.example.ui.theme.ColorError
import com.example.ui.theme.ColorSuccess
import com.example.ui.theme.ColorWarning
import com.example.ui.viewmodel.MainViewModel
import com.example.ui.viewmodel.Screen
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.json.JSONArray
import org.json.JSONObject

// ==========================================
// SPLASH SCREEN
// ==========================================
@Composable
fun SplashScreenView(viewModel: MainViewModel) {
    var animStart by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        animStart = true
        delay(2000)
        viewModel.currentScreen = Screen.Onboarding
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.background,
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.2f),
                        MaterialTheme.colorScheme.background
                    )
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(90.dp)
                    .background(
                        Brush.linearGradient(
                            colors = listOf(
                                MaterialTheme.colorScheme.primary,
                                MaterialTheme.colorScheme.secondary
                            )
                        ), RoundedCornerShape(24.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    Icons.Default.School,
                    contentDescription = "Logo",
                    tint = Color.White,
                    modifier = Modifier.size(54.dp)
                )
            }
            Spacer(modifier = Modifier.height(20.dp))
            Text(
                text = "AI Exam Ecosystem",
                fontWeight = FontWeight.Bold,
                fontSize = 28.sp,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = "Next-Gen Competitive Prep Platform",
                fontSize = 12.sp,
                fontWeight = FontWeight.Light,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
            )
            Spacer(modifier = Modifier.height(48.dp))
            CircularProgressIndicator(
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(28.dp),
                strokeWidth = 3.dp
            )
        }
    }
}

// ==========================================
// ONBOARDING SCREEN
// ==========================================
@Composable
fun OnboardingScreenView(viewModel: MainViewModel) {
    var pageIndex by remember { mutableStateOf(0) }
    val maxPage = 4

    val titles = listOf(
        "Welcome to AI Competitive Exam Platform",
        "AI Question Solver",
        "PDF Question Extraction",
        "Smart Mock Tests",
        "Performance Analytics"
    )

    val descriptions = listOf(
        "Combine the powers of Testbook, Adda247, Oliveboard, and Physics Wallah with custom AI recommendations in English & Bengali.",
        "Stuck on a tricky math or history problem? Type it or input options, and let our custom AI Solver explain details in seconds.",
        "Upload study PDFs or exam question sheets. Our built-in OCR/AI detects structures and converts them to digital mock tests.",
        "Attempt highly adaptive quizzes matched to your exact speed and weak subjects. Dynamic timers prepare you for the real deal.",
        "Deep metrics, completion visualizers, streak trackers, and custom Mistake Books highlight precise topics for improvement."
    )

    val icons = listOf(
        Icons.Default.School,
        Icons.Default.AutoAwesome,
        Icons.Default.UploadFile,
        Icons.Default.Assignment,
        Icons.Default.QueryStats
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(24.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Top skips
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                TextButton(
                    onClick = { viewModel.currentScreen = Screen.Login },
                    modifier = Modifier.testTag("onboarding_skip_button")
                ) {
                    Text("Skip", color = MaterialTheme.colorScheme.primary)
                }
            }

            // Body Card
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier.weight(1f)
            ) {
                Box(
                    modifier = Modifier
                        .size(120.dp)
                        .background(
                            MaterialTheme.colorScheme.primary.copy(alpha = 0.12f),
                            CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icons[pageIndex],
                        contentDescription = "Onboarding Icon",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(56.dp)
                    )
                }
                Spacer(modifier = Modifier.height(32.dp))
                Text(
                    text = titles[pageIndex],
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 8.dp)
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = descriptions[pageIndex],
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.65f),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }

            // Footer Dot Indicator & Buttons
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    horizontalArrangement = Arrangement.Center,
                    modifier = Modifier.padding(bottom = 24.dp)
                ) {
                    repeat(titles.size) { index ->
                        Box(
                            modifier = Modifier
                                .padding(4.dp)
                                .size(height = 8.dp, width = if (index == pageIndex) 20.dp else 8.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .background(
                                    if (index == pageIndex) MaterialTheme.colorScheme.primary
                                    else MaterialTheme.colorScheme.onBackground.copy(alpha = 0.2f)
                                )
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (pageIndex > 0) {
                        OutlinedButton(
                            onClick = { pageIndex-- },
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text("Back")
                        }
                    } else {
                        Spacer(modifier = Modifier.width(1.dp))
                    }

                    Button(
                        onClick = {
                            if (pageIndex < maxPage) {
                                pageIndex++
                            } else {
                                viewModel.currentScreen = Screen.Login
                            }
                        },
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.testTag("onboarding_next_button")
                    ) {
                        Text(if (pageIndex == maxPage) "Get Started" else "Next")
                    }
                }
            }
        }
    }
}

// ==========================================
// LOGIN & REGISTER
// ==========================================
@Composable
fun LoginScreenView(viewModel: MainViewModel) {
    var isRegisterState by remember { mutableStateOf(viewModel.currentScreen == Screen.Register) }
    
    LaunchedEffect(viewModel.currentScreen) {
        isRegisterState = (viewModel.currentScreen == Screen.Register)
    }

    var emailInput by remember { mutableStateOf("") }
    var phoneInput by remember { mutableStateOf("") }
    var userNameInput by remember { mutableStateOf("") }
    var passwordInput by remember { mutableStateOf("") }
    var loginTab by remember { mutableStateOf(0) } // 0: Email/Password, 1: Mobile OTP

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(72.dp)
                    .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.12f), RoundedCornerShape(16.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    Icons.Default.School,
                    contentDescription = "Logo",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(40.dp)
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = if (isRegisterState) "Create Account" else "Welcome Back",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = "Premium AI Competitive Exam Platform",
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f),
                modifier = Modifier.padding(bottom = 24.dp)
            )

            // Tabs for Login method
            TabRow(
                selectedTabIndex = loginTab,
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .padding(bottom = 16.dp)
            ) {
                Tab(selected = loginTab == 0, onClick = { loginTab = 0 }) {
                    Text("Email Pass", modifier = Modifier.padding(12.dp), fontSize = 13.sp)
                }
                Tab(selected = loginTab == 1, onClick = { loginTab = 1 }) {
                    Text("OTP Login", modifier = Modifier.padding(12.dp), fontSize = 13.sp)
                }
            }

            if (isRegisterState) {
                OutlinedTextField(
                    value = userNameInput,
                    onValueChange = { userNameInput = it },
                    label = { Text("Full Name") },
                    leadingIcon = { Icon(Icons.Default.Person, contentDescription = null) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp),
                    shape = RoundedCornerShape(12.dp)
                )
            }

            if (loginTab == 0) {
                OutlinedTextField(
                    value = emailInput,
                    onValueChange = { emailInput = it },
                    label = { Text("Email Address") },
                    leadingIcon = { Icon(Icons.Default.Email, contentDescription = null) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp),
                    shape = RoundedCornerShape(12.dp),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
                )
                OutlinedTextField(
                    value = passwordInput,
                    onValueChange = { passwordInput = it },
                    label = { Text("Password") },
                    leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null) },
                    visualTransformation = PasswordVisualTransformation(),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp),
                    shape = RoundedCornerShape(12.dp),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password)
                )
            } else {
                OutlinedTextField(
                    value = phoneInput,
                    onValueChange = { phoneInput = it },
                    label = { Text("Mobile Number") },
                    leadingIcon = { Icon(Icons.Default.Phone, contentDescription = null) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp),
                    shape = RoundedCornerShape(12.dp),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone)
                )
                Text(
                    text = "A 6-digit verification code will be sent via SMS.",
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f),
                    modifier = Modifier
                        .align(Alignment.Start)
                        .padding(bottom = 16.dp, start = 4.dp)
                )
            }

            Button(
                onClick = {
                    if (isRegisterState) {
                        if (userNameInput.isNotBlank()) viewModel.userName = userNameInput
                        if (emailInput.isNotBlank()) viewModel.userEmail = emailInput
                    }
                    viewModel.currentScreen = Screen.Dashboard
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .testTag("login_submit_button"),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(if (isRegisterState) "Sign Up" else "Login to Dashboard")
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Google Login Simulation
            OutlinedButton(
                onClick = {
                    viewModel.userName = "Google Scholar"
                    viewModel.userEmail = "google.scholar@gmail.com"
                    viewModel.currentScreen = Screen.Dashboard
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Star, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Continue with Google")
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            TextButton(onClick = {
                if (isRegisterState) {
                    viewModel.currentScreen = Screen.Login
                } else {
                    viewModel.currentScreen = Screen.Register
                }
            }) {
                Text(
                    if (isRegisterState) "Already have an account? Login"
                    else "Don't have an account? Sign Up"
                )
            }
        }
    }
}

// ==========================================
// CUSTOM CANVAS PERFORMANCE PIE CHART
// ==========================================
@Composable
fun DashboardPieChart(
    isEnglish: Boolean,
    correct: Float = 74f,
    wrong: Float = 16f,
    skipped: Float = 10f
) {
    val total = correct + wrong + skipped
    val correctAngle = (correct / total) * 360f
    val wrongAngle = (wrong / total) * 360f
    val skippedAngle = (skipped / total) * 360f

    GlassCard(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = if (isEnglish) "Mock Exam Performance Breakdown" else "মক টেস্টের ফলাফল অনুপাত বিশ্লেষণ",
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 12.dp)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(24.dp)
                ) {
                // Interactive pie arc rendering using Canvas
                Canvas(
                    modifier = Modifier
                        .size(80.dp)
                        .padding(4.dp)
                ) {
                    var startAngle = -90f

                    // Correct slice (Green)
                    drawArc(
                        color = Color(0xFF10B981),
                        startAngle = startAngle,
                        sweepAngle = correctAngle,
                        useCenter = true
                    )
                    startAngle += correctAngle

                    // Wrong slice (Red)
                    drawArc(
                        color = Color(0xFFEF4444),
                        startAngle = startAngle,
                        sweepAngle = wrongAngle,
                        useCenter = true
                    )
                    startAngle += wrongAngle

                    // Skipped slice (Orange)
                    drawArc(
                        color = Color(0xFFF59E0B),
                        startAngle = startAngle,
                        sweepAngle = skippedAngle,
                        useCenter = true
                    )
                }

                Column(
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(10.dp)
                                .background(Color(0xFF10B981), CircleShape)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = if (isEnglish) "Correct (74%)" else "সদর্থক উত্তরসমূহ (৭৪%)",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(10.dp)
                                .background(Color(0xFFEF4444), CircleShape)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = if (isEnglish) "Wrong (16%)" else "ভুল উত্তরসমূহ (১৬%)",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(10.dp)
                                .background(Color(0xFFF59E0B), CircleShape)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = if (isEnglish) "Skipped (10%)" else "এড়িয়ে যাওয়া (১০%)",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
        }
    }
}

// ==========================================
// HOME DASHBOARD VIEW
// ==========================================
@Composable
fun DashboardScreenView(viewModel: MainViewModel) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        // Welcoming Greeting
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = if (viewModel.isEnglish) "Welcome, ${viewModel.userName}! 👋" else "স্বাগতম, ${viewModel.userName}! 👋",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = if (viewModel.isEnglish) "Let's crack your dream exam today." else "আজকে আপনার স্বপ্নের পরীক্ষার প্রস্তুতি শুরু করুন।",
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
                )
            }
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.15f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Person, contentDescription = "Profile", tint = MaterialTheme.colorScheme.primary)
            }
        }

        // KPI Grid (2x2)
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // Card 1: Total Tests
                GlassCard(
                    modifier = Modifier.weight(1f)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Total Tests", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f))
                            Text("📝", fontSize = 16.sp)
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("${viewModel.testsCount}", fontSize = 24.sp, fontWeight = FontWeight.Black)
                    }
                }
                // Card 2: Accuracy
                GlassCard(
                    modifier = Modifier.weight(1f)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Accuracy %", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f))
                            Text("🎯", fontSize = 16.sp)
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("${viewModel.accuracyPercent}%", fontSize = 24.sp, fontWeight = FontWeight.Black, color = MaterialTheme.colorScheme.secondary)
                    }
                }
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // Card 3: Best Score
                GlassCard(
                    modifier = Modifier.weight(1f)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Best Score", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f))
                            Text("🏆", fontSize = 16.sp)
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("492", fontSize = 24.sp, fontWeight = FontWeight.Black, color = ColorSuccess)
                    }
                }
                // Card 4: Streak
                GlassCard(
                    modifier = Modifier.weight(1f)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Streak", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f))
                            Text("🔥", fontSize = 16.sp)
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("${viewModel.dailyStreak} d", fontSize = 24.sp, fontWeight = FontWeight.Black, color = ColorWarning)
                    }
                }
            }
        }

        // Active Mock Test gradient banner
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            shape = RoundedCornerShape(24.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.15f))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.linearGradient(
                            colors = listOf(
                                Color(0xFF1E40AF), // Blue
                                Color(0xFF6D28D9)  // Purple
                            )
                        )
                    )
                    .padding(20.dp)
            ) {
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(Color.White.copy(alpha = 0.2f))
                                .padding(horizontal = 10.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = "ACTIVE MOCK TEST",
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                        Text(
                            text = "24m left",
                            fontSize = 11.sp,
                            color = Color.White.copy(alpha = 0.8f)
                        )
                    }
                    
                    Spacer(modifier = Modifier.height(12.dp))
                    
                    Text(
                        text = "Railway RRB NTPC",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Text(
                        text = "Full length Mock #07",
                        fontSize = 14.sp,
                        color = Color.White.copy(alpha = 0.9f)
                    )
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Progress", fontSize = 11.sp, fontWeight = FontWeight.Medium, color = Color.White)
                        Text("72%", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    }
                    
                    Spacer(modifier = Modifier.height(4.dp))
                    
                    // Progress Bar
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(6.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.2f))
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(0.72f)
                                .fillMaxHeight()
                                .clip(CircleShape)
                                .background(Color.White)
                        )
                    }
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    Button(
                        onClick = {
                            viewModel.selectedExamName = "RRB NTPC"
                            viewModel.currentScreen = Screen.MockTestSetup
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.White,
                            contentColor = Color(0xFF1E40AF)
                        ),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(44.dp)
                    ) {
                        Text(
                            text = "Resume Test",
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )
                    }
                }
            }
        }

        // Interactive Analytics Section (Weekly canvas graph)
        Text(
            text = if (viewModel.isEnglish) "Performance Metrics & Analytics" else "পারফরম্যান্স মেট্রিক্স ও বিশ্লেষণ",
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        
        GlassCard(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (viewModel.isEnglish) "Weekly Preparation Hours" else "সাপ্তাহিক প্রস্তুতির সময় (ঘন্টা)",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = if (viewModel.isEnglish) "Avg: 4.8 hrs" else "গড়: ৪.৮ ঘন্টা",
                        fontSize = 11.sp,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))
                // Draw a beautiful custom Bar Chart representing days of the week
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(80.dp),
                    horizontalArrangement = Arrangement.SpaceAround,
                    verticalAlignment = Alignment.Bottom
                ) {
                    val daysEn = listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun")
                    val daysBn = listOf("সোম", "মঙ্গল", "বুধ", "বৃহ", "শুক্র", "শনি", "রবি")
                    val days = if (viewModel.isEnglish) daysEn else daysBn
                    val levels = listOf(0.4f, 0.7f, 0.3f, 0.9f, 0.6f, 0.8f, 0.5f)

                    days.forEachIndexed { i, day ->
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Box(
                                modifier = Modifier
                                    .width(16.dp)
                                    .fillMaxHeight(levels[i])
                                    .background(
                                        Brush.verticalGradient(
                                            colors = listOf(
                                                MaterialTheme.colorScheme.primary,
                                                MaterialTheme.colorScheme.secondary
                                            )
                                        ), RoundedCornerShape(topStart = 4.dp, topEnd = 4.dp)
                                    )
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(day, fontSize = 9.sp, color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f))
                        }
                    }
                }
            }
        }

        // Beautiful custom-drawn canvas Pie Chart showing Correct, Wrong, Skipped Breakdown
        DashboardPieChart(isEnglish = viewModel.isEnglish)

        // Section: Continue Learning
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = if (viewModel.isEnglish) "Recommended Topics" else "পরামর্শমূলক চ্যাপ্টার",
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
            TextButton(onClick = { viewModel.currentScreen = Screen.Exams }) {
                Text(if (viewModel.isEnglish) "See All" else "সব দেখুন")
            }
        }

        // Horizontal Grid of Top prep tracks
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            val recommends = listOf(
                Pair("Mathematics", "Percentage"),
                Pair("History", "Indus Valley"),
                Pair("Mathematics", "Ratio & Proportion"),
                Pair("Geography", "Atmosphere"),
                Pair("Mathematics", "Profit & Loss")
            )

            recommends.forEach { (sub, top) ->
                GlassCard(
                    modifier = Modifier
                        .width(180.dp)
                        .clickable {
                            viewModel.selectedSubject = sub
                            viewModel.selectedTopic = top
                            viewModel.currentScreen = Screen.TopicPath
                        }
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(24.dp)
                                    .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.15f), CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Default.Book, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(12.dp))
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(getSubjectDisplayName(sub, viewModel.isEnglish), fontSize = 11.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(getTopicDisplayName(top, viewModel.isEnglish), fontSize = 14.sp, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                        Spacer(modifier = Modifier.height(12.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Mock Stats: High", fontSize = 9.sp, color = ColorSuccess)
                            Icon(Icons.Default.ArrowForward, null, modifier = Modifier.size(12.dp))
                        }
                    }
                }
            }
        }

        // AI Recommendations banner Card
        GlassCard(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.08f))
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .background(MaterialTheme.colorScheme.primary, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.AutoAwesome, null, tint = Color.White)
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (viewModel.isEnglish) "AI Suggestion" else "এআই সাজেসশন",
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = if (viewModel.isEnglish) 
                            "Your parameters indicate slight weakness in Mathematics Ratio & Proportion. Solve AI Similar Questions now!" 
                            else "দুধ ও জলের মিশ্রণ সংক্রান্ত অনুপাত চ্যাপ্টারে দুর্বলতা দেখা যাচ্ছে। এআই অনুরূপ প্রশ্ন সমাধান করুন!",
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.8f)
                    )
                }
            }
        }

        // Section: Popular Exams
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = if (viewModel.isEnglish) "Popular Exams" else "জনপ্রিয় পরীক্ষা সমূহ",
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
            TextButton(onClick = { viewModel.currentScreen = Screen.Exams }) {
                Text(if (viewModel.isEnglish) "See All" else "সব দেখুন", color = MaterialTheme.colorScheme.primary)
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            val examCats = listOf(
                Triple(if (viewModel.isEnglish) "Railway" else "রেলওয়ে", "🚂", "Railway"),
                Triple(if (viewModel.isEnglish) "Banking" else "ব্যাংকিং", "🏦", "Banking"),
                Triple(if (viewModel.isEnglish) "SSC & Police" else "এসএসসি ও পুলিশ", "👮", "SSC"),
                Triple(if (viewModel.isEnglish) "Defence" else "ডিফেন্স", "🛡️", "Defence")
            )

            examCats.forEach { (label, emoji, categoryKey) ->
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .clickable {
                            viewModel.selectedExamCategory = categoryKey
                            viewModel.currentScreen = Screen.Exams
                        },
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    GlassCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(1f),
                        borderStroke = BorderStroke(1.dp, MaterialTheme.colorScheme.onSurface.copy(alpha = 0.08f))
                    ) {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(emoji, fontSize = 24.sp)
                        }
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = label,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                        textAlign = TextAlign.Center,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }

        // Grids: Weak vs Strong Subjects
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(modifier = Modifier.weight(1f)) {
                GlassCard(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(modifier = Modifier.size(8.dp).background(ColorError, CircleShape))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = if (viewModel.isEnglish) "Weak Subjects" else "দুর্বল বিষয়সমূহ",
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = if (viewModel.isEnglish) "• History (Syllabus/MCQ)" else "• ইতিহাস (সিলেবাস ও এমসিকিউ)",
                            fontSize = 11.sp,
                            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.8f)
                        )
                        Text(
                            text = if (viewModel.isEnglish) "• Geography (Map/Climate)" else "• ভূগোল (মানচিত্র ও জলবায়ু)",
                            fontSize = 11.sp,
                            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.8f)
                        )
                    }
                }
            }
            Box(modifier = Modifier.weight(1f)) {
                GlassCard(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(modifier = Modifier.size(8.dp).background(ColorSuccess, CircleShape))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = if (viewModel.isEnglish) "Strong Subjects" else "দক্ষ বিষয়সমূহ",
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = if (viewModel.isEnglish) "• Mathematics (Aptitude)" else "• গণিত (দক্ষতা ও শর্টকাট)",
                            fontSize = 11.sp,
                            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.8f)
                        )
                        Text(
                            text = if (viewModel.isEnglish) "• Reasoning (Logical Quiz)" else "• রিজনিং (লজিক্যাল পাজল)",
                            fontSize = 11.sp,
                            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.8f)
                        )
                    }
                }
            }
        }
    }
}

// ==========================================
// EXAMS LIST PAGE & TOPIC PATHWAY
// ==========================================
@Composable
fun ExamsScreenView(viewModel: MainViewModel) {
    val examCategories = listOf("Railway", "SSC", "Banking", "Defence", "State Exams")
    val subItems = mapOf(
        "Railway" to listOf("RRB NTPC", "Group D", "ALP", "Technician"),
        "SSC" to listOf("SSC CGL", "SSC CHSL", "SSC GD", "MTS"),
        "Banking" to listOf("IBPS PO", "SBI Clerk", "IBPS Clerk", "SBI PO"),
        "Defence" to listOf("NDA", "CDS", "Agniveer"),
        "State Exams" to listOf("WBCS (West Bengal)", "WB Police Constable", "State Food SI")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text(
            text = if (viewModel.isEnglish) "Select Competitive Exam" else "পরীক্ষার ক্যাটাগরি নির্বাচন করুন",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            examCategories.forEach { category ->
                val isSelected = viewModel.selectedExamCategory == category
                FilterChip(
                    selected = isSelected,
                    onClick = { viewModel.selectedExamCategory = category },
                    label = { Text(category) },
                    modifier = Modifier.testTag("exam_chip_${category.lowercase()}")
                )
            }
        }

        Text(
            text = "Active Prep Streams for ${viewModel.selectedExamCategory}",
            fontWeight = FontWeight.SemiBold,
            fontSize = 14.sp,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.61f),
            modifier = Modifier.padding(bottom = 12.dp)
        )

        subItems[viewModel.selectedExamCategory]?.forEach { examName ->
            GlassCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp)
                    .clickable {
                        viewModel.selectedExamName = examName
                        viewModel.currentScreen = Screen.ExamDetail
                    }
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.1f), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Default.Book, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp))
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(examName, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                            Text("Full Syllabus & Custom AI Mock Tests", fontSize = 11.sp, color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f))
                        }
                    }
                    Icon(Icons.Default.ChevronRight, null, tint = MaterialTheme.colorScheme.primary)
                }
            }
        }
    }
}

// Localized display name helpers for dynamic syllabus rendering
fun getSubjectDisplayName(subject: String, isEnglish: Boolean): String {
    if (isEnglish) return subject
    return when (subject) {
        "Mathematics", "Numerical Ability", "Elementary Mathematics", "Quantitative Aptitude", "Arithmetic", "Numerical & Mathematical Ability" -> "গণিত ও যোগ্যতা (Mathematics)"
        "General Awareness", "General Knowledge", "General Studies", "General GK", "General Knowledge (GK)" -> "সাধারণ জ্ঞান ও সচেতনতা (GK/Awareness)"
        "General Science", "Basic Science & Engineering", "General Science & Physics", "Science" -> "সাধারণ বিজ্ঞান (Science)"
        "General Intelligence & Reasoning", "Reasoning Ability", "Reasoning", "General Intelligence" -> "রিজনিং ও বুদ্ধিমত্তা (Reasoning)"
        "History", "History of India", "Ancient History" -> "ইতিহাস (History)"
        "Geography", "Geography of India" -> "ভূগোল (Geography)"
        "Polity", "Indian Polity" -> "রাষ্ট্রবিজ্ঞান ও সংবিধান (Polity)"
        "Banking Awareness" -> "ব্যাংকিং সচেতনতা (Banking Awareness)"
        "English", "English Language", "General English", "English Language & Comprehension" -> "ইংরেজি ভাষা ও ব্যাকরণ (English)"
        else -> subject
    }
}

fun getTopicDisplayName(topic: String, isEnglish: Boolean): String {
    if (isEnglish) return topic
    return when (topic) {
        "Percentage" -> "শতকরা (Percentage)"
        "Ratio & Proportion" -> "অনুপাত ও সমানুপাত (Ratio & Proportion)"
        "Profit & Loss" -> "লাভ ও ক্ষতি (Profit & Loss)"
        "Simple Interest" -> "সরল সুদ (Simple Interest)"
        "Time & Work" -> "সময় ও কার্য (Time & Work)"
        "Indus Valley" -> "সিন্ধু সভ্যতা (Indus Valley)"
        "Atmosphere" -> "বায়ুমণ্ডলের স্তরসমূহ (Atmosphere Layers)"
        "Current Affairs" -> "সাম্প্রতিক ঘটনাবলী (Current Affairs)"
        "Blood Relations" -> "রক্তের সম্পর্ক (Blood Relations)"
        "Syllogism" -> "লজিক্যাল সিললিজম (Syllogism)"
        "Banking Terms" -> "ব্যাংকিং পরিভাষা (Banking Terms)"
        "Ancient History" -> "প্রাচীন ভারতের ইতিহাস (Ancient History)"
        "Cells & Life" -> "কোষ ও জীবন বিজ্ঞান (Cells & Life)"
        "Vocabulary" -> "ইংরেজি শব্দভাণ্ডার (Vocabulary)"
        "Indian Rivers" -> "ভারতের নদনদী (Indian Rivers)"
        "Physics" -> "পদার্থবিজ্ঞান (Physics)"
        "Indian Constitution" -> "ভারতীয় সংবিধান (Indian Constitution)"
        else -> topic
    }
}

@Composable
fun ExamDetailScreenView(viewModel: MainViewModel) {
    // Comprehensive dynamic syllabus structure covering all 19 competitive exams
    val structureMap = mapOf(
        "RRB NTPC" to listOf(
            "Mathematics" to listOf("Percentage", "Ratio & Proportion", "Profit & Loss", "Time & Work", "Simple Interest"),
            "General Awareness" to listOf("Indus Valley", "Atmosphere", "Current Affairs", "Indian Rivers"),
            "General Intelligence & Reasoning" to listOf("Blood Relations", "Syllogism")
        ),
        "Group D" to listOf(
            "Mathematics" to listOf("Percentage", "Profit & Loss", "Time & Work"),
            "General Science" to listOf("Physics", "Cells & Life"),
            "General Awareness" to listOf("Indian Rivers", "Current Affairs"),
            "Reasoning" to listOf("Blood Relations")
        ),
        "ALP" to listOf(
            "Mathematics" to listOf("Simple Interest", "Ratio & Proportion", "Percentage"),
            "General Science" to listOf("Physics", "Cells & Life")
        ),
        "Technician" to listOf(
            "Mathematics" to listOf("Time & Work", "Ratio & Proportion"),
            "General Science" to listOf("Physics")
        ),
        "SSC CGL" to listOf(
            "Quantitative Aptitude" to listOf("Percentage", "Ratio & Proportion", "Profit & Loss", "Simple Interest", "Time & Work"),
            "General English" to listOf("Vocabulary"),
            "General Intelligence" to listOf("Blood Relations", "Syllogism"),
            "General Awareness" to listOf("Ancient History", "Indian Constitution", "Indian Rivers")
        ),
        "SSC CHSL" to listOf(
            "Quantitative Aptitude" to listOf("Percentage", "Profit & Loss"),
            "General English" to listOf("Vocabulary"),
            "General Intelligence" to listOf("Blood Relations")
        ),
        "SSC GD" to listOf(
            "Elementary Mathematics" to listOf("Percentage", "Ratio & Proportion"),
            "English" to listOf("Vocabulary"),
            "General Knowledge" to listOf("Indian Rivers", "Ancient History")
        ),
        "MTS" to listOf(
            "Numerical & Mathematical Ability" to listOf("Percentage", "Ratio & Proportion"),
            "English Language & Comprehension" to listOf("Vocabulary")
        ),
        "IBPS PO" to listOf(
            "Quantitative Aptitude" to listOf("Percentage", "Ratio & Proportion", "Profit & Loss", "Simple Interest"),
            "Reasoning Ability" to listOf("Syllogism"),
            "Banking Awareness" to listOf("Banking Terms")
        ),
        "SBI PO" to listOf(
            "Quantitative Aptitude" to listOf("Percentage", "Simple Interest", "Profit & Loss"),
            "Reasoning" to listOf("Syllogism"),
            "Banking Awareness" to listOf("Banking Terms")
        ),
        "SBI Clerk" to listOf(
            "Numerical Ability" to listOf("Percentage", "Profit & Loss"),
            "Reasoning" to listOf("Blood Relations"),
            "Banking Awareness" to listOf("Banking Terms")
        ),
        "IBPS Clerk" to listOf(
            "Quantitative Aptitude" to listOf("Ratio & Proportion", "Profit & Loss"),
            "Reasoning" to listOf("Blood Relations", "Syllogism")
        ),
        "NDA" to listOf(
            "Mathematics" to listOf("Ratio & Proportion"),
            "General Ability Test" to listOf("Physics", "Indian Constitution", "Vocabulary")
        ),
        "CDS" to listOf(
            "Elementary Mathematics" to listOf("Simple Interest", "Time & Work"),
            "English" to listOf("Vocabulary"),
            "General Knowledge" to listOf("Indian Constitution", "Cells & Life")
        ),
        "Agniveer" to listOf(
            "Mathematics" to listOf("Percentage"),
            "General Science" to listOf("Physics", "Cells & Life"),
            "General GK" to listOf("Indian Rivers")
        ),
        "WBCS (West Bengal)" to listOf(
            "Arithmetic" to listOf("Percentage", "Ratio & Proportion", "Simple Interest", "Profit & Loss"),
            "History of India" to listOf("Indus Valley", "Ancient History"),
            "Geography of India" to listOf("Atmosphere", "Indian Rivers"),
            "Indian Polity" to listOf("Indian Constitution")
        ),
        "WB Police Constable" to listOf(
            "Elementary Mathematics" to listOf("Percentage", "Profit & Loss", "Time & Work"),
            "General Studies" to listOf("Ancient History", "Indian Rivers", "Physics")
        ),
        "State Food SI" to listOf(
            "Arithmetic" to listOf("Percentage", "Ratio & Proportion", "Profit & Loss", "Simple Interest", "Time & Work"),
            "General Studies" to listOf("Indian Constitution", "Atmosphere", "Indian Rivers", "Current Affairs")
        )
    )

    val structure = structureMap[viewModel.selectedExamName] ?: listOf(
        "Mathematics" to listOf("Percentage", "Ratio & Proportion", "Profit & Loss"),
        "General Knowledge (GK)" to listOf("Indus Valley", "Atmosphere", "Current Affairs")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(bottom = 16.dp)
        ) {
            IconButton(onClick = { viewModel.currentScreen = Screen.Exams }) {
                Icon(Icons.Default.ArrowBack, "Back")
            }
            Text(
                text = "${viewModel.selectedExamName} " + (if (viewModel.isEnglish) "Prep Hub" else "প্রস্তুতি হাব"),
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }

        structure.forEach { (subject, topics) ->
            Text(
                text = getSubjectDisplayName(subject, viewModel.isEnglish),
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(vertical = 8.dp)
            )

            topics.forEach { topic ->
                GlassCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp)
                        .clickable {
                            viewModel.selectedSubject = subject
                            viewModel.selectedTopic = topic
                            viewModel.currentScreen = Screen.TopicPath
                        }
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = getTopicDisplayName(topic, viewModel.isEnglish),
                            fontWeight = FontWeight.Medium,
                            fontSize = 14.sp
                        )
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = if (viewModel.isEnglish) "Study Pathway" else "অধ্যয়ন পথ",
                                fontSize = 11.sp,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Icon(
                                imageVector = Icons.Default.ChevronRight,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

// Pathway Screen representing: Concept Learn -> Important -> Prev Year -> Adaptive Mock
@Composable
fun TopicPathwayScreenView(viewModel: MainViewModel) {
    val coroutineScope = rememberCoroutineScope()
    var conceptExpanded by remember { mutableStateOf(false) }

    val conceptTextEn = when (viewModel.selectedTopic) {
        "Percentage" -> "A percentage is a number represented as a fraction of 100. It is calculated by dividing the value by the total and multiplying by 100. Formula: % = (Part / Whole) * 100. To increase/decrease a cost with r%, consumption variation calculations use r / (100 ± r) * 100 % to keep total expenditure constant."
        "Ratio & Proportion" -> "A ratio compares values by division. Product of extremes matches product of means for proportions: a/b = c/d implies ad = bc. For mixture problems, find parts representation relative to overall quantities before adding ingredients."
        "Atmosphere" -> "The human biosphere is shielded by layers: Troposphere (where we live), Stratosphere (holds Ozone layer absorbing UV rays), Mesosphere (burns meteors), and Ionosphere (medium for high-freq radio communication)."
        "Indus Valley" -> "Harappan ruins dating back to 2500 BCE demonstrate phenomenal urban city planning, burnt brick houses, drainage lattices, and marine shipping docks in Lothal, connectable directly to old marine pathways."
        else -> "Concepts for ${viewModel.selectedTopic}: Standard formulas, high-yield summaries, and previous questions help you master the material systematically. Tap into AI Solver to generate custom queries!"
    }

    val conceptTextBn = when (viewModel.selectedTopic) {
        "Percentage" -> "শতকরা বা শতকরা হার হলো ১০০ এর ভগ্নাংশ হিসেবে প্রকাশিত একটি সংখ্যা। বৃদ্ধি বা হ্রাসের সূত্র: (r / (১০০ ± r)) * ১০০ %। এই নিয়ম ব্যবহার করে অতি সহজেই চিনির ব্যয় পরিবর্তন না করে ব্যবহারে কত হ্রাস বা বৃদ্ধি করতে হবে তা নির্ণয় করা যায়।"
        "Ratio & Proportion" -> "অনুপাত হলো সমজাতীয় দুটি রাশির তুলনা। মিশ্রণ প্রস্তুত করার প্রধান সূত্র হলো পাত্রের দুধ ও জলের পৃথক অংশ পরিমাপ করে যোগ করা। অনুপাত সমানুপাত সম্পর্কিত গুরুত্বপূর্ণ অংক প্রায় প্রতিটি সরকারি চাকুরীর পরীক্ষায় আসে।"
        "Atmosphere" -> "ভূপৃষ্ঠের বায়ুমণ্ডলের পাঁচটি স্তর রয়েছে: ট্রপোস্ফিয়ার (ঝড়-বৃষ্টির স্তর), স্ট্র্যাটোস্ফিয়ার (শান্ত মণ্ডল যেখানে ওজোন স্তর রয়েছে), মেসোস্ফিয়ার (উল্কাপাত ধ্বংসকারী স্তর), এবং থার্মোস্ফিয়ার।"
        "Indus Valley" -> "সিন্ধু সভ্যতা বা হরপ্পা সভ্যতা ছিল একটি ব্রোঞ্জ যুগের সভ্যতা। এর প্রধান বন্দর লোথাল গুজরাটে অবস্থিত, যেখানে একটি বিশাল পোতাশ্রয় বা ডকইয়ার্ড আবিষ্কৃত হয়েছে।"
        else -> "ধারণা আলোচনা: পরীক্ষার জন্য অতি গুরুত্বপূর্ণ বিষয়সমূহ। ফর্মুলা রিভিশন এবং শর্টকাট মেমরি টিপসের সংকলন।"
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(bottom = 16.dp)
        ) {
            IconButton(onClick = { viewModel.currentScreen = Screen.ExamDetail }) {
                Icon(Icons.Default.ArrowBack, "Back")
            }
            Column {
                Text(
                    text = "${viewModel.selectedTopic} Pathway",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = viewModel.selectedSubject,
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f)
                )
            }
        }

        // Stepped Timeline list:
        // Step 1: Concept Learning
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp)
                .border(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.2f), RoundedCornerShape(12.dp)),
            shape = RoundedCornerShape(12.dp),
            color = MaterialTheme.colorScheme.surface
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(28.dp)
                                .background(MaterialTheme.colorScheme.primary, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("1", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = if (viewModel.isEnglish) "Concept Learning & Formulas" else "মূল ধারণা ও সূত্রসমূহ",
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp
                        )
                    }
                    IconButton(onClick = { conceptExpanded = !conceptExpanded }) {
                        Icon(if (conceptExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore, null)
                    }
                }

                if (conceptExpanded) {
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = if (viewModel.isEnglish) conceptTextEn else conceptTextBn,
                        fontSize = 13.sp,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.8f),
                        lineHeight = 20.sp
                    )
                }
            }
        }

        // Step 2: Important Questions
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp)
                .clickable { viewModel.currentScreen = Screen.ImportantQuestions }
                .border(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.15f), RoundedCornerShape(12.dp)),
            shape = RoundedCornerShape(12.dp),
            color = MaterialTheme.colorScheme.surface
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(28.dp)
                            .background(ColorWarning, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("2", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = if (viewModel.isEnglish) "AI Important Questions" else "এআই গুরুত্বপূর্ণ প্রশ্নাবলী",
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp
                    )
                }
                Icon(Icons.Default.ChevronRight, null)
            }
        }

        // Step 3: Previous Year Questions
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp)
                .clickable { viewModel.currentScreen = Screen.PreviousYearQuestions }
                .border(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.15f), RoundedCornerShape(12.dp)),
            shape = RoundedCornerShape(12.dp),
            color = MaterialTheme.colorScheme.surface
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(28.dp)
                            .background(MaterialTheme.colorScheme.secondary, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("3", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = if (viewModel.isEnglish) "Previous Year Solved PDFs" else "পূর্ববর্তী বছরের গুরুত্বপূর্ণ প্রশ্ন",
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp
                    )
                }
                Icon(Icons.Default.ChevronRight, null)
            }
        }

        // Step 4: AI Mock Quiz
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp)
                .clickable {
                    viewModel.startNewMockTest(viewModel.selectedExamCategory, viewModel.selectedTopic)
                }
                .border(2.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f), RoundedCornerShape(12.dp)),
            shape = RoundedCornerShape(12.dp),
            color = MaterialTheme.colorScheme.primary.copy(alpha = 0.05f)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(28.dp)
                            .background(ColorSuccess, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("4", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = if (viewModel.isEnglish) "Launch Custom AI Mock Quiz" else "মক টেস্ট শুরু করুন",
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text("Adaptive levels based on weak subjects", fontSize = 11.sp, color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f))
                    }
                }
                Icon(Icons.Default.PlayArrow, null, tint = ColorSuccess)
            }
        }
    }
}

// ==========================================
// AI QUESTION SOLVER VIEW
// ==========================================
@Composable
fun QuizSolverScreenView(viewModel: MainViewModel) {
    val coroutineScope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text(
            text = if (viewModel.isEnglish) "AI Instant Question Solver" else "এআই প্রশ্ন সমাধানকারী",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )
        Text(
            text = if (viewModel.isEnglish) 
                "Paste word problems, GK riddles or arithmetic equations to get step-by-step reasoning & shortcut tricks." 
                else "যেকোনো কঠিন অংক বা প্রশ্ন পেস্ট করে দ্রুত শর্টকাট সমাধান ও সম্পূর্ণ ব্যাখ্যা পান।",
            fontSize = 12.sp,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
            modifier = Modifier.padding(bottom = 16.dp)
        )

        OutlinedTextField(
            value = viewModel.aiSolverInputQuestion,
            onValueChange = { viewModel.aiSolverInputQuestion = it },
            label = { Text(if (viewModel.isEnglish) "Enter Question Text" else "এখানে প্রশ্নটি লিখুন") },
            modifier = Modifier
                .fillMaxWidth()
                .height(110.dp)
                .padding(bottom = 12.dp)
                .testTag("solver_input_question"),
            shape = RoundedCornerShape(12.dp)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            OutlinedTextField(
                value = viewModel.aiSolverInputOptionA,
                onValueChange = { viewModel.aiSolverInputOptionA = it },
                label = { Text("Option A") },
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(12.dp)
            )
            OutlinedTextField(
                value = viewModel.aiSolverInputOptionB,
                onValueChange = { viewModel.aiSolverInputOptionB = it },
                label = { Text("Option B") },
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(12.dp)
            )
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            OutlinedTextField(
                value = viewModel.aiSolverInputOptionC,
                onValueChange = { viewModel.aiSolverInputOptionC = it },
                label = { Text("Option C") },
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(12.dp)
            )
            OutlinedTextField(
                value = viewModel.aiSolverInputOptionD,
                onValueChange = { viewModel.aiSolverInputOptionD = it },
                label = { Text("Option D") },
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(12.dp)
            )
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Button(
                onClick = { viewModel.solveWithAI() },
                enabled = !viewModel.aiSolverSolvingInProgress,
                modifier = Modifier
                    .weight(1f)
                    .height(50.dp)
                    .testTag("find_answer_button"),
                shape = RoundedCornerShape(12.dp)
            ) {
                if (viewModel.aiSolverSolvingInProgress) {
                    CircularProgressIndicator(modifier = Modifier.size(20.dp), color = Color.White)
                } else {
                    Icon(Icons.Default.AutoAwesome, null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(if (viewModel.isEnglish) "Find Answer" else "উত্তর খুঁজুন")
                }
            }

            // Quick Preload Sample button
            OutlinedButton(
                onClick = {
                    viewModel.aiSolverInputQuestion = "A vendor bought bananas at 6 for $10 and sold them at 4 for $6. Find his loss or gain percent."
                    viewModel.aiSolverInputOptionA = "10% Gain"
                    viewModel.aiSolverInputOptionB = "10% Loss"
                    viewModel.aiSolverInputOptionC = "20% Loss"
                    viewModel.aiSolverInputOptionD = "25% Loss"
                },
                modifier = Modifier.height(50.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Sample")
            }
        }

        // Output Result Section
        if (viewModel.aiSolverResponseText.isNotBlank()) {
            GlassCard(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.FactCheck, null, tint = ColorSuccess)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("AI Coach Explanation Result", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = MaterialTheme.colorScheme.primary)
                    }
                    HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))
                    Text(
                        text = viewModel.aiSolverResponseText,
                        fontSize = 13.sp,
                        lineHeight = 22.sp,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
            }
        }
    }
}

// ==========================================
// PDF UPLOAD ENGINE & OCR SCREEN
// ==========================================
@Composable
fun PdfUploadScreenView(viewModel: MainViewModel) {
    val coroutineScope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text(
            text = "PDF Question Extractor (OCR)",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Convert physical textbook photos or PDF mock sheets into dynamic, digital mock quizzes with smart answers.",
            fontSize = 12.sp,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
            modifier = Modifier.padding(bottom = 20.dp)
        )

        // Simulated Drag and Drop Doc container
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
                .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.05f), RoundedCornerShape(16.dp))
                .border(2.dp, Brush.linearGradient(listOf(MaterialTheme.colorScheme.primary, MaterialTheme.colorScheme.secondary)), RoundedCornerShape(16.dp))
                .clickable {
                    viewModel.mockExtractPdfQuestions(
                        "RRB_Math_Prep_October.pdf",
                        "MATHEMATICS MOCK - Q1. Length of rectangular lawn is 12m, width is 5m. Find lengths of its diagonals, A: 13, B: 15, C: 17, D: 19. Q2. Find remainder when 4^13 is divided by 3, A: 1, B: 2, C: 0, D: 4."
                    )
                },
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(
                    Icons.Default.CloudUpload,
                    contentDescription = "Cloud Upload",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(54.dp)
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text("Tap to Select & Upload PDF Sheet", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Text("Supports image scans and OCR text detection", fontSize = 11.sp, color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f))
            }
        }

        if (viewModel.pdfExtractionLoading) {
            Spacer(modifier = Modifier.height(24.dp))
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                CircularProgressIndicator()
                Spacer(modifier = Modifier.height(8.dp))
                Text("OCR reading documents, scanning questions...", fontSize = 12.sp)
            }
        }

        if (viewModel.pdfExtractionResultText.isNotBlank()) {
            Spacer(modifier = Modifier.height(20.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = {
                        // Quick preview mock load
                        viewModel.startNewMockTest("Railway", "Percentage")
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(Icons.Default.PlayCircle, null)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Attempt Digital Quiz")
                }

                OutlinedButton(onClick = { viewModel.pdfExtractionResultText = "" }) {
                    Text("Clear")
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            GlassCard(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Extracted Questions Output", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = MaterialTheme.colorScheme.primary)
                    HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
                    Text(
                        text = viewModel.pdfExtractionResultText,
                        fontSize = 12.sp,
                        lineHeight = 20.sp,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.9f)
                    )
                }
            }
        }
    }
}

// ==========================================
// AI ASSISTANT PAGE (CHAT BOT)
// ==========================================
@Composable
fun AiAssistantScreenView(viewModel: MainViewModel) {
    val coroutineScope = rememberCoroutineScope()
    val scrollState = rememberLazyListState()

    LaunchedEffect(viewModel.aiAssistantChatLog.size) {
        if (viewModel.aiAssistantChatLog.isNotEmpty()) {
            scrollState.animateScrollToItem(viewModel.aiAssistantChatLog.size - 1)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "AI Study Assistant & Tutor",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Ask quick GK facts, history milestones or write 'Generate custom RRB science quiz' under coaching patterns.",
            fontSize = 11.sp,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
            modifier = Modifier.padding(bottom = 12.dp)
        )

        // Prompt Chips Recommendation row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(bottom = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            val chips = listOf(
                "Give SSC CGL History Questions",
                "Show Geography Atmosphere info",
                "Generate custom Railway Mock Test"
            )
            chips.forEach { question ->
                SuggestionChip(
                    onClick = {
                        viewModel.aiAssistantPrompt = question
                        viewModel.submitAssistantPrompt()
                    },
                    label = { Text(question, fontSize = 11.sp) }
                )
            }
        }

        // Chat Bubble Logs
        LazyColumn(
            state = scrollState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(bottom = 12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(viewModel.aiAssistantChatLog) { (sender, text) ->
                val isUser = sender == "User"
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = if (isUser) Alignment.CenterEnd else Alignment.CenterStart
                ) {
                    Surface(
                        color = if (isUser) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                        shape = RoundedCornerShape(
                            topStart = 16.dp,
                            topEnd = 16.dp,
                            bottomStart = if (isUser) 16.dp else 0.dp,
                            bottomEnd = if (isUser) 0.dp else 16.dp
                        ),
                        modifier = Modifier.widthIn(max = 280.dp)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = sender,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isUser) Color.White.copy(alpha = 0.7f) else MaterialTheme.colorScheme.primary
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = text,
                                fontSize = 13.sp,
                                color = if (isUser) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                                lineHeight = 19.sp
                            )
                        }
                    }
                }
            }

            if (viewModel.aiAssistantLoading) {
                item {
                    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.CenterStart) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            CircularProgressIndicator(modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("AI is compiling answer sheets...", fontSize = 11.sp, color = MaterialTheme.colorScheme.primary)
                        }
                    }
                }
            }
        }

        // Input bottom tray
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = viewModel.aiAssistantPrompt,
                onValueChange = { viewModel.aiAssistantPrompt = it },
                label = { Text("Ask study tutor...") },
                modifier = Modifier
                    .weight(1f)
                    .testTag("ai_assistant_input"),
                shape = RoundedCornerShape(24.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            FloatingActionButton(
                onClick = { viewModel.submitAssistantPrompt() },
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = Color.White,
                shape = CircleShape,
                modifier = Modifier.testTag("ai_assistant_send_button")
            ) {
                Icon(Icons.Default.Send, "Send")
            }
        }
    }
}

// ==========================================
// STUDY PLANNER VIEW
// ==========================================
@Composable
fun StudyPlannerScreenView(viewModel: MainViewModel) {
    val plans by viewModel.studyPlans.collectAsState()
    val completedCount = plans.count { it.isCompleted }
    val pendingCount = plans.count { !it.isCompleted }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text(
            text = "AI Study Planner",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Customize preparation targets, verify checklists, and generate daily schedules via neural networks.",
            fontSize = 11.sp,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // Streak Progress Card
        GlassCard(modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("Task Completion Ratio", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        Text("$completedCount tasks done • $pendingCount pending", fontSize = 11.sp, color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f))
                    }
                    Text(
                        text = if (plans.isNotEmpty()) "${(completedCount.toDouble() / plans.size * 100).toInt()}%" else "0%",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                Spacer(modifier = Modifier.height(10.dp))
                LinearProgressIndicator(
                    progress = if (plans.isNotEmpty()) completedCount.toFloat() / plans.size else 0f,
                    modifier = Modifier.fillMaxWidth(),
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }

        // Checklist tasks
        Text("Preparation Goals", fontWeight = FontWeight.Bold, fontSize = 14.sp, modifier = Modifier.padding(bottom = 8.dp))
        plans.forEach { plan ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(MaterialTheme.colorScheme.surface)
                    .clickable { viewModel.togglePlannerTask(plan) }
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(checked = plan.isCompleted, onCheckedChange = { viewModel.togglePlannerTask(plan) })
                Spacer(modifier = Modifier.width(10.dp))
                Column {
                    Text(
                        text = plan.title,
                        fontWeight = FontWeight.Medium,
                        fontSize = 13.sp,
                        color = if (plan.isCompleted) MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f) else MaterialTheme.colorScheme.onBackground
                    )
                    Text(text = "Category: ${plan.type}", fontSize = 10.sp, color = MaterialTheme.colorScheme.primary)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // AI Generation Plan Button
        Button(
            onClick = { viewModel.generateStudyPlanWithAI() },
            enabled = !viewModel.aiStudyPlanLoading,
            modifier = Modifier.fillMaxWidth().height(48.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            if (viewModel.aiStudyPlanLoading) {
                CircularProgressIndicator(modifier = Modifier.size(20.dp), color = Color.White)
            } else {
                Icon(Icons.Default.AutoAwesome, null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Generate AI study Schedule (14-Days)")
            }
        }

        if (viewModel.aiStudyPlanResponse.isNotBlank()) {
            Spacer(modifier = Modifier.height(16.dp))
            GlassCard(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.AutoAwesome, null, tint = MaterialTheme.colorScheme.primary)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("AI Customized 14-Day Study Plan", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    }
                    HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))
                    Text(
                        text = viewModel.aiStudyPlanResponse,
                        fontSize = 12.sp,
                        lineHeight = 20.sp,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
            }
        }
    }
}

// ==========================================
// MISTAKE BOOK SCREEN
// ==========================================
@Composable
fun MistakeBookScreenView(viewModel: MainViewModel) {
    val mistakes by viewModel.mistakes.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text(
            text = "Mistake Book 📖",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Track your incorrect mock test answers to target precise concepts and improve score accuracy.",
            fontSize = 11.sp,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
            modifier = Modifier.padding(bottom = 16.dp)
        )

        if (mistakes.isEmpty()) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 48.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Icon(Icons.Default.FactCheck, null, tint = ColorSuccess, modifier = Modifier.size(56.dp))
                Spacer(modifier = Modifier.height(12.dp))
                Text("Prstine preparation record!", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Text("Every incorrect response appears here dynamically.", fontSize = 11.sp, color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f))
            }
        } else {
            Text(
                text = "${mistakes.size} Logged Mistakes",
                fontWeight = FontWeight.Bold,
                fontSize = 13.sp,
                color = ColorError,
                modifier = Modifier.padding(bottom = 12.dp)
            )

            mistakes.forEachIndexed { index, mistake ->
                GlassCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                "Subject: ${mistake.subject} • ${mistake.topic}",
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 10.sp,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text("Mistake #${index + 1}", fontSize = 10.sp, color = ColorError, fontWeight = FontWeight.Bold)
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        
                        // Parse JSON safely
                        val qObj = try {
                            JSONObject(mistake.questionJson)
                        } catch (e: Exception) {
                            null
                        }

                        val qText = qObj?.optString(if (viewModel.isEnglish) "textEn" else "textBn") ?: "Error loading text"
                        val correctnessText = "Your Answer: " + mistake.userAnswer

                        Text(qText, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onBackground)
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(correctnessText, fontSize = 12.sp, color = ColorError)
                        Spacer(modifier = Modifier.height(4.dp))

                        val explanation = qObj?.optString(if (viewModel.isEnglish) "explanationEn" else "explanationBn") ?: ""
                        Text("Correct Solution: $explanation", fontSize = 12.sp, color = ColorSuccess)
                    }
                }
            }
        }
    }
}

// ==========================================
// BOOKMARK PAGE
// ==========================================
@Composable
fun BookmarksScreenView(viewModel: MainViewModel) {
    val bookmarks by viewModel.bookmarks.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text(
            text = "Bookmarked Questions",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Quick access repository of tricky formulas, high-yield historical milestones and complex study paths.",
            fontSize = 11.sp,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
            modifier = Modifier.padding(bottom = 16.dp)
        )

        if (bookmarks.isEmpty()) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 48.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Icon(Icons.Default.BookmarkBorder, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(56.dp))
                Spacer(modifier = Modifier.height(12.dp))
                Text("No Bookmarked Items", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Text("Tap the bookmark icon in questions to persist them offline.", fontSize = 11.sp, color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f))
            }
        } else {
            bookmarks.forEach { bookmark ->
                val qObj = try {
                    JSONObject(bookmark.questionJson)
                } catch (e: Exception) {
                    null
                }

                val qText = qObj?.optString(if (viewModel.isEnglish) "textEn" else "textBn") ?: "Error loading text"

                GlassCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                "Topic: " + (qObj?.optString("topic") ?: ""),
                                fontWeight = FontWeight.Bold,
                                fontSize = 11.sp,
                                color = MaterialTheme.colorScheme.primary
                            )
                            IconButton(onClick = {
                                // Simulate question toggle
                                viewModel.toggleBookmark(
                                    Question(
                                        id = bookmark.id,
                                        textEn = qObj?.optString("textEn") ?: "",
                                        textBn = qObj?.optString("textBn") ?: "",
                                        optionsEn = emptyList(),
                                        optionsBn = emptyList(),
                                        correctIndex = 0,
                                        explanationEn = "",
                                        explanationBn = "",
                                        shortcutEn = "",
                                        shortcutBn = "",
                                        subject = "",
                                        topic = "",
                                        importance = 3,
                                        year = ""
                                    )
                                )
                            }) {
                                Icon(Icons.Default.Bookmark, "Remove", tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp))
                            }
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(qText, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                        Spacer(modifier = Modifier.height(8.dp))

                        val expl = qObj?.optString(if (viewModel.isEnglish) "explanationEn" else "explanationBn") ?: ""
                        Text("Solution: $expl", fontSize = 12.sp, color = ColorSuccess)
                    }
                }
            }
        }
    }
}

// ==========================================
// SMART MOCK TEST PAGES (SETUP, TEST AND RESULTS)
// ==========================================
@Composable
fun MockTestSetupScreenView(viewModel: MainViewModel) {
    val topics = listOf("Percentage", "Ratio & Proportion", "Profit & Loss", "Indus Valley", "Atmosphere")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text(
            text = "Launch Mock Exam",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Attempt dynamic timed tests configured precisely to test concepts with detailed solutions.",
            fontSize = 11.sp,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // Select Mode Setup
        Text("Select Mode", fontWeight = FontWeight.Bold, fontSize = 14.sp)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            listOf("Practice", "Exam").forEach { mode ->
                val isSel = viewModel.testMode == mode
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(12.dp))
                        .background(if (isSel) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface)
                        .border(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.2f), RoundedCornerShape(12.dp))
                        .clickable { viewModel.testMode = mode }
                        .padding(12.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = mode,
                        fontWeight = FontWeight.Bold,
                        color = if (isSel) Color.White else MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Select Difficulty Setup
        Text("Difficulty Level", fontWeight = FontWeight.Bold, fontSize = 14.sp)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            listOf("Easy", "Medium", "Hard").forEach { diff ->
                val isSel = viewModel.testDifficulty == diff
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(12.dp))
                        .background(if (isSel) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface)
                        .clickable { viewModel.testDifficulty = diff }
                        .padding(10.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = diff,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (isSel) Color.White else MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Select Topic Set
        Text("Topic Subject Selection", fontWeight = FontWeight.Bold, fontSize = 14.sp, modifier = Modifier.padding(bottom = 8.dp))
        topics.forEach { tp ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(
                        if (viewModel.selectedTopic == tp) MaterialTheme.colorScheme.primary.copy(alpha = 0.12f)
                        else MaterialTheme.colorScheme.surface
                    )
                    .clickable { viewModel.selectedTopic = tp }
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(tp, fontWeight = FontWeight.Medium, fontSize = 14.sp)
                RadioButton(selected = viewModel.selectedTopic == tp, onClick = { viewModel.selectedTopic = tp })
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Trigger quiz
        Button(
            onClick = { viewModel.startNewMockTest(viewModel.selectedExamCategory, viewModel.selectedTopic) },
            modifier = Modifier.fillMaxWidth().height(50.dp).testTag("start_mock_test"),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Begin Mock Exam Quiz")
        }
    }
}

@Composable
fun TestInterfaceScreenView(viewModel: MainViewModel) {
    val coroutineScope = rememberCoroutineScope()
    val totalQ = viewModel.activeTestQuestions.size
    if (totalQ == 0) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Loading questions...")
        }
        return
    }

    // Active Timer tick thread
    LaunchedEffect(Unit) {
        while (true) {
            delay(1000)
            viewModel.activeTestTimeElapsedSeconds += 1
        }
    }

    val currentQ = viewModel.activeTestQuestions[viewModel.currentQuestionIndex]
    val textToShow = if (viewModel.isEnglish) currentQ.textEn else currentQ.textBn
    val optionsToShow = if (viewModel.isEnglish) currentQ.optionsEn else currentQ.optionsBn

    val minStr = String.format("%02d", viewModel.activeTestTimeElapsedSeconds / 60)
    val secStr = String.format("%02d", viewModel.activeTestTimeElapsedSeconds % 60)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Timers & Stats row
        Row(
            modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.HourglassEmpty, null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "Timer: $minStr:$secStr",
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )
            }

            // Bookmark trigger
            IconButton(onClick = { viewModel.toggleBookmark(currentQ) }) {
                Icon(Icons.Default.BookmarkBorder, "Bookmark")
            }
        }

        // Stepped progress bar Indicator
        Column(modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)) {
            Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                Text("Question ${viewModel.currentQuestionIndex + 1} of $totalQ", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                Text("Mode: ${viewModel.testMode}", fontSize = 11.sp, color = MaterialTheme.colorScheme.primary)
            }
            Spacer(modifier = Modifier.height(6.dp))
            LinearProgressIndicator(
                progress = (viewModel.currentQuestionIndex + 1).toFloat() / totalQ,
                modifier = Modifier.fillMaxWidth()
            )
        }

        // Scrollable Question detail Column
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Actual Question Text
            Text(
                text = textToShow,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                lineHeight = 22.sp
            )

            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

            // Options Choice Radio Layouts
            optionsToShow.forEachIndexed { optIndex, option ->
                val isSelected = viewModel.selectedAnswersMap[currentQ.id] == optIndex
                val isPracticeChecked = viewModel.testMode == "Practice" && viewModel.selectedAnswersMap[currentQ.id] != null

                val strokeColor = if (isPracticeChecked) {
                    when {
                        optIndex == currentQ.correctIndex -> ColorSuccess
                        isSelected -> ColorError
                        else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
                    }
                } else {
                    if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline
                }

                Surface(
                    onClick = {
                        if (viewModel.selectedAnswersMap[currentQ.id] == null) {
                            viewModel.selectedAnswersMap = viewModel.selectedAnswersMap + (currentQ.id to optIndex)
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.5.dp, strokeColor),
                    color = if (isSelected) MaterialTheme.colorScheme.primary.copy(alpha = 0.05f) else Color.Transparent
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(28.dp)
                                .background(
                                    if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline.copy(alpha = 0.12f),
                                    CircleShape
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = listOf("A", "B", "C", "D")[optIndex],
                                color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurface,
                                fontWeight = FontWeight.Bold,
                                fontSize = 11.sp
                            )
                        }
                        Spacer(modifier = Modifier.width(16.dp))
                        Text(text = option, fontSize = 14.sp)
                    }
                }
            }

            // PRACTICE INSTANT ANSWER DETAILS BLOCK
            if (viewModel.testMode == "Practice" && viewModel.selectedAnswersMap[currentQ.id] != null) {
                Spacer(modifier = Modifier.height(16.dp))
                val isCorrect = viewModel.selectedAnswersMap[currentQ.id] == currentQ.correctIndex
                
                GlassCard(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = if (isCorrect) ColorSuccess.copy(alpha = 0.08f) else ColorError.copy(alpha = 0.08f)
                    )
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = if (isCorrect) "✓ Correct Answer!" else "✗ Incorrect Answer!",
                            fontWeight = FontWeight.Bold,
                            color = if (isCorrect) ColorSuccess else ColorError,
                            fontSize = 14.sp
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = if (viewModel.isEnglish) currentQ.explanationEn else currentQ.explanationBn,
                            fontSize = 12.sp,
                            lineHeight = 20.sp
                        )
                    }
                }
            }
        }

        // Stepped bottom footer buttons
        Row(
            modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = { if (viewModel.currentQuestionIndex > 0) viewModel.currentQuestionIndex-- },
                enabled = viewModel.currentQuestionIndex > 0,
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Previous")
            }

            if (viewModel.currentQuestionIndex == totalQ - 1) {
                Button(
                    onClick = { viewModel.submitMockTest() },
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = ColorSuccess),
                    modifier = Modifier.testTag("test_submit_button")
                ) {
                    Text("Submit Exam", color = Color.White)
                }
            } else {
                Button(
                    onClick = { viewModel.currentQuestionIndex++ },
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Next")
                }
            }
        }
    }
}

@Composable
fun ResultScreenView(viewModel: MainViewModel) {
    val res = viewModel.activeResultEntity ?: return

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Exam Results Summary 📊", fontSize = 21.sp, fontWeight = FontWeight.Bold)
        Text(res.testTitle, fontSize = 12.sp, color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f), modifier = Modifier.padding(bottom = 16.dp))

        // Performance Wheel Gauge
        Box(
            modifier = Modifier
                .size(120.dp)
                .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.08f), CircleShape)
                .border(6.dp, Brush.sweepGradient(listOf(MaterialTheme.colorScheme.primary, MaterialTheme.colorScheme.secondary)), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = String.format("%.2f", res.scoreObtained),
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Text("Out of ${res.maxScore}", fontSize = 11.sp, color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f))
            }
        }

        Spacer(modifier = Modifier.height(12.dp))
        Text("Feedback: ${res.feedback}", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = ColorSuccess)

        Spacer(modifier = Modifier.height(16.dp))

        // Details Matrix Cards
        Row(modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            GlassCard(modifier = Modifier.weight(1f)) {
                Column(modifier = Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Correct", fontSize = 11.sp)
                    Text("${res.correctAnswers}", fontSize = 16.sp, color = ColorSuccess, fontWeight = FontWeight.Bold)
                }
            }
            GlassCard(modifier = Modifier.weight(1f)) {
                Column(modifier = Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Wrong", fontSize = 11.sp)
                    Text("${res.wrongAnswers}", fontSize = 16.sp, color = ColorError, fontWeight = FontWeight.Bold)
                }
            }
            GlassCard(modifier = Modifier.weight(1f)) {
                Column(modifier = Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Unassigned", fontSize = 11.sp)
                    Text("${res.unattemptedQuestions}", fontSize = 16.sp, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                }
            }
        }

        // Toggles review answers
        Button(
            onClick = { viewModel.currentScreen = Screen.AnswerReviewScreen },
            modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Review Solved Answer Sheets")
        }

        OutlinedButton(
            onClick = { viewModel.currentScreen = Screen.Dashboard },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Go to Home Dashboard")
        }
    }
}

// Answer review and breakdown filtering
@Composable
fun AnswerReviewScreenView(viewModel: MainViewModel) {
    val res = viewModel.activeResultEntity ?: return
    var filterMode by remember { mutableStateOf("All") } // "All", "Correct", "Wrong", "Unattempted"

    // Parse answers json
    val arr = try { JSONArray(res.answersJson) } catch (e: Exception) { JSONArray() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(bottom = 12.dp)) {
            IconButton(onClick = { viewModel.currentScreen = Screen.ResultScreen }) {
                Icon(Icons.Default.ArrowBack, null)
            }
            Text("Solved Answers Review", fontWeight = FontWeight.Bold, fontSize = 20.sp)
        }

        // Filters row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            listOf("All", "Correct", "Wrong", "Unattempted").forEach { mode ->
                FilterChip(
                    selected = filterMode == mode,
                    onClick = { filterMode = mode },
                    label = { Text(mode) }
                )
            }
        }

        viewModel.activeTestQuestions.forEachIndexed { i, q ->
            var userIndex = -1
            for (index in 0 until arr.length()) {
                val obj = arr.optJSONObject(index)
                if (obj.optString("id") == q.id) {
                    userIndex = obj.optInt("selected", -1)
                }
            }

            val matchingFilter = when (filterMode) {
                "Correct" -> userIndex == q.correctIndex
                "Wrong" -> userIndex != -1 && userIndex != q.correctIndex
                "Unattempted" -> userIndex == -1
                else -> true
            }

            if (matchingFilter) {
                GlassCard(modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                            Text("Question #${i + 1}", fontWeight = FontWeight.Bold, fontSize = 11.sp, color = MaterialTheme.colorScheme.primary)
                            Text(
                                text = when {
                                    userIndex == -1 -> "Unassigned"
                                    userIndex == q.correctIndex -> "Correct"
                                    else -> "Wrong"
                                },
                                color = when {
                                    userIndex == -1 -> MaterialTheme.colorScheme.primary
                                    userIndex == q.correctIndex -> ColorSuccess
                                    else -> ColorError
                                },
                                fontWeight = FontWeight.Bold,
                                fontSize = 11.sp
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(if (viewModel.isEnglish) q.textEn else q.textBn, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                        
                        Spacer(modifier = Modifier.height(10.dp))
                        val optText = if (userIndex != -1) {
                            "Your Choice: " + (if (viewModel.isEnglish) q.optionsEn.getOrNull(userIndex) else q.optionsBn.getOrNull(userIndex))
                        } else "Unassigned"
                        Text(optText, color = if (userIndex == q.correctIndex) ColorSuccess else ColorError, fontSize = 12.sp)

                        Text(
                            "Correct Option: " + (if (viewModel.isEnglish) q.optionsEn[q.correctIndex] else q.optionsBn[q.correctIndex]),
                            color = ColorSuccess,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text("Explanation: " + (if (viewModel.isEnglish) q.explanationEn else q.explanationBn), fontSize = 11.sp, lineHeight = 16.sp)
                    }
                }
            }
        }
    }
}

// ==========================================
// ADAPTIVE GENERAL SCREENS
//Settings, Leaderboard, profile, admin, current affairs
// ==========================================
@Composable
fun SettingsScreenView(viewModel: MainViewModel) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text("Platform Settings ⚙️", fontSize = 21.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 16.dp))

        GlassCard(modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Appearance & Theme", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Spacer(modifier = Modifier.height(12.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Dark Mode Theme Strategy", fontSize = 13.sp)
                    Switch(checked = viewModel.isDarkTheme, onCheckedChange = { viewModel.isDarkTheme = it })
                }
            }
        }

        GlassCard(modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Localization Language", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Spacer(modifier = Modifier.height(12.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Toggle English / বাংলা", fontSize = 13.sp)
                    Switch(checked = viewModel.isEnglish, onCheckedChange = { viewModel.isEnglish = it })
                }
            }
        }

        // About & Version info
        GlassCard(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Developer Credentials Notice", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    "This app compiles with the maps platform secrets-gradle-plugin. Secure Gemini REST API keys are resolved at runtime via standard BuildConfigs.",
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f)
                )
            }
        }
    }
}

@Composable
fun LeaderboardScreenView(viewModel: MainViewModel) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text("Global Leaderboard 🏆", fontSize = 21.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 16.dp))

        // User stats
        GlassCard(modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f))) {
            Row(modifier = Modifier.padding(16.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Column {
                    Text("Your Global Rank", fontSize = 11.sp)
                    Text("#342 out of 84,210", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                }
                Box(modifier = Modifier.size(36.dp).background(ColorWarning, CircleShape), contentAlignment = Alignment.Center) {
                    Icon(Icons.Default.Star, null, tint = Color.White)
                }
            }
        }

        // Preloaded ranks
        listOf(
            Triple("Aniket Dey (WB Police)", "#1", "98.5% Accuracy"),
            Triple("Karan Sharma (SSC CGL)", "#2", "97.1% Accuracy"),
            Triple("Suman Sinha (Railway ALP)", "#3", "96.4% Accuracy"),
            Triple("Aritra Sen (WBCS)", "#4", "94.2% Accuracy"),
            Triple("Google Scholar (Prep)", "#342 (You)", "${viewModel.accuracyPercent}% Accuracy")
        ).forEach { (name, rank, desc) ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(MaterialTheme.colorScheme.surface)
                    .padding(12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier.size(24.dp).background(MaterialTheme.colorScheme.primary.copy(alpha = 0.15f), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(rank, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(name, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                }
                Text(desc, fontSize = 11.sp, color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f))
            }
        }
    }
}

@Composable
fun ProfileScreenView(viewModel: MainViewModel) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(72.dp)
                .background(MaterialTheme.colorScheme.primary, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Default.Person, "Profile", tint = Color.White, modifier = Modifier.size(36.dp))
        }
        Spacer(modifier = Modifier.height(12.dp))
        Text(viewModel.userName, fontWeight = FontWeight.Bold, fontSize = 19.sp)
        Text(viewModel.userEmail, fontSize = 11.sp, color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f))

        Spacer(modifier = Modifier.height(20.dp))

        GlassCard(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Personal Parameters", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = MaterialTheme.colorScheme.primary)
                HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))
                
                Row(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Contact Phone", fontSize = 12.sp)
                    Text(viewModel.userMobile, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
                Row(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Daily targets answered", fontSize = 12.sp)
                    Text("14 Tests Complete", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
                Row(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Accuracy metric percent", fontSize = 12.sp)
                    Text("${viewModel.accuracyPercent}%", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun AdminPanelScreenView(viewModel: MainViewModel) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text("Admin Console 🛡️", fontSize = 21.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 12.dp))
        Text(
            "Manage users database, upload question keys, configure adaptive systems, and review system diagnostics.",
            fontSize = 11.sp,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f),
            modifier = Modifier.padding(bottom = 16.dp)
        )

        val keys = listOf("Manage Users", "Manage Questions Database", "Manage PDF Extractions", "System Telemetry Config")
        keys.forEach { key ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(MaterialTheme.colorScheme.surface)
                    .padding(12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(key, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                Icon(Icons.Default.ChevronRight, null, tint = MaterialTheme.colorScheme.primary)
            }
        }
    }
}

@Composable
fun CurrentAffairsScreenView(viewModel: MainViewModel) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text("Current Affairs Feed 📰", fontSize = 21.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 12.dp))

        listOf(
            "June 2026: Prime minister launches new AI research hub in Bengaluru with dedicated scholarship blocks.",
            "June 2026: Indian Railways announces revised ALP and NTPC calendar with massive computer-based syllabus updates.",
            "May 2026: Reserve Bank holds key repo rate steady at 6.50% to maintain baseline growth indices."
        ).forEachIndexed { i, news ->
            GlassCard(modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                        Text("National Affairs", fontSize = 10.sp, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                        Text("Logged May/June", fontSize = 10.sp, color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.4f))
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(news, fontSize = 13.sp, lineHeight = 20.sp)
                }
            }
        }
    }
}

@Composable
fun ImportantQuestionsScreenView(viewModel: MainViewModel) {
    var minStars by remember { mutableStateOf(3) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text("AI Important Questions", fontSize = 21.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 12.dp))

        Row(
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            listOf(5 to "★★★★★ V. Important", 4 to "★★★★ Important", 3 to "★★★ Medium").forEach { (stars, label) ->
                FilterChip(
                    selected = minStars == stars,
                    onClick = { minStars = stars },
                    label = { Text(label, fontSize = 11.sp) }
                )
            }
        }

        // Filter and display matching static questions or similar representation
        val sampleList = listOf(
            Triple("Percentage expenditure modification", "SSC CGl/NTPC Essential", 5),
            Triple("Lothal maritime ports of Harappa", "SSC/WBCS Core", 4),
            Triple("D दूध ও জলের মিশ্রণ অনুপাত", "WB State Exams Key", 4)
        )

        sampleList.forEach { (title, subtitle, starLevel) ->
            if (starLevel >= minStars) {
                GlassCard(modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                            Text(subtitle, fontSize = 10.sp, color = MaterialTheme.colorScheme.primary)
                            Text("★".repeat(starLevel), color = ColorWarning, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(title, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    }
                }
            }
        }
    }
}

@Composable
fun PreviousYearQuestionsScreenView(viewModel: MainViewModel) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text("Previous Year Solved Sheets", fontSize = 21.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 12.dp))

        listOf(
            Triple("RRB NTPC CBT-2 Quant Solved", "Year: 2022 • Difficulty: Medium", "Railway"),
            Triple("SSC CGL Tier-1 Algebra Solutions", "Year: 2023 • Difficulty: Hard", "SSC"),
            Triple("WBCS Ancient History Solved Key", "Year: 2021 • Difficulty: Easy", "State Exams")
        ).forEach { (title, desc, cat) ->
            GlassCard(modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)) {
                Row(modifier = Modifier.padding(14.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Column {
                        Text(cat, fontSize = 10.sp, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                        Text(title, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        Text(desc, fontSize = 11.sp, color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f))
                    }
                    IconButton(onClick = { viewModel.startNewMockTest("Railway", "Percentage") }) {
                        Icon(Icons.Default.PlayCircle, "Attempt", tint = ColorSuccess)
                    }
                }
            }
        }
    }
}
