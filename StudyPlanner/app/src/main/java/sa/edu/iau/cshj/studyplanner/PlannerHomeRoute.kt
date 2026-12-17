
package sa.edu.iau.cshj.studyplanner

import androidx.compose.runtime.*
import androidx.compose.ui.Modifier

@Composable
fun PlannerHomeRoute(
    onTaskClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    var uiState by remember {
        mutableStateOf(
            PlannerUiState(
                name = "Student",
                tasks = listOf(
                    StudyTask(1, "Study Data Structures", "CS"),
                    StudyTask(2, "Complete Android Lab", "CSC 402"),
                    StudyTask(3, "Review Computer Organization", "CS"),
                    StudyTask(4, "Study Database", "CS"),
                    StudyTask(5, "Prepare for Quiz", "CS")
                )
            )
        )
    }

    PlannerHomeScreen(
        uiState = uiState,
        onTaskClick = onTaskClick,
        onDoneChange = { taskId, isDone ->
            uiState = uiState.copy(
                tasks = uiState.tasks.map { task ->
                    if (task.id == taskId) {
                        task.copy(isDone = isDone)
                    } else {
                        task
                    }
                }
            )
        },
        modifier = modifier
    )
}
