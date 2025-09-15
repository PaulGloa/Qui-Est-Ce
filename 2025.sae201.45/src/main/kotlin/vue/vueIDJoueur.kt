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

class vueIDJoueur : VBox() {
    val titre: Label = Label("Qui est-ce ?")
    val titreIdentifiant: Label = Label("Identifiant :")
    val labelIdentifiant: Label = Label("08")
    val titreCle: Label = Label("Clé :")
    val labelCle: Label = Label("Psb51#")
    val btnConnexion: Button = Button("Connexion")
    val input = FileInputStream("images/iut.png")
    val iutImg: Image = Image(input)
    val imgIut: ImageView = ImageView(iutImg)

    init {
        // VBox
        this.alignment = Pos.CENTER
        this.spacing = 10.0
        this.style = "-fx-background-color: #FFFFFF;"

        // Titre
        titre.style = "-fx-font-size: 18px; -fx-font-weight: bold;"
        setMargin(titre, Insets(20.0, 0.0, 20.0, 0.0))

        // label Identifiant
        labelIdentifiant.style = """
            -fx-background-color: #D9D9D9;
            -fx-background-radius: 10px;
        """
        labelIdentifiant.maxWidth = 180.0
        labelIdentifiant.minWidth = 180.0
        labelIdentifiant.prefHeight = 31.0
        labelIdentifiant.alignment = Pos.CENTER

        // label Clé
        labelCle.style = """
            -fx-background-color: #D9D9D9;
            -fx-background-radius: 10px;
        """
        labelCle.maxWidth = 315.0
        labelCle.minWidth = 315.0
        labelCle.prefHeight = 31.0
        labelCle.alignment = Pos.CENTER

        // Image
        setMargin(imgIut, Insets(30.0, 0.0, 10.0, 0.0))
        imgIut.fitWidth = 180.0
        imgIut.fitHeight = 68.0

        // Button Connexion
        setMargin(btnConnexion, Insets(20.0, 0.0, 10.0, 0.0))
        btnConnexion.style = """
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
            titreIdentifiant,
            labelIdentifiant,
            titreCle,
            labelCle,
            btnConnexion,
            imgIut
        )
    }

    fun fixeControleurBtnConnexion(controleur : EventHandler<ActionEvent>) {
        this.btnConnexion.onAction = controleur
    }
}
