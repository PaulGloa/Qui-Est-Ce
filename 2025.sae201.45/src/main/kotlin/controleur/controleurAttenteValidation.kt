package controleur

import Main
import info.but1.sae2025.data.ETAPE
import javafx.animation.PauseTransition
import javafx.util.Duration
import modele.Client
import vue.vueEcranJeu
import vue.vueVictoireOuDefaite

class controleurAttenteValidation(vue : vueEcranJeu, client: Client, main: Main) {
    val main = main
    val client = client
    val current = vue

    fun actualiserEtat() {
        val etat = client.etatPartie()

        if (etat == ETAPE.ATTENTE_QUESTION) {
            println("ça passe la dedans")
            current.afficherQuestionPosee()
            current.fixeBtnEnvoyerEcranJeu(controleurBtnEnvoyerQuestion(client, current, main))
        } else if (etat == ETAPE.TERMINEE) {
            main.scene.root = vueVictoireOuDefaite(false)
        }else {
            val pause = PauseTransition(Duration.seconds(2.0))
            pause.setOnFinished {
                this.actualiserEtat()
            }
            pause.play()
        }

    }

}