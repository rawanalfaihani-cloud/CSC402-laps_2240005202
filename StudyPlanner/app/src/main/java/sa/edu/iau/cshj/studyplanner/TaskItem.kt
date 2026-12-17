
package sa.edu.iau.cshj.studyplanner

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun TaskItem(
    task: StudyTask,
    onTaskClick: (Int) -> Unit,
    onDoneChange: (Int, Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable {
                onTaskClick(task.id)
            }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = task.isDone,
                onCheckedChange = { checked ->
                    onDoneChange(task.id, checked)
                }
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column {
                Text(text = task.title)
                Text(text = task.course)
            }
        }
    }
}

@Composable
@androidx.compose.ui.tooling.preview.Preview(showBackground = true)
fun TaskItemNotDonePreview() {
    TaskItem(
        task = StudyTask(
            id = 1,
            title = "Study Data Structures",
            course = "CS"
        ),
        onTaskClick = {},
        onDoneChange = { _, _ -> }
    )
}

@Composable
@androidx.compose.ui.tooling.preview.Preview(showBackground = true)
fun TaskItemDonePreview() {
    TaskItem(
        task = StudyTask(
            id = 2,
            title = "Complete Android Lab",
            course = "CSC 402",
            isDone = true
        ),
        onTaskClick = {},
        onDoneChange = { _, _ -> }
    )
}
