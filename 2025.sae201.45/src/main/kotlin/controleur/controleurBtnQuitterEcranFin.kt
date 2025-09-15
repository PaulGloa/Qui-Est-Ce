package controleur

import Main
import javafx.event.ActionEvent
import javafx.event.EventHandler
import vueConnexion

class controleurBtnQuitterEcranFin  (main : Main, vue : vueConnexion) : EventHandler<ActionEvent> {
    val main : Main = main
    val connexion = vue
    var quit = false
    override fun handle(p0: ActionEvent?) {
        this.quit = true
        main.scene.root = connexion
    }
}