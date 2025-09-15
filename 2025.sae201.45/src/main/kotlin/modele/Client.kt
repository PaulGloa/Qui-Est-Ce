package modele

import info.but1.sae2025.QuiEstCeClient
import info.but1.sae2025.data.ETAPE
import info.but1.sae2025.data.Personnage
import info.but1.sae2025.exceptions.QuiEstCeException

class Client(quiEstCeClient: QuiEstCeClient) {
    private var joueurLoc = JoueurLoc("paul", "gloannec", 0, "0")
    lateinit var partieLoc : PartieLoc
    private var quiEstCeClient = quiEstCeClient
    private var ip : String = "172.26.69.145"

    fun requeteEssai() {
        quiEstCeClient.requeteEssai()
    }

    fun nouveauJoueur(nom : String, prenom : String) {
        val id = quiEstCeClient.requeteCreationJoueur(nom, prenom)
        this.joueurLoc = JoueurLoc(prenom, nom, id.id, id.cle)
    }

    fun cleJoueur() : String {
        return joueurLoc.cle
    }

    fun idJoueur() : Int {
        return joueurLoc.id
    }

    fun partie(idJoueur : Int, cleJoueur : String, idPartie : Int?=null) : Int {
        try{
            quiEstCeClient.requeteJoueur(idJoueur)
            partieLoc = PartieLoc(idJoueur, cleJoueur, quiEstCeClient, idPartie)
            return partieLoc.id

        } catch (e : QuiEstCeException) {
            println(e)
            return -1
        }
    }

    fun connexionServeur(ip : String) {
        this.ip = ip
        this.quiEstCeClient = QuiEstCeClient(ip, 8080)
    }

    fun grille() : List<List<Personnage>> {
        println("id joueur")
        println(partieLoc.idJoueur)
        return partieLoc.grille

    }

    fun grilleAdversaire() : List<List<Personnage>> {
        partieLoc.actualiserIdAdversaire()
        val grille = quiEstCeClient.requeteGrilleJoueur(partieLoc.id, partieLoc.idAdversaire)
        println("id adversiare")
        println(partieLoc.idAdversaire)
        return grille
    }

    fun getIp() : String {
        return ip
    }

    fun etatPartie() : ETAPE {
        return partieLoc.actualiserEtat()
    }
}