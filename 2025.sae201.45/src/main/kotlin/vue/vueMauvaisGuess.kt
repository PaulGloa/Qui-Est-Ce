package vue

import javafx.geometry.Insets
import javafx.geometry.Pos
import javafx.scene.control.Button
import javafx.scene.control.Label
import javafx.scene.image.Image
import javafx.scene.image.ImageView
import javafx.scene.layout.HBox
import javafx.scene.layout.VBox
import javafx.scene.layout.VBox.setMargin
import java.io.FileInputStream

class vueMauvaisGuess() : VBox() {
    val text : Label = Label("Mauvaise réponse ! Le personnage de Joueur 2 n’est pas Elmon Gloallers !")
    val boutonContinuer : Button = Button("Continuer la partie")
    val input = FileInputStream("images/iut.png")
    val iutImg = Image(input)
    val imgIut = ImageView(iutImg)

    init {
        alignment = Pos.CENTER
        text.style = "-fx-font-size: 18px; -fx-text-alignment: center;"

        boutonContinuer.style="""
            -fx-font-size: 16px;
            -fx-pref-width: 200px;
            -fx-pref-height: 41px;
            -fx-background-radius: 10px;
            -fx-font-weight: bold;
            -fx-background-color: #559DE0;
            -fx-text-fill: white;
        """

        text.isWrapText = true
        text.alignment = Pos.CENTER
        setMargin(text, Insets(10.0, 20.0, 50.0, 20.0))

        imgIut.fitWidth = 180.0
        imgIut.fitHeight = 68.0
        setMargin(imgIut, Insets(50.0, 0.0, 10.0, 0.0))

        this.children.addAll(text, boutonContinuer, imgIut)
    }
}