package controleur

import Main
import javafx.event.ActionEvent
import javafx.event.EventHandler
import modele.Client
import vue.vueIDJoueur
import vue.vueInscription

class controleurBtnSuivantInscription(main : Main, client: Client, vue : vueInscription) : EventHandler<ActionEvent> {
    val main : Main = main
    val client = client
    val currentVue : vueInscription = vue

    override fun handle(p0: ActionEvent?) {
        val vue = vueIDJoueur()
        vue.fixeControleurBtnConnexion(controleurBtnConnexionIDJoueur(main, client))
        client.nouveauJoueur(currentVue.nom(), currentVue.prenom())

        vue.labelCle.text = client.cleJoueur()
        vue.labelIdentifiant.text = client.idJoueur().toString()
        this.main.scene.root = vue
    }
}