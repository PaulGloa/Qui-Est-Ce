package controleur

import Main
import info.but1.sae2025.data.ETAPE
import javafx.animation.PauseTransition
import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.util.Duration
import modele.Client
import vue.vueEcranJeu

class controleurBtnEnvoyerQuestion(client: Client, vue : vueEcranJeu, main: Main) : EventHandler<ActionEvent> {
    val main = main
    val client = client
    val current = vue

    override fun handle(p0: ActionEvent?) {
        val question = current.champQuestion.text
        client.partieLoc.envoyerQuestion(question)
        current.afficherAttenteReponse(controleurAttenteReponse(current, client, main))
    }
}