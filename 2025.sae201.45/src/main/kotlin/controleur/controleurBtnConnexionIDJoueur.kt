package controleur

import Main
import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.scene.control.Alert
import javafx.scene.control.ButtonType
import modele.Client
import vue.vueIDJoueur
import vueConnexion

class controleurBtnConnexionIDJoueur(main : Main, client: Client) : EventHandler<ActionEvent> {
    val main : Main = main
    val client = client
    override fun handle(p0: ActionEvent?) {

        val confirmation : Alert = Alert(Alert.AlertType.CONFIRMATION)

        confirmation.title="Qui est-ce ?"
        confirmation.headerText=null
        confirmation.contentText="N'oubliez pas de retenir vos informations de connexion"
        confirmation.graphic=null

        val result = confirmation.showAndWait()

        val vue = vueConnexion()

        if (result.isPresent() && result.get() == ButtonType.OK) {
            confirmation.close()
            vue.textFieldClef.text = client.cleJoueur()
            vue.textFieldIdentifiant.text = client.idJoueur().toString()
            vue.fixeControleurBtnCreerConnexion(controleurBtnCreerConnexion(main, vue, client))
            vue.fixeControleurBtnRejoindreConnexion(controleurBtnRejoindreConnexion(main, vue, client))
            main.scene.root = vue

        } else if (result.isPresent() && result.get() == ButtonType.CANCEL) {
            confirmation.close()
        }
    }
}