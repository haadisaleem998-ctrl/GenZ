package com.example.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.data.models.AuthState
import com.example.data.models.UserProfile
import com.example.data.models.UserRole
import com.example.ui.screens.*
import com.example.ui.viewmodel.AuthViewModel

object NavRoutes {
    const val SPLASH = "splash"
    const val ONBOARDING = "onboarding"
    const val LOGIN = "login"
    const val REGISTER = "register"
    const val FORGOT_PASSWORD = "forgot_password"
    const val DASHBOARD = "dashboard"
    const val READER = "reader"
    const val LIBRARY = "library"
    const val COURSE_DETAILS = "course_details"
    const val AI_TUTOR = "ai_tutor"
    const val STUDY_HUB = "study_hub"
    const val AI_DEEP_DIVE = "ai_deep_dive"
    const val PROFILE = "profile"
}

@Composable
fun NavGraph(
    authViewModel: AuthViewModel,
    navController: NavHostController = rememberNavController()
) {
    val authState by authViewModel.authState.collectAsState()

    NavHost(
        navController = navController,
        startDestination = NavRoutes.SPLASH
    ) {
        composable(NavRoutes.SPLASH) {
            SplashScreen(
                onSplashFinished = {
                    if (authState is AuthState.Authenticated) {
                        navController.navigate(NavRoutes.DASHBOARD) {
                            popUpTo(NavRoutes.SPLASH) { inclusive = true }
                        }
                    } else {
                        navController.navigate(NavRoutes.ONBOARDING) {
                            popUpTo(NavRoutes.SPLASH) { inclusive = true }
                        }
                    }
                }
            )
        }

        composable(NavRoutes.ONBOARDING) {
            OnboardingScreen(
                onFinishOnboarding = {
                    navController.navigate(NavRoutes.LOGIN) {
                        popUpTo(NavRoutes.ONBOARDING) { inclusive = true }
                    }
                }
            )
        }

        composable(NavRoutes.LOGIN) {
            LoginScreen(
                authViewModel = authViewModel,
                onNavigateToRegister = { navController.navigate(NavRoutes.REGISTER) },
                onNavigateToForgotPassword = { navController.navigate(NavRoutes.FORGOT_PASSWORD) },
                onLoginSuccess = {
                    navController.navigate(NavRoutes.DASHBOARD) {
                        popUpTo(NavRoutes.LOGIN) { inclusive = true }
                    }
                }
            )
        }

        composable(NavRoutes.REGISTER) {
            RegisterScreen(
                authViewModel = authViewModel,
                onNavigateToLogin = { navController.navigate(NavRoutes.LOGIN) },
                onRegisterSuccess = {
                    navController.navigate(NavRoutes.DASHBOARD) {
                        popUpTo(NavRoutes.REGISTER) { inclusive = true }
                    }
                }
            )
        }

        composable(NavRoutes.FORGOT_PASSWORD) {
            ForgotPasswordScreen(
                authViewModel = authViewModel,
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(NavRoutes.DASHBOARD) {
            val user = (authState as? AuthState.Authenticated)?.user ?: UserProfile(
                displayName = "Alex Sterling",
                role = UserRole.STUDENT
            )

            when (user.role) {
                UserRole.STUDENT -> StudentDashboardScreen(
                    userProfile = user,
                    onNavigateToReader = { navController.navigate(NavRoutes.READER) },
                    onNavigateToLibrary = { navController.navigate(NavRoutes.LIBRARY) },
                    onNavigateToAiTutor = { navController.navigate(NavRoutes.AI_TUTOR) },
                    onNavigateToStudyHub = { navController.navigate(NavRoutes.STUDY_HUB) },
                    onNavigateToProfile = { navController.navigate(NavRoutes.PROFILE) },
                    onNavigateToDeepDive = { navController.navigate(NavRoutes.AI_DEEP_DIVE) }
                )
                UserRole.TEACHER -> TeacherDashboardScreen(
                    userProfile = user,
                    onNavigateToAiTutor = { navController.navigate(NavRoutes.AI_TUTOR) },
                    onNavigateToProfile = { navController.navigate(NavRoutes.PROFILE) }
                )
                UserRole.PARENT -> ParentDashboardScreen(
                    userProfile = user,
                    onNavigateToAiTutor = { navController.navigate(NavRoutes.AI_TUTOR) },
                    onNavigateToProfile = { navController.navigate(NavRoutes.PROFILE) }
                )
                UserRole.SCHOOL_ADMIN, UserRole.ACADEMY_ADMIN, UserRole.SUPER_ADMIN -> SchoolAdminDashboardScreen(
                    userProfile = user,
                    onNavigateToAiTutor = { navController.navigate(NavRoutes.AI_TUTOR) },
                    onNavigateToProfile = { navController.navigate(NavRoutes.PROFILE) }
                )
            }
        }

        composable(NavRoutes.READER) {
            ImmersiveReaderScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToAiTutor = { navController.navigate(NavRoutes.AI_TUTOR) }
            )
        }

        composable(NavRoutes.LIBRARY) {
            LibraryScreen(
                onNavigateBack = { navController.popBackStack() },
                onSelectBook = { navController.navigate(NavRoutes.READER) }
            )
        }

        composable(NavRoutes.COURSE_DETAILS) {
            CourseDetailsScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToReader = { navController.navigate(NavRoutes.READER) },
                onNavigateToAiTutor = { navController.navigate(NavRoutes.AI_TUTOR) },
                onNavigateToStudyHub = { navController.navigate(NavRoutes.STUDY_HUB) }
            )
        }

        composable(NavRoutes.AI_TUTOR) {
            AiTutorChatScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToDeepDive = { navController.navigate(NavRoutes.AI_DEEP_DIVE) }
            )
        }

        composable(NavRoutes.STUDY_HUB) {
            StudyHubScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(NavRoutes.AI_DEEP_DIVE) {
            AiDeepDiveScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(NavRoutes.PROFILE) {
            val user = (authState as? AuthState.Authenticated)?.user ?: UserProfile(
                displayName = "Alex Sterling",
                role = UserRole.STUDENT
            )

            UserProfileScreen(
                userProfile = user,
                authViewModel = authViewModel,
                onNavigateBack = { navController.popBackStack() },
                onLogoutFinished = {
                    navController.navigate(NavRoutes.LOGIN) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }
    }
}
