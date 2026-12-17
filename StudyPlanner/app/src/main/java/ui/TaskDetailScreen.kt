
package sa.edu.iau.cshj.studyplanner.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview

data class TaskDetailUiState(
    val title: String
)

@Composable
fun TaskDetailScreen(
    uiState: TaskDetailUiState,
    onShareClick: () -> Unit,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Task Details"
        )

        Text(
            text = uiState.title
        )

        Button(onClick = onShareClick) {
            Text("Share")
        }

        Button(onClick = onBackClick) {
            Text("Back")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TaskDetailPreviewOne() {
    TaskDetailScreen(
        uiState = TaskDetailUiState("Study Data Structures"),
        onShareClick = {},
        onBackClick = {}
    )
}

@Preview(showBackground = true)
@Composable
fun TaskDetailPreviewTwo() {
    TaskDetailScreen(
        uiState = TaskDetailUiState("Complete Android Lab"),
        onShareClick = {},
        onBackClick = {}
    )
}
