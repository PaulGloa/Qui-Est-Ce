package vue

import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.geometry.Insets
import javafx.geometry.Pos
import javafx.scene.control.Button
import javafx.scene.control.Label
import javafx.scene.control.TextField
import javafx.scene.image.Image
import javafx.scene.image.ImageView
import javafx.scene.layout.VBox
import java.io.FileInputStream

class vueInscription : VBox() {
    val titre : Label = Label("Inscription")
    val labelPrenom = Label("Prénom : ")
    val textFieldPrenom = TextField()
    val labelNom = Label("Nom : ")
    val textFieldNom = TextField()
    val btnSuivant = Button("Suivant")
    val input = FileInputStream("images/iut.png")
    val iutImg = Image(input)
    val imgIut = ImageView(iutImg)

    init {
        // vbox
        this.alignment = Pos.CENTER

        //titre
        titre.style = "-fx-font-size: 16px; -fx-font-weight: bold;"
        setMargin(titre, Insets(0.0, 0.0, 30.0, 0.0))

        //textFieldPrenom
        textFieldPrenom.style = """
            -fx-background-color: D9D9D9;
            -fx-background-radius: 10px;
        """

        textFieldPrenom.maxWidth=180.0
        textFieldPrenom.minWidth=180.0
        textFieldPrenom.prefHeight=31.0

        //textFieldNom
        textFieldNom.style = """
            -fx-background-color: D9D9D9;
            -fx-background-radius: 10px;
        """

        textFieldNom.maxWidth=180.0
        textFieldNom.minWidth=180.0
        textFieldNom.prefHeight=31.0
        // image
        setMargin(imgIut, Insets(30.0, 0.0, 10.0, 0.0))
        imgIut.fitWidth = 180.0
        imgIut.fitHeight = 68.0

        labelNom.padding=Insets(10.0, 0.0, 10.0, 0.0)
        labelPrenom.padding=Insets(10.0, 0.0, 10.0, 0.0)


        //btnSuivant
        setMargin(btnSuivant, Insets(20.0, 0.0, 10.0, 0.0))
        btnSuivant.style="""
            -fx-font-size: 16px;
            -fx-pref-width: 123px;
            -fx-pref-height: 31px;
            -fx-background-radius: 10px;
            -fx-font-weight: bold;
            -fx-background-color: #559DE0;
            -fx-text-fill: white;
        """
        this.children.addAll(
            titre,
            labelPrenom,
            textFieldPrenom,
            labelNom,
            textFieldNom,
            btnSuivant,
            imgIut
        )
    }

    fun fixeControleurBtnSuivant(controleur : EventHandler<ActionEvent>) {
        this.btnSuivant.onAction = controleur
    }

    fun prenom() : String {
        return textFieldPrenom.text
    }

    fun nom() : String {
        return textFieldNom.text
    }
}