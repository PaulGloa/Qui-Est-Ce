package controleur

import Main
import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.scene.control.Alert
import javafx.scene.control.ButtonType
import modele.Client
import vue.vueAttente
import vueConnexion

class controleurBtnCreerConnexion (main : Main, vue : vueConnexion, client: Client) : EventHandler<ActionEvent> {
    val main : Main = main
    val current = vue
    val client = client
    override fun handle(p0: ActionEvent?) {
        if ((current.textFieldClef.text == "") or (current.textFieldIdentifiant.text == "")) {

            val confirmation: Alert = Alert(Alert.AlertType.INFORMATION)
            confirmation.title = "Qui est-ce ?"
            confirmation.headerText = null
            confirmation.contentText = "Un champ est vide"
            confirmation.graphic = null

            val result = confirmation.showAndWait()
            if (result.isPresent() && result.get() == ButtonType.OK) {
                confirmation.close()
            }
        }
        else {
            var id = client.partie(current.textFieldIdentifiant.text.toInt(), current.textFieldClef.text)
            if (id != -1) {
                val attente = vueAttente()
                attente.labelIdPartie.text = id.toString()
                val controleurQuitter = controleurBtnQuitterJoueur(main, current)
                attente.fixeControleurAttente(controleurAttente(main, client, current,controleurQuitter))
                attente.fixeControleurBtnQuitter(controleurQuitter)
                main.scene.root = attente
            }
        }
    }
}