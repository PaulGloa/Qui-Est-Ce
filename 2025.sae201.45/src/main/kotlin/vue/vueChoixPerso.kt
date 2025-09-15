package vue

import controleur.ControleurChoixPerso
import info.but1.sae2025.data.Personnage
import javafx.event.ActionEvent
import javafx.event.EventHandler
import javafx.geometry.Insets
import javafx.geometry.Pos
import javafx.scene.control.Button
import javafx.scene.control.Label
import javafx.scene.image.Image
import javafx.scene.image.ImageView
import javafx.scene.layout.*
import java.io.FileInputStream
import java.net.URLEncoder

class vueChoixPerso(tab : List<List<Personnage>>, ip : String) : VBox() {

    private val entete = Label("Choix du personnage")
    val nomSelectionneLabel = Label("Elmon Gloallers")
    val labelIdPartie = Label("Id Partie : 58")
    private val btnQuitter = Button("Quitter")
    private val envoyerButton = Button("Confirmer")
    val grillePersonnages = GridPane()
    private val avatars = mutableListOf<Pair<VBox, ImageView>>() // Liste des personnages + leur check
    var selectedIndex: Int = 7 // Par défaut, celui sélectionné au départ
    private val controleur = ControleurChoixPerso(this, tab)
    val tab : List<List<Personnage>> = tab
    val lienTabGrille = mutableListOf<List<Int>>() // pour chasue personnage [ligne de tab, colonne de tab], l'index dans ce tableau correspond à l'index dans le gridpane
    val ip : String = ip


    init {
        spacing = 20.0
        padding = Insets(20.0)
        alignment = Pos.TOP_CENTER
        prefWidth = 600.0
        prefHeight = 450.0 // Hauteur ajustée pour que tout s'affiche

        // === Haut : HBox (centre + droite) ===
        val titreEtNomBox = VBox(5.0).apply {
            alignment = Pos.CENTER
            children.addAll(entete.apply {
                style = "-fx-font-size: 16px; -fx-font-weight: bold;"
            }, nomSelectionneLabel.apply {
                style = """
                    -fx-background-color: #D9D9D9;
                    -fx-background-radius: 8px;
                    -fx-font-size: 12px;
                """.trimIndent()
                prefWidth = 160.0
                prefHeight = 35.0
                alignment = Pos.CENTER
            })
        }

        val idEtQuitterBox = VBox(5.0).apply {
            alignment = Pos.TOP_RIGHT
            children.addAll(labelIdPartie.apply {
                style = """
                    -fx-background-color: #6E6E6E;
                    -fx-text-fill: white;
                    -fx-background-radius: 20px;
                    -fx-padding: 5px 15px;
                    -fx-font-size: 10px;
                """.trimIndent()
                prefWidth = 100.0
                prefHeight = 25.0
                alignment = Pos.CENTER
            }, btnQuitter.apply {
                style = """
                    -fx-background-color: #D8293A;
                    -fx-text-fill: white;
                    -fx-font-weight: bold;
                    -fx-background-radius: 10px;
                    -fx-font-size: 14px;
                """.trimIndent()
                prefWidth = 100.0
                prefHeight = 25.0
            })
        }

        val topBar = HBox().apply {
            alignment = Pos.CENTER
            spacing = 10.0
            children.addAll(Region().apply {
                HBox.setHgrow(this, Priority.ALWAYS)
            }, titreEtNomBox, Region().apply {
                HBox.setHgrow(this, Priority.ALWAYS)
            }, idEtQuitterBox)
        }

        // === Grille personnages ===
        grillePersonnages.hgap = 5.0
        grillePersonnages.vgap = 5.0
        grillePersonnages.alignment = Pos.CENTER


        var index = 0
        for (row in 0 until 4) {
            for (col in 0 until 6) {
                val nom = tab[row][col].nom
                val prenom = tab[row][col].prenom
                val url = tab[row][col].url
                val prenomAsByte = prenom.toByteArray()
                val nomAsByte = nom.toByteArray()
                val prenomUtf8 = String(prenomAsByte,Charsets.UTF_8)
                val nomUtf8 = String(nomAsByte,Charsets.UTF_8)
                lienTabGrille.add(listOf(row, col, index))
                val isSelected = (index == selectedIndex)
                val perso = creerAvatar("${nomUtf8} ${prenomUtf8}", isSelected, "${prenomUtf8} ${nomUtf8}", url ,index)
                grillePersonnages.add(perso, col, row)
                index++
            }
        }


        // === Bouton Envoyer ===
        envoyerButton.style = """
            -fx-background-color: #559DE0;
            -fx-text-fill: white;
            -fx-font-weight: bold;
            -fx-font-size: 13px;
            -fx-padding: 6 15 6 15;
            -fx-background-radius: 10px;
        """.trimIndent()
        envoyerButton.alignment = Pos.CENTER

        // === Final ===
        children.addAll(topBar, grillePersonnages, envoyerButton)
    }

    fun fixeControleurBtnQuitter(controleur : EventHandler<ActionEvent>) {
        this.btnQuitter.onAction = controleur
    }

    fun guess() {
        this.entete.text = "Le personnage de joueur 2 est"
    }

    private fun creerAvatar(nom: String, estSelectionne: Boolean, nomComplet: String, url: String ,index: Int): VBox {
        val http = "http://$ip:8080/resources/but1/${URLEncoder.encode(url, Charsets.UTF_8.toString())}"
        val imagePerso = ImageView(Image(http)).apply {
            fitWidth = 40.0
            fitHeight = 60.0
        }

        val checkImage = ImageView(Image(FileInputStream("images/check.png"))).apply {
            fitWidth = 40.0
            fitHeight = 40.0
            isVisible = estSelectionne
        }

        val avatarStack = StackPane(imagePerso, checkImage)
        val nomLabel = Label(if (estSelectionne) nomComplet else nom).apply {
            style = if (estSelectionne)
                "-fx-font-size: 9px; -fx-font-weight: bold;"
            else
                "-fx-font-size: 9px;"
        }

        val avatarBox = VBox(0.0, avatarStack, nomLabel).apply {
            alignment = Pos.CENTER
            setOnMouseClicked {
                controleur.personnageClique(index) { ancien, nouveau ->
                    avatars[ancien].second.isVisible = false
                    avatars[nouveau].second.isVisible = true
                    nomSelectionneLabel.text = "Nom personnage ${nouveau + 1}"
                }
            }
        }

        avatars.add(Pair(avatarBox, checkImage))

        return avatarBox
    }

    fun fixeControleurBtnSuivant(controleur: EventHandler<ActionEvent>) {
        this.envoyerButton.onAction = controleur
    }


}
