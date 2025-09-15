package controleur

import Main
import info.but1.sae2025.data.ETAPE
import javafx.animation.PauseTransition
import javafx.util.Duration
import modele.Client
import vue.vueEcranJeu

class controleurAttenteQuestion(vue : vueEcranJeu, client: Client, main: Main) {
    val client = client
    val current = vue
    val main = main

    init {
        current.btnTrouver.isVisible = false
        actualiserEtat()
    }

    fun actualiserEtat() {
        print("ok")
        val etat = client.etatPartie()

        if (etat == ETAPE.ATTENTE_REPONSE) {
            val question = client.partieLoc.recevoirQuestion()
            current.afficherQuestionRecue(question)
            current.fixeBtnNon(controleurBtnNon(current, client, main))
            current.fixeBtnOui(controleurBtnOui(current, client, main))
        } else {
            val pause = PauseTransition(Duration.seconds(2.0))
            pause.setOnFinished {
                this.actualiserEtat()
            }
            pause.play()
        }

    }
}