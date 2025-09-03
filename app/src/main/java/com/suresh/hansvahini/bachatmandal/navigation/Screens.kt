package com.suresh.hansvahini.bachatmandal.navigation


// Sealed Screen Class
sealed class Screen(val route: String) {

    object Login : Screen(LOGIN)
    object Main : Screen(MAIN)
    object Home : Screen(HOME)
    object Members : Screen(MEMBERS)
    object Loan : Screen(LOAN)
    object Profile : Screen(PROFILE)
    object Transactions : Screen(TRANSACTIONS)
    object Summary : Screen(SUMMARY)
    object Settings : Screen(SETTINGS)
    object AboutUs : Screen(ABOUT_US)

    object MemberDetails : Screen("$MEMBER_DETAILS/{$MEMBER_ID}") {
        fun passId(memberId: Int): String = "$MEMBER_DETAILS/$memberId"
    }
}

// Navigation Keys and IDs
const val LOGIN = "login"
const val MAIN = "main"
const val HOME = "home"
const val MEMBERS = "members"
const val LOAN = "loan"
const val PROFILE = "profile"
const val TRANSACTIONS = "transactions"
const val SUMMARY = "summary"
const val ABOUT_US = "about_us"
const val SETTINGS = "settings"
const val MEMBER_DETAILS = "member_details"

// Argument Keys
const val MEMBER_ID = "memberId"