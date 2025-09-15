package controleur

import Main
import info.but1.sae2025.data.ETAPE
import javafx.animation.PauseTransition
import javafx.util.Duration
import modele.Client
import vue.vueEcranJeu

class controleurAttenteReponse(vue : vueEcranJeu, client: Client, main: Main) {
    val main = main
    val client = client
    val current = vue

    init {
        actualiserEtat()
    }

    fun actualiserEtat() {
        print("ok")
        val etat = client.etatPartie()

        if (etat == ETAPE.ATTENTE_REFLEXION) {
            current.btnTrouver.isVisible = true
            val question = client.partieLoc.recevoirQuestion()
            val reponse = client.partieLoc.recevoirReponse()
            current.afficherResultat(question, reponse)
            current.fixeBtnValidation(controleurBtnValidation(current, client, main))
        } else {
            val pause = PauseTransition(Duration.seconds(2.0))
            pause.setOnFinished {
                this.actualiserEtat()
            }
            pause.play()
        }

    }
}