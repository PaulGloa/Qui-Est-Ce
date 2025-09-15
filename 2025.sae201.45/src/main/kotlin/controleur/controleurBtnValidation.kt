package controleur

import Main
import javafx.event.ActionEvent
import javafx.event.EventHandler
import modele.Client
import vue.vueEcranJeu

class controleurBtnValidation(vue : vueEcranJeu, client: Client, main: Main) : EventHandler<ActionEvent> {
    val main = main
    val current = vue
    val client = client

    override fun handle(p0: ActionEvent?) {
        current.btnTrouver.isVisible = false
        current.afficherAttenteQuestion(controleurAttenteQuestion(current, client, main))
        client.partieLoc.essaieEncore()
    }
}