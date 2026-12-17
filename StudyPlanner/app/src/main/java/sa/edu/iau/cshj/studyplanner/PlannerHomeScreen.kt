

package sa.edu.iau.cshj.studyplanner

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun PlannerHomeScreen(
    uiState: PlannerUiState,
    onCompleteTask: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        Text(
            text = "Hello, ${uiState.name}!",
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = "Your Study Planner",
            style = MaterialTheme.typography.titleLarge
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant
            )
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text(
                    text = "Tasks Progress",
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "${uiState.completedTasks} of ${uiState.totalTasks} tasks done",
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }

        Button(
            onClick = onCompleteTask,
            enabled = uiState.completedTasks < uiState.totalTasks,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Complete a Task")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PlannerHomePreview() {
    MaterialTheme {
        PlannerHomeScreen(
            uiState = PlannerUiState(
                name = "Rawan",
                totalTasks = 7,
                completedTasks = 3
            ),
            onCompleteTask = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PlannerHomeCompletedPreview() {
    MaterialTheme {
        PlannerHomeScreen(
            uiState = PlannerUiState(
                name = "Rawan",
                totalTasks = 7,
                completedTasks = 7
            ),
            onCompleteTask = {}
        )
    }
}
