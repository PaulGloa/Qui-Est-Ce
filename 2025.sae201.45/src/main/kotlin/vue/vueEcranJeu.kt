package vue

import controleur.controleurAttenteQuestion
import controleur.controleurAttenteReponse
import controleur.controleurAttenteValidation
import controleur.controleurBtnEnvoyerQuestion
import controleur.controleurBtnNon
import controleur.controleurBtnOui
import controleur.controleurBtnTrouve
import controleur.controleurBtnValidation
import info.but1.sae2025.data.Personnage
import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.geometry.Insets
import javafx.geometry.Pos
import javafx.scene.control.*
import javafx.scene.image.Image
import javafx.scene.image.ImageView
import javafx.scene.layout.*
import java.io.FileInputStream
import java.net.URLEncoder

class vueEcranJeu(tab : List<List<Personnage>>?, ip : String, url: String) : BorderPane() {

    val labelIdPartie = Label("Id Partie : 58")
    val btnQuitter = Button("Quitter")

    val grillePersonnages = GridPane()
    val btnTrouver = Button("J’ai trouvé !")

    var labelNomJoueur = Label("Elmon Gloallers")
    val imagePersoJoueur = ImageView(Image("http://$ip:8080/resources/but1/${URLEncoder.encode(url, Charsets.UTF_8.toString())}"))

    val champQuestion = TextField()
    val btnEnvoyer = Button("Envoyer")
    val btnOui = Button("Oui")
    val btnNon = Button("Non")
    val labelQuestionRecue = Label()
    val labelReponseAdverse = Label()
    val btnValider = Button("Valider")
    lateinit var zone : VBox
    val questionBox : VBox
    val basLayout : HBox

    val tab : List<List<Personnage>>? = tab
    val ip : String = ip

    init {
        btnTrouver.isVisible = false
        // === GRILLE DE PERSONNAGES ===
        grillePersonnages.hgap = 5.0
        grillePersonnages.vgap = 5.0
        grillePersonnages.padding = Insets(10.0)
        grillePersonnages.alignment = Pos.TOP_LEFT

        grillePersonnages.hgap = 5.0
        grillePersonnages.vgap = 5.0
        grillePersonnages.padding = Insets(10.0)
        grillePersonnages.alignment = Pos.TOP_LEFT


        if (tab != null) {
            for (row in tab.indices) {
                for (col in tab[row].indices) {
                    val personnage = tab[row][col]
                    val avatar = creerAvatar(
                        nom = "${personnage.nom} ${personnage.prenom}",
                        estSelectionne = false,
                        nomComplet = "${personnage.prenom} ${personnage.nom}",
                        url = personnage.url,
                        ip = ip
                    )
                    grillePersonnages.add(avatar, col, row)
                }
            }
        }

        // Style du bouton "J’ai trouvé !"
        btnTrouver.style = "-fx-background-color: #53A653; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 10px;"

        // === CÔTÉ DROIT : Id Partie + Quitter + J’ai trouvé ===
        val topRightControls = VBox(10.0, labelIdPartie, btnQuitter).apply {
            alignment = Pos.TOP_RIGHT
            labelIdPartie.style = """
                -fx-background-color: #6E6E6E;
                -fx-text-fill: white;
                -fx-background-radius: 20px;
                -fx-padding: 5px 15px;
                -fx-font-size: 10px;
            """.trimIndent()
            labelIdPartie.prefWidth = 100.0
            labelIdPartie.prefHeight = 25.0
            labelIdPartie.alignment = Pos.CENTER

            btnQuitter.style = """
                -fx-background-color: #D8293A;
                -fx-text-fill: white;
                -fx-font-weight: bold;
                -fx-background-radius: 10px;
                -fx-font-size: 14px;
            """.trimIndent()
            btnQuitter.prefWidth = 100.0
            btnQuitter.prefHeight = 25.0
        }

        val boutonTrouverBox = VBox(btnTrouver).apply {
            alignment = Pos.CENTER
            btnTrouver.prefHeight = 46.0
            btnTrouver.prefWidth = 109.0
            padding = Insets(20.0)
        }

        val colonneDroite = VBox(30.0, topRightControls, boutonTrouverBox).apply {
            alignment = Pos.TOP_RIGHT
            prefWidth = 180.0
        }

        val grilleEtBouton = HBox(20.0, grillePersonnages, colonneDroite).apply {
            alignment = Pos.TOP_LEFT
            padding = Insets(10.0, 0.0, 0.0, 10.0)
        }

        // Top section
        this.top = grilleEtBouton

        // === BAS DE L’ÉCRAN ===

        // Forcer image à remplir toute la hauteur du bloc
        imagePersoJoueur.fitWidth = 40.0
        imagePersoJoueur.fitHeight = 60.0
        imagePersoJoueur.isPreserveRatio = false
        VBox.setVgrow(imagePersoJoueur, Priority.ALWAYS)

        // Texte à gauche, centré verticalement
        val titrePerso = Label("Votre personnage :").apply {
            style = "-fx-font-size: 11px; -fx-text-fill: black;"
        }

        labelNomJoueur.text = "Elmon  Gloallers"
        labelNomJoueur.style = "-fx-font-size: 11px; -fx-text-fill: black;"

        val texteBox = VBox(5.0, titrePerso, labelNomJoueur).apply {
            alignment = Pos.CENTER_LEFT
            prefHeight = 60.0
            maxHeight = 60.0
        }

        // Bloc contenant texte + image
        val persoBox = HBox(20.0, texteBox, imagePersoJoueur).apply {
            alignment = Pos.CENTER_LEFT
            padding = Insets(0.0, 15.0, 0.0, 15.0)
            style = "-fx-background-color: #D9D9D9; -fx-background-radius: 20px;"
            prefHeight = 60.0
            maxHeight = 60.0
            prefWidth = 300.0
        }



        val questionInstruction = Label("Posez une question :").apply {
            style = "-fx-font-weight: bold;"
        }

        champQuestion.promptText = "Ex: A-t-il les cheveux bruns ?"
        champQuestion.style = "-fx-background-radius: 10px;"

        btnEnvoyer.style = "-fx-background-color: #559DE0; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 10px;"
        btnOui.style = "-fx-background-color: #559DE0; -fx-text-fill: white;"
        btnNon.style = "-fx-background-color: #559DE0; -fx-text-fill: white;"
        btnValider.style = "-fx-background-color: #53A653; -fx-text-fill: white; -fx-font-weight: bold;"

        questionBox = VBox(10.0, questionInstruction, champQuestion, btnEnvoyer).apply {
            alignment = Pos.CENTER
            padding = Insets(5.0)
            prefWidth = 300.0
            prefHeight = 60.0
            style = """
                -fx-background-color: #FFFFFF;
                -fx-background-radius: 15px;
                -fx-border-color: #CCCCCC;
                -fx-border-radius: 15px;
                -fx-border-width: 1px;
                -fx-font-size: 10px;
            """.trimIndent()
        }

        basLayout = HBox(20.0, persoBox, questionBox).apply {
            alignment = Pos.TOP_LEFT
            padding = Insets(0.0, 5.0, 5.0, 5.0)
        }

        this.bottom = basLayout
    }

    // === MÉTHODES DYNAMIQUES ===


    fun creerAvatar(
        nom: String,
        estSelectionne: Boolean,
        nomComplet: String,
        url: String,
        ip: String = "localhost"
    ): VBox {
        val imageServeur = Image("http://$ip:8080/resources/but1/${URLEncoder.encode(url, Charsets.UTF_8.toString())}")
        val imageLocale = Image(FileInputStream("images/qui-est-ce.png"))
        val imagePerso = ImageView(imageServeur).apply {
            fitWidth = 40.0
            fitHeight = 60.0
        }

        val nomLabel = Label(if (estSelectionne) nomComplet else nom).apply {
            style = if (estSelectionne)
                "-fx-font-size: 9px; -fx-font-weight: bold;"
            else
                "-fx-font-size: 9px;"
        }

        val avatarBox = VBox(0.0, imagePerso, nomLabel).apply {
            alignment = Pos.CENTER
        }

        var isImageChanged = false

        avatarBox.setOnMouseClicked {
            isImageChanged = !isImageChanged
            imagePerso.image = if (isImageChanged) imageLocale else imageServeur
        }
        return avatarBox
    }


    fun afficherQuestionPosee() {
        println("ça passe ici")
        champQuestion.isVisible = true
        btnEnvoyer.isVisible = true
        champQuestion.text = ""
        basLayout.children[1] = questionBox
    }

    fun afficherAttenteReponse(controleur: controleurAttenteReponse) {
        champQuestion.isVisible = false
        btnEnvoyer.isVisible = false
        labelQuestionRecue.text = "En attente de la réponse de l’adversaire..."
        basLayout.children[1] = VBox(10.0, labelQuestionRecue).apply { alignment = Pos.CENTER }
        controleur.actualiserEtat()
    }

    fun afficherAttenteQuestion(controleur : controleurAttenteQuestion) {
        champQuestion.isVisible = false
        btnEnvoyer.isVisible = false
        labelQuestionRecue.text = "En attente de la question de l’adversaire..."
        basLayout.children[1] = VBox(10.0, labelQuestionRecue).apply { alignment = Pos.CENTER }
        controleur.actualiserEtat()
    }

    fun afficherAttenteValidation(controleur : controleurAttenteValidation) {
        champQuestion.isVisible = false
        btnEnvoyer.isVisible = false
        labelQuestionRecue.text = "En attente de la validation de l'adversaire ..."
        basLayout.children[1] = VBox(10.0, labelQuestionRecue).apply { alignment = Pos.CENTER }
        controleur.actualiserEtat()
    }

    fun afficherQuestionRecue(question: String) {
        labelQuestionRecue.text = "Question : $question"
        val reponseBox = HBox(10.0, btnOui, btnNon).apply { alignment = Pos.CENTER }
        basLayout.children[1] = VBox(10.0, labelQuestionRecue, reponseBox).apply { alignment = Pos.CENTER }
    }

    fun afficherResultat(question: String, reponse: String) {
        labelQuestionRecue.text = "Question : $question"
        labelReponseAdverse.text = "Réponse : $reponse"
        basLayout.children[1] = VBox(10.0, labelQuestionRecue, labelReponseAdverse, btnValider).apply { alignment = Pos.CENTER }
    }

    fun fixeControleurBtnQuitter(controleur : EventHandler<ActionEvent>) {
        this.btnQuitter.onAction = controleur
    }

    fun fixeBtnEnvoyerEcranJeu(controleur : controleurBtnEnvoyerQuestion) {
        this.btnEnvoyer.onAction = controleur
    }

    fun fixeBtnOui(controleur : controleurBtnOui) {
        this.btnOui.onAction = controleur
    }

    fun fixeBtnNon(controleur : controleurBtnNon) {
        this.btnNon.onAction = controleur
    }

    fun fixeBtnValidation(controleur : controleurBtnValidation) {
        this.btnValider.onAction = controleur
    }

    fun fixeBtnTrouve(controleurBtnTrouve: controleurBtnTrouve) {
        this.btnTrouver.onAction = controleurBtnTrouve
    }
}
