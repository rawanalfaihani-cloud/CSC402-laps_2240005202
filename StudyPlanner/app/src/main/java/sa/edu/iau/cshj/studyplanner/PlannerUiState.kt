
package sa.edu.iau.cshj.studyplanner

data class PlannerUiState(
    val name: String = "Student",
    val tasks: List<StudyTask> = emptyList()
)
