package vue

import controleur.controleurAttente
import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.geometry.Insets
import javafx.geometry.Pos
import javafx.scene.control.Button
import javafx.scene.control.Label
import javafx.scene.image.Image
import javafx.scene.image.ImageView
import javafx.scene.layout.HBox
import javafx.scene.layout.StackPane
import javafx.scene.layout.VBox
import java.io.FileInputStream

class vueAttente() : StackPane() {
    val labelJoueurs = Label("Joueurs : 1/2")
    val labelAttente = Label("En attente de joueurs...")
    val labelIdPartie = Label("Id Partie : 58")
    val btnQuitter = Button("Quitter")
    val imageViewIut: ImageView
    lateinit var controleur : controleurAttente

    init {
        // Image IUT
        val input = FileInputStream("images/iut.png")
        val iutImage = Image(input)
        imageViewIut = ImageView(iutImage)
        imageViewIut.fitWidth = 180.0
        imageViewIut.fitHeight = 68.0


        // ID Partie
        labelIdPartie.style = "-fx-background-color: #6E6E6E; -fx-text-fill: white; -fx-background-radius: 20px; -fx-padding: 5px 15px;"
        StackPane.setAlignment(labelIdPartie, Pos.TOP_RIGHT)
        StackPane.setMargin(labelIdPartie, Insets(20.0, 20.0, 0.0, 0.0))

        // Bouton Quitter
        btnQuitter.style = "-fx-background-color: #D8293A; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 10px; -fx-pref-width: 100px;"
        StackPane.setAlignment(btnQuitter, Pos.TOP_RIGHT)
        StackPane.setMargin(btnQuitter, Insets(60.0, 20.0, 0.0, 0.0))

        // Zone centrale
        val vboxCenter = VBox(15.0, labelJoueurs, labelAttente)
        vboxCenter.alignment = Pos.CENTER
        labelJoueurs.style = "-fx-font-size: 18px; -fx-background-color: lightgrey; -fx-background-radius: 15px; -fx-padding: 8px 20px;"
        labelAttente.style = "-fx-font-size: 16px;"

        // Logo en bas
        val vboxBas = VBox(imageViewIut)
        vboxBas.alignment = Pos.BOTTOM_CENTER
        VBox.setMargin(imageViewIut, Insets(30.0, 0.0, 10.0, 0.0))

        this.children.addAll(vboxCenter, vboxBas, labelIdPartie, btnQuitter)
        this.prefWidth = 600.0
        this.prefHeight = 400.0
        this.style = "-fx-background-color: white;"
    }
    fun fixeControleurBtnQuitter(controleur : EventHandler<ActionEvent>) {
        this.btnQuitter.onAction = controleur
    }

    fun fixeControleurAttente(controleur : controleurAttente) {
        this.controleur = controleur
    }
}