package modele

import info.but1.sae2025.QuiEstCeClient
import info.but1.sae2025.data.ETAPE
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import java.util.UUID
import kotlin.random.Random

class PartieLocTest {

    @Test
    fun actualiserIdAdversaire1() {
//        Intention : on vérifie que lorsque client actualise l'id de son adversaire il devient celui de client2
//        Oracle : idAdversaire de client est l'idJoueur de client2
        val QECC = QuiEstCeClient(ADRESS,PORT)
        val client = Client(QECC)
        val client2 = Client(QECC)
        val nom = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenom = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        client.nouveauJoueur(nom,prenom)
        client2.nouveauJoueur(prenom,nom)
        client.partie(client.idJoueur(),client.cleJoueur())
        client2.partie(client2.idJoueur(),client2.cleJoueur(),client.partieLoc.id)
        client.partieLoc.actualiserIdAdversaire()
        assertEquals(client2.idJoueur(),client.partieLoc.idAdversaire)
    }

    @Test
    fun actualiserIdAdversaire2() {
//        Intention : on vérifie que lorsque client2 actualise l'id de son adversaire il devient celui de client
//        Oracle : idAdversaire de client2 est l'idJoueur de client
        val QECC = QuiEstCeClient(ADRESS,PORT)
        val client = Client(QECC)
        val client2 = Client(QECC)
        val nom = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenom = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        client.nouveauJoueur(nom,prenom)
        client2.nouveauJoueur(prenom,nom)
        client.partie(client.idJoueur(),client.cleJoueur())
        client2.partie(client2.idJoueur(),client2.cleJoueur(),client.partieLoc.id)
        client2.partieLoc.actualiserIdAdversaire()
        assertEquals(client.idJoueur(),client2.partieLoc.idAdversaire)
    }

    @Test
    fun actualiserEtat() {
//        Intention : on vérifie que lorsqu'on créé une partie, la partie se créée bien
//        Oracle : l'étape de client est ETAPE.CREEE
        val QECC = QuiEstCeClient(ADRESS,PORT)
        val client = Client(QECC)
        val nom = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenom = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        client.nouveauJoueur(nom,prenom)
        client.partie(client.idJoueur(),client.cleJoueur())
        assertEquals(ETAPE.CREEE,client.partieLoc.etat.etape)
    }

    @Test
    fun choisirPers() {
//        Intention : on vérifie que lorsque les 2 clients sélectionnent un perso, la partie s'initialise
//        Oracle : l'étape de client est ETAPE.INITIALISATION
        val QECC = QuiEstCeClient(ADRESS,PORT)
        val client = Client(QECC)
        val client2 = Client(QECC)
        val nom = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenom = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        client.nouveauJoueur(nom,prenom)
        client2.nouveauJoueur(prenom,nom)
        client.partie(client.idJoueur(),client.cleJoueur())
        client2.partie(client2.idJoueur(),client2.cleJoueur(),client.partieLoc.id)
        client2.partieLoc.actualiserIdAdversaire()
        client.partieLoc.choisirPers(1,1)
        client2.partieLoc.choisirPers(1,1)
        assertEquals(ETAPE.INITIALISATION,client.partieLoc.etat.etape)
    }

    @Test
    fun envoyerQuestion() {
//        Intention : on vérifie que lorsque client envoie une question, il attend la réponse
//        Oracle : l'étape de client est ETAPE.ATTENTE_REPONSE
        val QECC = QuiEstCeClient(ADRESS,PORT)
        val client = Client(QECC)
        val client2 = Client(QECC)
        val nom = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenom = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        client.nouveauJoueur(nom,prenom)
        client2.nouveauJoueur(prenom,nom)
        client.partie(client.idJoueur(),client.cleJoueur())
        client2.partie(client2.idJoueur(),client2.cleJoueur(),client.partieLoc.id)
        client2.partieLoc.actualiserIdAdversaire()
        client.partieLoc.choisirPers(1,1)
        client2.partieLoc.choisirPers(1,1)
        client.partieLoc.envoyerQuestion("Une question")
        assertEquals(ETAPE.ATTENTE_REPONSE,client.partieLoc.etat.etape)
    }

    @Test
    fun recevoirQuestion() {
//        Intention : on vérifie que lorsque client2 reçoit une question, client attend la réponse
//        Oracle : l'étape de client est ETAPE.ATTENTE_REPONSE
        val QECC = QuiEstCeClient(ADRESS,PORT)
        val client = Client(QECC)
        val client2 = Client(QECC)
        val nom = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenom = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        client.nouveauJoueur(nom,prenom)
        client2.nouveauJoueur(prenom,nom)
        client.partie(client.idJoueur(),client.cleJoueur())
        client2.partie(client2.idJoueur(),client2.cleJoueur(),client.partieLoc.id)
        client2.partieLoc.actualiserIdAdversaire()
        client.partieLoc.choisirPers(1,1)
        client2.partieLoc.choisirPers(1,1)
        client.partieLoc.envoyerQuestion("Une question")
        client2.partieLoc.recevoirQuestion()
        assertEquals(ETAPE.ATTENTE_REPONSE,client.partieLoc.etat.etape)
    }

    @Test
    fun envoyerReponse() {
//        Intention : on vérifie que lorsque client2 envoie sa réponse, client2 attend la réflexion de client
//        Oracle : l'étape de client2 est ETAPE.ATTENTE_REPONSE
        val QECC = QuiEstCeClient(ADRESS,PORT)
        val client = Client(QECC)
        val client2 = Client(QECC)
        val nom = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenom = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        client.nouveauJoueur(nom,prenom)
        client2.nouveauJoueur(prenom,nom)
        client.partie(client.idJoueur(),client.cleJoueur())
        client2.partie(client2.idJoueur(),client2.cleJoueur(),client.partieLoc.id)
        client2.partieLoc.actualiserIdAdversaire()
        client.partieLoc.choisirPers(1,1)
        client2.partieLoc.choisirPers(1,1)
        client.partieLoc.envoyerQuestion("Une question")
        client2.partieLoc.recevoirQuestion()
        client2.partieLoc.envoyerReponse("oui")
        assertEquals(ETAPE.ATTENTE_REPONSE,client.partieLoc.etat.etape)
    }

    @Test
    fun recevoirReponse() {
//        Intention : on vérifie que lorsque client reçoit sa réponse, le serveur de client attend sa réflexion
//        Oracle : l'étape de client est ETAPE.ATTENTE_REFLEXION
        val QECC = QuiEstCeClient(ADRESS,PORT)
        val client = Client(QECC)
        val client2 = Client(QECC)
        val nom = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenom = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        client.nouveauJoueur(nom,prenom)
        client2.nouveauJoueur(prenom,nom)
        client.partie(client.idJoueur(),client.cleJoueur())
        client2.partie(client2.idJoueur(),client2.cleJoueur(),client.partieLoc.id)
        client2.partieLoc.actualiserIdAdversaire()
        client.partieLoc.choisirPers(1,1)
        client2.partieLoc.choisirPers(1,1)
        client.partieLoc.envoyerQuestion("Une question")
        client2.partieLoc.recevoirQuestion()
        client2.partieLoc.envoyerReponse("oui")
        client.partieLoc.recevoirReponse()
        assertEquals(ETAPE.ATTENTE_REFLEXION,client.partieLoc.etat.etape)
    }

    @Test
    fun essaieEncore() {
//        Intention : on vérifie que lorsqu'on active essaieEncore() l'étape retournée est l'étape actuelle
//        Oracle : l'étape reste la même que celle après recevoirReponse()
        val QECC = QuiEstCeClient(ADRESS,PORT)
        val client = Client(QECC)
        val client2 = Client(QECC)
        val nom = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenom = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        client.nouveauJoueur(nom,prenom)
        client2.nouveauJoueur(prenom,nom)
        client.partie(client.idJoueur(),client.cleJoueur())
        client2.partie(client2.idJoueur(),client2.cleJoueur(),client.partieLoc.id)
        client2.partieLoc.actualiserIdAdversaire()
        client.partieLoc.choisirPers(1,1)
        client2.partieLoc.choisirPers(1,1)
        client.partieLoc.envoyerQuestion("Une question")
        client2.partieLoc.recevoirQuestion()
        client2.partieLoc.envoyerReponse("oui")
        client.partieLoc.recevoirReponse()
        client.partieLoc.essaieEncore()
        assertEquals(ETAPE.ATTENTE_REFLEXION,client.partieLoc.etat.etape)
    }

    @Test
    fun guess() {
        val QECC = QuiEstCeClient(ADRESS,PORT)
        val client = Client(QECC)
        val client2 = Client(QECC)
        val nom = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenom = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        client.nouveauJoueur(nom,prenom)
        client2.nouveauJoueur(prenom,nom)
        client.partie(client.idJoueur(),client.cleJoueur())
        client2.partie(client2.idJoueur(),client2.cleJoueur(),client.partieLoc.id)
        client2.partieLoc.actualiserIdAdversaire()
        client.partieLoc.choisirPers(1,1)
        client2.partieLoc.choisirPers(1,1)
        client.partieLoc.envoyerQuestion("Une question")
        client2.partieLoc.recevoirQuestion()
        client2.partieLoc.envoyerReponse("oui")
        client.partieLoc.recevoirReponse()
        assertEquals(true,client.partieLoc.guess(1,1))
    }

}