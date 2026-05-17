package com.example.madhu_marga.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Login : Screen("login")
    object Signup : Screen("signup")
    object Home : Screen("home")
    object HiveList : Screen("hive_list")
    object HiveRegister : Screen("hive_register")
    object HiveDetail : Screen("hive_detail/{hiveId}") {
        fun createRoute(hiveId: String) = "hive_detail/$hiveId"
    }
    object InspectionLog : Screen("inspection_log?hiveId={hiveId}") {
        fun createRoute(hiveId: String? = null) = if (hiveId != null) "inspection_log?hiveId=$hiveId" else "inspection_log"
    }
    object HarvestTracker : Screen("harvest_tracker?hiveId={hiveId}") {
        fun createRoute(hiveId: String? = null) = if (hiveId != null) "harvest_tracker?hiveId=$hiveId" else "harvest_tracker"
    }
    object FloraCalendar : Screen("flora_calendar")
    object Reports : Screen("reports")
    object Settings : Screen("settings")
}
