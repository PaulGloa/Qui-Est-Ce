package controleur

import Main
import javafx.event.ActionEvent
import javafx.event.EventHandler
import modele.Client
import vue.vueChoixPerso
import vue.vueEcranJeu
import vueConnexion

class controleurBtnTrouve (main : Main, vue : vueEcranJeu, client: Client) : EventHandler<ActionEvent> {
    val main : Main = main
    val current = vue
    val client = client

    override fun handle(p0: ActionEvent?) {
        val choix = vueChoixPerso(client.grille(), client.getIp())
        choix.fixeControleurBtnSuivant(controleurSuivantChoixPerso2(main, client, choix, current))
        main.scene.root = choix
    }
}