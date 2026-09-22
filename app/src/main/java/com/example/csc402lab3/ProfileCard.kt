package com.example.csc402lab3
import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.csc402lab3.ui.theme.CSC402Lab3Theme


data class Student(
    val name: String,
    val program: String,
    val gpa: String,
    val email: String,
    val city: String

)


val sampleStudent = Student(

name = "Abdulrahman Al-Mutairi",
program = "Software Engineering",
gpa = "4.85",
email = "abdulrahman@iau.edu.sa",
city = "Dammam"
)

@Composable
fun StudentCard(
    student: Student,
    modifier: Modifier = Modifier

) {

    Card(
                modifier = modifier.fillMaxWidth()
    ) {

        Column() {

            Row(
                        verticalAlignment = Alignment.CenterVertically
            ) {
                Box {
                    Box(
                                modifier = Modifier
                                    .size(52.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.primary),
                                contentAlignment = Alignment.Center
                    ) {
                        Text(
                                    text = student.name.first().toString(),
                                    color = MaterialTheme.colorScheme.onPrimary
                        )
                    }
                    Box(
                                modifier = Modifier
                                    .align(Alignment.BottomEnd)
                            .size(14.dp)

                            .border(
                                        width = 2.dp,
                                        color = MaterialTheme.colorScheme.surface,
                                        shape = CircleShape

                            )
                            .background(
                                        MaterialTheme.colorScheme.tertiary,
                                        CircleShape
                            )
                    )
                }
                Spacer(
                            modifier = Modifier.width(12.dp)
                )
                Column(
                            modifier = Modifier.weight(1f)
                ) {
                    Text(
                                text = student.name,
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                                text = student.program,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Text(
                            text = student.gpa,
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.primary
                )
            }
            HorizontalDivider()

            Text(
                        text = student.email,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Text(
                        text = student.city,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
@Preview(
            name = "Light",
            showBackground = true
)
@Preview(
            name = "Dark",
            showBackground = true,
            uiMode = Configuration.UI_MODE_NIGHT_YES
)

@Composable
private fun StudentCardPreview() {

    CSC402Lab3Theme {
        StudentCard(
                    student = sampleStudent
        )
    }
}

