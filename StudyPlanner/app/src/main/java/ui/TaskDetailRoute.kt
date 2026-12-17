
package sa.edu.iau.cshj.studyplanner.ui

import android.content.Intent
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext

@Composable
fun TaskDetailRoute(
    taskId: Int,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    val taskTitle = "Study Task #$taskId"

    TaskDetailScreen(
        uiState = TaskDetailUiState(title = taskTitle),
        onShareClick = {
            val sendIntent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(
                    Intent.EXTRA_TEXT,
                    "Today I am working on: $taskTitle"
                )
            }

            context.startActivity(
                Intent.createChooser(sendIntent, "Share task")
            )
        },
        onBackClick = onBackClick,
        modifier = modifier
    )
}
