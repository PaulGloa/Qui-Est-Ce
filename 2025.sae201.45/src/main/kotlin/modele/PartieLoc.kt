package modele

import info.but1.sae2025.QuiEstCeClient
import info.but1.sae2025.data.ETAPE
import info.but1.sae2025.data.EtatPartie
import info.but1.sae2025.data.Personnage

class PartieLoc(idJoueur : Int,cleJoueur : String, quiEstCeClient: QuiEstCeClient,idPartie : Int? = null) {
    val quiEstCeClient = quiEstCeClient
    val idJoueur = idJoueur
    val cleJoueur = cleJoueur
    val id : Int
    var grille : List<List<Personnage>>
    var etat : EtatPartie
    var idAdversaire : Int = -1
    lateinit var persChoisi : Personnage
    lateinit var questionRecue : String
    lateinit var reponseRecue : String

    init{
        if (idPartie == null) {
            id = quiEstCeClient.requeteCreationPartie(idJoueur, cleJoueur)
        } else {
            println(idPartie)
            id = idPartie
            print("partieloc")
            quiEstCeClient.requeteRejoindrePartie(id, idJoueur, cleJoueur)
            println("ok")
        }
        etat = quiEstCeClient.requeteEtatPartie(id)
        grille = quiEstCeClient.requeteGrilleJoueur(id, idJoueur)
    }

    fun actualiserIdAdversaire(){
        actualiserEtat()
        if (etat.idJoueur1 == idJoueur) {
            idAdversaire = etat.idJoueur2
        } else {
            idAdversaire = etat.idJoueur1
        }
    }

    fun actualiserEtat() : ETAPE {
        this.etat = quiEstCeClient.requeteEtatPartie(id)
        return etat.etape
    }

    fun choisirPers(ligne : Int, colonne : Int) {
        this.actualiserIdAdversaire()
        quiEstCeClient.requeteChoixPersonnage(id, idJoueur, cleJoueur, ligne, colonne)
        this.persChoisi = quiEstCeClient.requeteGrilleJoueur(id, idAdversaire)[ligne][colonne]
        this.actualiserEtat()
        println("pers choisi : ${this.persChoisi.prenom} ${this.persChoisi.nom}")
    }

    fun envoyerQuestion(question : String) {
        quiEstCeClient.requetePoserQuestion(id, idJoueur, cleJoueur, question)
        this.actualiserEtat()
        println("question envoyée")
    }

    fun recevoirQuestion() : String {
        this.actualiserEtat()
        this.questionRecue = this.etat.questionCourante
        return this.questionRecue
    }

    fun envoyerReponse(reponse : String) {
        this.actualiserEtat()
        quiEstCeClient.requeteDonnerReponse(id, idJoueur, cleJoueur, reponse)
        println("reponse envoyée")
    }

    fun recevoirReponse() : String{
        this.actualiserEtat()
        this.reponseRecue = this.etat.reponseCourante
        return this.reponseRecue
    }

    fun essaieEncore() {
        this.actualiserEtat()
        this.quiEstCeClient.requeteChercherEncore(id, idJoueur, cleJoueur)
        println("chercher encore")
    }

    fun guess(row : Int, col : Int) : Boolean{
        return this.quiEstCeClient.requeteTrouve(id, idJoueur, cleJoueur, row, col)
    }
}