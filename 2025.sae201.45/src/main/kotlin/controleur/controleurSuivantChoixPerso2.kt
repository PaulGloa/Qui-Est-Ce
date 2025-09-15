package controleur

import Main
import javafx.event.ActionEvent
import javafx.scene.control.Alert
import javafx.scene.control.ButtonType
import modele.Client
import vue.vueChoixPerso
import vue.vueEcranJeu
import vue.vueMauvaisGuess
import vue.vueVictoireOuDefaite
import vueConnexion

class   controleurSuivantChoixPerso2(main: Main, client : Client, vue : vueChoixPerso, vueEcran : vueEcranJeu) : controleurBtnSuivantChoixPerso(main, client, vue) {

    val vueEcran = vueEcran

    override fun handle(event: ActionEvent?) {


        val confirmation : Alert = Alert(Alert.AlertType.CONFIRMATION)

        confirmation.title="Qui est-ce ?"
        confirmation.headerText=null
        confirmation.contentText="Êtes-vous sûr de répondre ce personnage ?"
        confirmation.graphic=null

        val result = confirmation.showAndWait()

        if (result.isPresent() && result.get() == ButtonType.OK) {

            val posPersoSelectionne = current.lienTabGrille[current.selectedIndex]
            val reponse = super.client.partieLoc.guess(posPersoSelectionne[0], posPersoSelectionne[1])

            if (reponse) {
                val vue = vueVictoireOuDefaite(reponse)
                vue.fixeControleurBtnQuitter(controleurBtnQuitterEcranFin(main, vueConnexion()))
                super.main.scene.root = vue
            } else {
                println("reponse")
                super.client.etatPartie()
                vueEcran.afficherAttenteQuestion(controleurAttenteQuestion(vueEcran, client, main))
                main.scene.root = vueEcran
            }
        } else if (result.isPresent() && result.get() == ButtonType.CANCEL) {
            confirmation.close()
        }
    }
}