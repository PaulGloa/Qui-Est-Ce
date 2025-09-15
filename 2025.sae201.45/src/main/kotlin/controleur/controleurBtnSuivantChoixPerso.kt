package controleur

import Main
import info.but1.sae2025.data.ETAPE
import javafx.animation.PauseTransition
import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.scene.control.Alert
import javafx.scene.control.ButtonType
import javafx.util.Duration
import modele.Client
import vue.vueChoixPerso
import vue.vueEcranJeu
import vueConnexion

open class controleurBtnSuivantChoixPerso(val main: Main, val client: Client, vue : vueChoixPerso) : EventHandler<ActionEvent> {
    open val tab = client.grille()
    open val ip = client.getIp()
    open val current = vue

    override fun handle(event: ActionEvent?) {
        val confirmation : Alert = Alert(Alert.AlertType.CONFIRMATION)

        confirmation.title="Qui est-ce ?"
        confirmation.headerText=null
        confirmation.contentText="Êtes-vous sûr de choisir ce personnage ?"
        confirmation.graphic=null

        val result = confirmation.showAndWait()

        if (result.isPresent() && result.get() == ButtonType.OK) {
            confirmation.close()
            println("Bouton Suivant cliqué")
            val posPersoSelectionne = current.lienTabGrille[current.selectedIndex]
            client.partieLoc.choisirPers(posPersoSelectionne[0], posPersoSelectionne[1])

            this.actualiserEtat()

        } else if (result.isPresent() && result.get() == ButtonType.CANCEL) {
            confirmation.close()
        }

    }

    fun actualiserEtat() {
        print("ok")
        val etat = client.etatPartie()

        if (etat == ETAPE.ATTENTE_QUESTION) {
            val vue = vueEcranJeu(tab, ip, client.partieLoc.persChoisi.url)

            vue.fixeBtnTrouve(controleurBtnTrouve(main, vue, client))
            vue.labelIdPartie.text = client.partieLoc.id.toString()
            vue.labelNomJoueur.text = "${client.partieLoc.persChoisi.prenom} ${client.partieLoc.persChoisi.nom}"
            vue.fixeControleurBtnQuitter(controleurBtnQuitterJoueur(main, vueConnexion()))

            if (client.partieLoc.etat.idJoueurQuestionCourante == client.idJoueur()) {
                vue.fixeBtnEnvoyerEcranJeu(controleurBtnEnvoyerQuestion(client, vue, main))
                main.scene.root = vue
            } else {
                vue.afficherAttenteQuestion(controleurAttenteQuestion(vue, client, main))
                main.scene.root = vue
            }

        } else {
            val pause = PauseTransition(Duration.seconds(2.0))
            pause.setOnFinished {
                this.actualiserEtat()
            }
            pause.play()
        }
    }
}