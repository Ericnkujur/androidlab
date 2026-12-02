package com.example.profile.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.profile.R
import kotlinx.coroutines.delay

@Composable
fun ProfileScreen(
    onLogout: () -> Unit
) {

    var showContact by remember { mutableStateOf(false) }

    val counterLimit = 10
    var counter by remember { mutableStateOf(0) }

    LaunchedEffect(Unit) {
        while (true) {
            delay(1000)

            counter = if (counter >= counterLimit) {
                0
            } else {
                counter + 1
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // Profile photo
        Image(
            painter = painterResource(id = R.drawable.profile),
            contentDescription = "Profile photo",
            modifier = Modifier
                .size(110.dp)
                .clip(CircleShape)
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Eric Namit Kujur",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "MCA Student | NIT Kurukshetra",
            fontSize = 15.sp
        )

        Text(
            text = "Machine Learning • Software Development",
            fontSize = 13.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Profile statistics
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            ProfileStat(number = "2", label = "Projects")
            ProfileStat(number = "5+", label = "Skills")
            ProfileStat(number = "MCA", label = "Education")
        }

        Spacer(modifier = Modifier.height(20.dp))
        HorizontalDivider()

        // About me
        ProfileSection(title = "About Me") {
            Text(
                text = "I am a postgraduate Computer Science student " +
                        "at NIT Kurukshetra. I enjoy building software " +
                        "applications, exploring machine learning and " +
                        "working on practical technical problems."
            )
        }

        // Interests
        ProfileSection(title = "My Interests") {
            Text(text = "• Machine Learning")
            Text(text = "• Backend Development")
            Text(text = "• Problem Solving")
            Text(text = "• Learning New Technologies")
        }

        // Skills
        ProfileSection(title = "My Skills") {
            Text(text = "Programming: Python, C/C++, SQL")
            Text(text = "Machine Learning: Scikit-learn, Librosa")
            Text(text = "Frameworks: Flask, FastAPI")
            Text(text = "Tools: Git, Jupyter, VS Code")
            Text(text = "Databases: MySQL, ChromaDB")
        }

        // Projects
        ProfileSection(title = "Featured Projects") {

            Text(
                text = "JanSahayak",
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Python • Groq • ChromaDB • Streamlit",
                fontSize = 12.sp
            )

            Spacer(modifier = Modifier.height(5.dp))

            Text(
                text = "A scholarship assistant that helps students " +
                        "discover government schemes and check eligibility " +
                        "using official documents."
            )

            Spacer(modifier = Modifier.height(14.dp))

            Text(
                text = "Interview Confidence Classifier",
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Python • Scikit-learn • Librosa • FastAPI",
                fontSize = 12.sp
            )

            Spacer(modifier = Modifier.height(5.dp))

            Text(
                text = "A machine learning application that classifies " +
                        "speech confidence into LOW, MEDIUM and HIGH " +
                        "categories using audio features."
            )
        }

        // Education
        ProfileSection(title = "Education") {
            Text(
                text = "Master of Computer Applications",
                fontWeight = FontWeight.Bold
            )
            Text(text = "NIT Kurukshetra | CGPA: 8.5")

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Bachelor of Computer Applications",
                fontWeight = FontWeight.Bold
            )
            Text(text = "Maharaja Surajmal Institute | CGPA: 8.6")
        }

        ProfileSection(title = "Live Counter") {
            Text(
                text = "$counter",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Resets after $counterLimit"
            )
        }

        // Contact button
        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = { showContact = !showContact },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = if (showContact) "Hide Contact"
                else "Contact Me"
            )
        }

        if (showContact) {
            Spacer(modifier = Modifier.height(10.dp))
            Text(text = "ericnkujur@gmail.com")
            Text(text = "+91-9667667806")
        }

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedButton(
            onClick = onLogout,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = Color.Black
            )
        ) {
            Text("Logout")
        }

        Spacer(modifier = Modifier.height(20.dp))
    }
}

@Composable
fun ProfileStat(number: String, label: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = number,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = label,
            fontSize = 13.sp
        )
    }
}

@Composable
fun ProfileSection(
    title: String,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp)
    ) {
        Text(
            text = title,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(6.dp))
        HorizontalDivider()
        Spacer(modifier = Modifier.height(8.dp))

        content()
    }
}