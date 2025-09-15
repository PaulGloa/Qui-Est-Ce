import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.geometry.Insets
import javafx.geometry.Pos
import javafx.scene.control.Button
import javafx.scene.control.Label
import javafx.scene.control.TextField
import javafx.scene.image.Image
import javafx.scene.image.ImageView
import javafx.scene.layout.HBox
import javafx.scene.layout.VBox
import java.io.FileInputStream

class vueConnexion : HBox() {
    val vboxConnexion = VBox()
    val vboxPartie = VBox()

    val titreConnexion = Label("Connexion")
    val labelIdentifiant = Label("Identifiant : ")
    val textFieldIdentifiant = TextField()
    val labelCle = Label("Clef : ")
    val textFieldClef = TextField()
    val input = FileInputStream("images/iut.png")
    val iutImg: Image = Image(input)
    val imgIut: ImageView = ImageView(iutImg)

    val titreCreationPartie = Label("Création de Partie")
    val btnCreationPartie = Button("Créer")
    val titreRejoindrePartie = Label("Rejoindre une partie : ")
    val labelIdPartie = Label("Identifiant de la partie : ")
    val textFieldIdPartie = TextField()
    val btnRejoindre = Button("Rejoindre")

    init {
        //Connexion
        // vbox
        vboxConnexion.alignment = Pos.CENTER
        vboxConnexion.padding = Insets(0.0, 20.0, 0.0, 0.0)

        //titre
        titreConnexion.style = "-fx-font-size: 16px; -fx-font-weight: bold;"
        VBox.setMargin(titreConnexion, Insets(0.0, 0.0, 20.0, 0.0))

        //textFieldIdentifiant
        textFieldIdentifiant.style = """
            -fx-background-color: D9D9D9;
            -fx-background-radius: 10px;
        """

        textFieldIdentifiant.maxWidth=180.0
        textFieldIdentifiant.minWidth=180.0
        textFieldIdentifiant.prefHeight=31.0
        VBox.setMargin(textFieldIdentifiant, Insets(0.0, 0.0, 15.0, 0.0))

        //textFieldclef
        textFieldClef.style = """
            -fx-background-color: D9D9D9;
            -fx-background-radius: 10px;
        """

        textFieldClef.maxWidth=180.0
        textFieldClef.minWidth=180.0
        textFieldClef.prefHeight=31.0
        VBox.setMargin(textFieldClef, Insets(0.0, 0.0, 15.0, 0.0))

        // image
        VBox.setMargin(imgIut, Insets(30.0, 0.0, 10.0, 0.0))
        imgIut.fitWidth = 180.0
        imgIut.fitHeight = 68.0

        vboxConnexion.children.addAll(
            titreConnexion,
            labelIdentifiant,
            textFieldIdentifiant,
            labelCle,
            textFieldClef,
            imgIut
        )

        // Partie
        //vbox
        vboxPartie.alignment = Pos.CENTER
        vboxPartie.padding = Insets(0.0, 0.0, 0.0, 20.0)

        //titre partie
        titreCreationPartie.style = "-fx-font-size: 16px; -fx-font-weight: bold;"
        VBox.setMargin(titreCreationPartie, Insets(0.0, 0.0, 20.0, 0.0))

        //bouton creer
        btnCreationPartie.style="""
            -fx-font-size: 16px;
            -fx-pref-width: 123px;
            -fx-pref-height: 31px;
            -fx-background-radius: 10px;
            -fx-font-weight: bold;
            -fx-background-color: #559DE0;
            -fx-text-fill: white;
        """
        VBox.setMargin(btnCreationPartie, Insets(0.0, 0.0, 25.0, 0.0))

        // titre rejoindre
        titreRejoindrePartie.style = "-fx-font-size: 16px; -fx-font-weight: bold;"
        VBox.setMargin(titreRejoindrePartie, Insets(0.0, 0.0, 20.0, 0.0))

        //textfield partie
        textFieldIdPartie.style = """
            -fx-background-color: D9D9D9;
            -fx-background-radius: 10px;
        """

        textFieldIdPartie.maxWidth=180.0
        textFieldIdPartie.minWidth=180.0
        textFieldIdPartie.prefHeight=31.0
        VBox.setMargin(textFieldIdPartie, Insets(0.0, 0.0, 20.0, 0.0))

        // bouton rejoindre
        btnRejoindre.style="""
            -fx-font-size: 16px;
            -fx-pref-width: 123px;
            -fx-pref-height: 31px;
            -fx-background-radius: 10px;
            -fx-font-weight: bold;
            -fx-background-color: #559DE0;
            -fx-text-fill: white;
        """

        vboxPartie.children.addAll(
            titreCreationPartie,
            btnCreationPartie,
            titreRejoindrePartie,
            labelIdPartie,
            textFieldIdPartie,
            btnRejoindre
        )

        this.alignment = Pos.CENTER
        this.children.addAll(vboxConnexion, vboxPartie)
    }

    fun fixeControleurBtnCreerConnexion(controleur : EventHandler<ActionEvent>) {
        this.btnCreationPartie.onAction = controleur
    }

    fun fixeControleurBtnRejoindreConnexion(controleur : EventHandler<ActionEvent>) {
        this.btnRejoindre.onAction = controleur
    }
}