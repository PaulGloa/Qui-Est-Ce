package controleur

import Main
import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.scene.control.Alert
import javafx.scene.control.ButtonType
import vueConnexion

class controleurBtnQuitterJoueur (main : Main, vue : vueConnexion) : EventHandler<ActionEvent> {
    val main : Main = main
    val connexion = vue
    var quit = false
    override fun handle(p0: ActionEvent?) {
        val confirmation : Alert = Alert(Alert.AlertType.CONFIRMATION)

        confirmation.title="Qui est-ce ?"
        confirmation.headerText=null
        confirmation.contentText="Voulez-vous vraiment quitter la partie ?"
        confirmation.graphic=null

        val result = confirmation.showAndWait()

        if (result.isPresent() && result.get() == ButtonType.OK) {
            this.quit = true
            main.scene.root = connexion

        } else if (result.isPresent() && result.get() == ButtonType.CANCEL) {
            confirmation.close()
        }
    }
}