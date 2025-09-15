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
import javafx.scene.text.Font
import javafx.scene.text.FontWeight
import java.io.FileInputStream
import javax.swing.text.StyledEditorKit


class vueAccueil : VBox() {
    val textAccueil : Label = Label("Accueil")
    val boutonInscription : Button = Button("Inscription")
    val boutonConnexion : Button = Button("Connexion")
    val labelIp = Label("Ip serveur : ")
    val textFieldIp = TextField("172.21.180.254")
    val input = FileInputStream("images/iut.png")
    val iutImg = Image(input)
    val imgIut = ImageView(iutImg)

    init {
        this.alignment = Pos.CENTER
        setMargin(textAccueil, Insets(10.0, 0.0, 30.0, 0.0))
        textAccueil.style = "-fx-font-size: 16px; -fx-font-weight: bold;"
        boutonInscription.style="""
            -fx-font-size: 16px;
            -fx-pref-width: 123px;
            -fx-pref-height: 31px;
            -fx-background-radius: 10px;
            -fx-font-weight: bold;
            -fx-background-color: #559DE0;
            -fx-text-fill: white;
        """

        boutonConnexion.style="""
            -fx-font-size: 16px;
            -fx-pref-width: 123px;
            -fx-pref-height: 31px;
            -fx-background-radius: 10px;
            -fx-font-weight: bold;
            -fx-background-color: #559DE0;
            -fx-text-fill: white;
        """
        setMargin(boutonConnexion, Insets(0.0, 0.0, 15.0, 0.0))

        // textField Ip
        textFieldIp.style = """
            -fx-background-color: D9D9D9;
            -fx-background-radius: 10px;
        """

        textFieldIp.maxWidth=180.0
        textFieldIp.minWidth=180.0
        textFieldIp.prefHeight=31.0

        imgIut.fitWidth = 180.0
        imgIut.fitHeight = 68.0
        setMargin(boutonConnexion, Insets(10.0, 0.0, 10.0, 0.0))
        setMargin(boutonInscription, Insets(30.0, 0.0, 10.0, 0.0))
        setMargin(imgIut, Insets(30.0, 0.0, 10.0, 0.0))

        this.children.addAll(
            this.textAccueil,
            this.boutonInscription,
            this.boutonConnexion,
            labelIp,
            textFieldIp,
            this.imgIut)
    }

    fun fixeControleurBtnInscription(controleur : EventHandler<ActionEvent>) {
        this.boutonInscription.onAction = controleur
    }

    fun fixeControleurBtnConnexion(controleur : EventHandler<ActionEvent>) {
        this.boutonConnexion.onAction = controleur
    }
}