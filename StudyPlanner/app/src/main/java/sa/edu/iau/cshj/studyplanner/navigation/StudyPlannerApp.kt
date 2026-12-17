
package sa.edu.iau.cshj.studyplanner.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import sa.edu.iau.cshj.studyplanner.PlannerHomeScreen
import sa.edu.iau.cshj.studyplanner.PlannerUiState
import sa.edu.iau.cshj.studyplanner.ui.TaskDetailRoute

@Composable
fun StudyPlannerApp() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = PlannerHome
    ) {

        composable<PlannerHome> {
            PlannerHomeScreen(
                uiState = PlannerUiState(),
                onTaskClick = { title ->
                    navController.navigate(TaskDetail(title))
                }
            )
        }

        composable<TaskDetail> { backStackEntry ->

            val task = backStackEntry.toRoute<TaskDetail>()

            TaskDetailRoute(
                title = task.title,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}
