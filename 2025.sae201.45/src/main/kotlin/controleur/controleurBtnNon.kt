package controleur

import Main
import javafx.event.ActionEvent
import javafx.event.EventHandler
import modele.Client
import vue.vueEcranJeu

class controleurBtnNon(vue : vueEcranJeu, client: Client, main: Main) : EventHandler<ActionEvent> {
    val client = client
    val current = vue
    val main = main
    override fun handle(p0: ActionEvent?) {
        client.partieLoc.envoyerReponse("non")
        current.afficherAttenteValidation(controleurAttenteValidation(current, client, main))
    }
}