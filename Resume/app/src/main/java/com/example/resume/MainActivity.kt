
package com.example.resume

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.resume.ui.theme.ResumeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            ResumeTheme {
                ResumeScreen()
            }
        }
    }
}

@Composable
fun ResumeScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {

        // Profile and photo
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            Image(
                painter = painterResource(id = R.drawable.profile),
                contentDescription = "Profile Photo",
                modifier = Modifier.size(100.dp),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = "Eric Namit Kujur",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(text = "524110005")
                Text(text = "Master of Computer Applications")
                Text(text = "NIT Kurukshetra")
                Text(text = "+91-9667667806")
                Text(text = "ericnkujur@gmail.com", fontSize = 12.sp)
                Text(text = "GitHub | LinkedIn")
            }
        }

        Spacer(modifier = Modifier.height(12.dp))
        HorizontalDivider(color = Color.DarkGray)

        // Summary
        ResumeSection(title = "SUMMARY") {
            Text(
                text = "Postgraduate Computer Science student with " +
                        "project-driven experience in software development, " +
                        "machine learning and backend systems. Proficient in " +
                        "Python and C/C++, with experience in data processing, " +
                        "REST APIs, machine learning and statistical analysis."
            )
        }

        // Education
        ResumeSection(title = "EDUCATION") {
            Text(
                text = "MCA - National Institute of Technology, Kurukshetra",
                fontWeight = FontWeight.Bold
            )
            Text(text = "CGPA: 8.5 | 2024 - Present")

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "BCA - Maharaja Surajmal Institute, New Delhi",
                fontWeight = FontWeight.Bold
            )
            Text(text = "CGPA: 8.6 | 2021 - 2024")

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Senior Secondary - Mount St. Mary's School",
                fontWeight = FontWeight.Bold
            )
            Text(text = "CBSE | 83.6% | 2021")

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Matriculation - Mount St. Mary's School",
                fontWeight = FontWeight.Bold
            )
            Text(text = "CBSE | 73.2% | 2019")
        }

        // Projects
        ResumeSection(title = "PROJECTS") {
            Text(
                text = "JanSahayak",
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
            Text(
                text = "Python, Pydantic, Groq, ChromaDB, Streamlit",
                fontSize = 13.sp
            )

            Spacer(modifier = Modifier.height(5.dp))

            Text(
                text = "• Built an assistant to help students discover " +
                        "government scholarship schemes and check eligibility " +
                        "against 17+ schemes using official documents."
            )
            Text(
                text = "• Used semantic retrieval and a rule-based " +
                        "eligibility engine to produce evidence-based results."
            )
            Text(
                text = "• Implemented a conversational interface with " +
                        "profile details and follow-up questions."
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Interview Confidence Classifier",
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
            Text(
                text = "Python, Scikit-learn, Librosa, FastAPI",
                fontSize = 13.sp
            )

            Spacer(modifier = Modifier.height(5.dp))

            Text(
                text = "• Built an SVM-based speech confidence classifier " +
                        "using 38 audio features extracted with Librosa."
            )
            Text(
                text = "• Classified speech into LOW, MEDIUM and HIGH " +
                        "confidence categories."
            )
            Text(
                text = "• Created a FastAPI service for audio uploads " +
                        "and model predictions."
            )
        }

        // Technical Skills
        ResumeSection(title = "TECHNICAL SKILLS") {
            Text(buildString {
                append("Languages: Python, C/C++, SQL, HTML/CSS\n")
                append("ML: Scikit-learn, Feature Engineering, Librosa\n")
                append("Frameworks: Flask, FastAPI\n")
                append("Data: pandas, NumPy, Matplotlib, Seaborn\n")
                append("Tools: Git, VS Code, Jupyter, Google Colab\n")
                append("Database: MySQL\n")
                append("Other: RAG, ChromaDB, Prompt Engineering")
            })
        }

        // Courses
        ResumeSection(title = "KEY COURSES TAKEN") {
            Text(
                text = "Data Structures and Algorithms, Object Oriented " +
                        "Programming, Operating Systems, Database Management " +
                        "Systems and Machine Learning."
            )
        }
    }
}

@Composable
fun ResumeSection(
    title: String,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp)
    ) {
        Text(
            text = title,
            fontSize = 17.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(4.dp))
        HorizontalDivider(color = Color.Gray)
        Spacer(modifier = Modifier.height(7.dp))

        content()
    }
}
