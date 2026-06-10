package ni.edu.uam.calculadora

import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class PantallaCalculadoraTest {

    // Use createAndroidComposeRule with MainActivity so the activity and Compose are available
    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun verificarBotonYResultado() {
        // La actividad ya se inicia por la regla; si se quisiera usar setContent, se puede.
        // Presionar el botón con texto "Calcular"
        composeTestRule
            .onNodeWithText("Calcular")
            .performClick()

        // Verificar que el Text con testTag "resultado" muestre "8"
        composeTestRule
            .onNodeWithTag("resultado")
            .assertTextEquals("8")
    }

    @Test
    fun verificarSegundoBotonMultiplicar() {
        // Presionar el botón con texto "Multiplicar"
        composeTestRule
            .onNodeWithText("Multiplicar")
            .performClick()

        // Verificar que el Text con testTag "resultado" muestre "6"
        composeTestRule
            .onNodeWithTag("resultado")
            .assertTextEquals("6")
    }
}

