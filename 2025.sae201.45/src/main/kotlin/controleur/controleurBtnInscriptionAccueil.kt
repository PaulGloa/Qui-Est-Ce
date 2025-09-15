package controleur


import Main
import info.but1.sae2025.QuiEstCeClient
import javafx.event.ActionEvent
import javafx.event.EventHandler
import modele.Client
import vue.vueAccueil
import vue.vueInscription

class controleurBtnInscriptionAccueil(main : Main, vue : vueAccueil) : EventHandler<ActionEvent> {
    val main : Main = main
    var client : Client? = null
    val current = vue
    override fun handle(p0: ActionEvent?) {
        client = Client(QuiEstCeClient(current.textFieldIp.text, 8080))
        client!!.connexionServeur(current.textFieldIp.text)
        val inscription : vueInscription = vueInscription()
        inscription.fixeControleurBtnSuivant(controleurBtnSuivantInscription(main, client!!, inscription))
        main.scene.root = inscription

    }

}