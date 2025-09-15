package controleur

import Main
import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.scene.control.Alert
import javafx.scene.control.ButtonType
import modele.Client
import vue.vueChoixPerso
import vueConnexion

class controleurBtnRejoindreConnexion (main : Main, vue : vueConnexion, client: Client) : EventHandler<ActionEvent> {
    val main : Main = main
    val current = vue
    val client = client
    override fun handle(p0: ActionEvent?) {
        if ((current.textFieldClef.text == "") or (current.textFieldIdentifiant.text == "") or (current.textFieldIdPartie.text == "")) {
            val information: Alert = Alert(Alert.AlertType.INFORMATION)
            information.title = "Qui est-ce ?"
            information.headerText = null
            information.contentText = "Un champ est vide"
            information.graphic = null
            val result = information.showAndWait()
            if (result.isPresent() && result.get() == ButtonType.OK) {
                information.close()
            }
        }
        else {
            var id = client.partie(current.textFieldIdentifiant.text.toInt(), current.textFieldClef.text, current.textFieldIdPartie.text.toInt())
            if (id != -1) {
                val choixPerso = vueChoixPerso(client.grilleAdversaire(), client.getIp())
                val controleurSuivant = controleurBtnSuivantChoixPerso(main, client, choixPerso)
                choixPerso.labelIdPartie.text = id.toString()
                choixPerso.fixeControleurBtnQuitter(controleurBtnQuitterJoueur(main, current))
                choixPerso.fixeControleurBtnSuivant(controleurSuivant)
                main.scene.root = choixPerso
            }

        }
    }
}