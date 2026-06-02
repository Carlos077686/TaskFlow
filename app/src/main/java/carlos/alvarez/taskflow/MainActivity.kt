package carlos.alvarez.taskflow

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import carlos.alvarez.taskflow.ui.theme.TaskFlowTheme
import navigation.AppNavigation

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TaskFlowTheme {
                AppNavigation()
            }
        }
    }
}