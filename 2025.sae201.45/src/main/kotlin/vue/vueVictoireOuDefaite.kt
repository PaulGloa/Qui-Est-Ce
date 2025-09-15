package vue

import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.geometry.Insets
import javafx.geometry.Pos
import javafx.scene.control.Button
import javafx.scene.control.Label
import javafx.scene.image.Image
import javafx.scene.image.ImageView
import javafx.scene.layout.HBox
import java.io.FileInputStream
import javafx.scene.layout.VBox

class vueVictoireOuDefaite(estGagnant : Boolean) : VBox() {
    val hboxBouton = HBox()

    val text : Label
    val boutonQuitter : Button = Button("Quitter")
    val boutonRejouer : Button = Button("Rejouer")
    val input = FileInputStream("images/iut.png")
    val iutImg = Image(input)
    val imgIut = ImageView(iutImg)

    init {
        if (estGagnant == true) {
            text = Label("Félicitations, vous avez gagné ! C'était bien le personnage de Joueur 2 !")
        } else {
            text = Label("Votre adversaire a trouvé votre personnage, vous avez perdu !")
        }

        alignment = Pos.CENTER
        text.style = "-fx-font-size: 20px; -fx-text-alignment: center;"

        boutonQuitter.style="""
            -fx-font-size: 16px;
            -fx-pref-width: 123px;
            -fx-pref-height: 41px;
            -fx-background-radius: 10px;
            -fx-font-weight: bold;
            -fx-background-color: #559DE0;
            -fx-text-fill: white;
        """

        boutonRejouer.style="""
            -fx-font-size: 16px;
            -fx-pref-width: 123px;
            -fx-pref-height: 41px;
            -fx-background-radius: 10px;
            -fx-font-weight: bold;
            -fx-background-color: #559DE0;
            -fx-text-fill: white;
        """

        text.isWrapText = true
        text.alignment = Pos.CENTER
        setMargin(text, Insets(10.0, 20.0, 80.0, 20.0))

        hboxBouton.alignment = Pos.CENTER
        hboxBouton.spacing = 50.0
        hboxBouton.children.addAll(boutonQuitter, boutonRejouer)

        imgIut.fitWidth = 180.0
        imgIut.fitHeight = 68.0
        setMargin(imgIut, Insets(50.0, 0.0, 10.0, 0.0))

        this.children.addAll(text, hboxBouton, imgIut)
    }

    fun fixeControleurBtnQuitter(controleur : EventHandler<ActionEvent>) {
        this.boutonQuitter.onAction = controleur
    }
}