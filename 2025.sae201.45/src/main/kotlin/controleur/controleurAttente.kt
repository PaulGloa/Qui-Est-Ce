package controleur

import Main
import info.but1.sae2025.data.ETAPE
import javafx.animation.PauseTransition
import javafx.util.Duration

import modele.Client
import vue.vueAttente
import vue.vueChoixPerso
import vueConnexion

class controleurAttente(main : Main, client: Client, vueConnex :  vueConnexion, controleurBtnQuitter: controleurBtnQuitterJoueur) {
    val client = client
    val main = main
    val controleurBtnQuitter = controleurBtnQuitter
    val vueConnex = vueConnex

    init {
        actualiserEtat()
    }

    fun actualiserEtat() {
        print("ok")
        val etat = client.etatPartie()

        if (etat == ETAPE.INITIALISATION) {
            val vue = vueChoixPerso(client.grilleAdversaire(), client.getIp())

            val controleurSuivant = controleurBtnSuivantChoixPerso(main, client, vue)
            vue.fixeControleurBtnSuivant(controleurSuivant)
            vue.labelIdPartie.text = client.partieLoc.id.toString()
            vue.fixeControleurBtnQuitter(controleurBtnQuitterJoueur(main, vueConnex))

            main.scene.root = vue
        } else if (!controleurBtnQuitter.quit){
            val pause = PauseTransition(Duration.seconds(2.0))
            pause.setOnFinished {
                this.actualiserEtat()
            }
            pause.play()
        }
    }
}