package modele

import info.but1.sae2025.QuiEstCeClient
import info.but1.sae2025.data.IdentificationJoueur
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import io.mockk.every
import io.mockk.mockk
import org.junit.jupiter.api.assertThrows
import java.util.UUID
import kotlin.random.Random

val ADRESS = "172.26.69.145"
val PORT = 8080

class ClientTest {
    @Test
    fun testRequeteEssai() {
        val client = Client(QuiEstCeClient(ADRESS, PORT))
        assertDoesNotThrow { client.requeteEssai() }
    }

    @Test
    fun testNouveauJoueur1() {
//        Intention : On veut tester si la fonction nouveauJoueur() modifie bien le joueurLoc en vérifiant sa clé
//        Oracle : La valeur de la clé est celle mise en paramètre de IdentificationJoueur()
        val mockQECC = mockk<QuiEstCeClient>()
        val client = Client(mockQECC)
        val nom = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenom = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        every { mockQECC.requeteCreationJoueur(prenom,nom) } returns IdentificationJoueur(55,"DFGHJK")
        client.nouveauJoueur(prenom,nom)
        assertEquals(client.cleJoueur(),"DFGHJK")
    }

    @Test
    fun testNouveauJoueur2() {
//        Intention : On veut tester si la fonction nouveauJoueur() modifie bien le joueurLoc en vérifiant son id
//        Oracle : La valeur de l'id' est celle mise en paramètre de IdentificationJoueur()
        val mockQECC = mockk<QuiEstCeClient>()
        val client = Client(mockQECC)
        val nom = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenom = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        every { mockQECC.requeteCreationJoueur(prenom,nom) } returns IdentificationJoueur(55,"DFGHJK")
        client.nouveauJoueur(prenom,nom)
        assertEquals(client.idJoueur(),55)
    }

    @Test
    fun testCleJoueur() {
//        Intention : On veut tester si cleJoueur() retourne bien la clé du joueur implémenté
//        Oracle : cleJoueur() retourne la clé du joueur que retourne le every
        val mockQECC = mockk<QuiEstCeClient>()
        val client = Client(mockQECC)
        val nom = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenom = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        every { mockQECC.requeteCreationJoueur(prenom,nom) } returns IdentificationJoueur(55,"DFGHJK")
        client.nouveauJoueur(prenom,nom)
        assertEquals(client.cleJoueur(),"DFGHJK")
    }

    @Test
    fun testIdJoueur() {
//        Intention : On veut tester si idJoueur() retourne bien l'id du joueur implémenté
//        Oracle : cleJoueur() retourne l'id du joueur que retourne le every
        val mockQECC = mockk<QuiEstCeClient>()
        val client = Client(mockQECC)
        val nom = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenom = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        every { mockQECC.requeteCreationJoueur(prenom,nom) } returns IdentificationJoueur(55,"DFGHJK")
        client.nouveauJoueur(prenom,nom)
        assertEquals(client.idJoueur(),55)
    }

    @Test
    fun testPartie1() {
//        Intention : on vérifie que partie() ne renvoie pas de QuiEstCeException
//        Oracle : partie() ne renvoie pas d'exception
        val QECC = QuiEstCeClient(ADRESS,PORT)
        val client = Client(QECC)
        val nom = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenom = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        client.nouveauJoueur(nom,prenom)
        assertDoesNotThrow { client.partie(client.idJoueur(),client.cleJoueur()) }
    }

    @Test
    fun testPartie2() {
//        Intention : on veut vérifier que partie envoie une IllegalArgumentException si on créé une autre partie avec une clé différente de l'id du joueur
//        Oracle : le 2e partie() renvoie une IllegalArgumentException
        val QECC = QuiEstCeClient(ADRESS,PORT)
        val client = Client(QECC)
        val nom = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenom = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        client.nouveauJoueur(nom,prenom)
        client.partie(client.idJoueur(),client.cleJoueur())
        assertThrows<IllegalArgumentException> { client.partie(client.idJoueur(),"Mauvaise clé") }
    }

    @Test
    fun testConnexionServeur() {
//        Intention : on vérifie si connexionServeur() ne renvoie pas d'exception
//        Oracle : connexionServeur() fonctionne bien
        val QECC = QuiEstCeClient(ADRESS,PORT)
        val client = Client(QECC)
        assertDoesNotThrow { client.connexionServeur(ADRESS) }
    }

    @Test
    fun testGrille() {
        val QECC = QuiEstCeClient(ADRESS,PORT)
        val client = Client(QECC)
        val nom = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenom = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        client.nouveauJoueur(nom,prenom)
        client.partie(client.idJoueur(),client.cleJoueur())
        assertDoesNotThrow { client.grille() }
    }

    @Test
    fun testGrilleAdversaire() {
//        Intention : on vérifie que grilleAdversaire() ne renvoie pas d'exception
//        Oracle : il n'y a pas d'exception
        val QECC = QuiEstCeClient(ADRESS,PORT)
        val client = Client(QECC)
        val client2 = Client(QECC)
        val nom = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenom = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        client.nouveauJoueur(nom,prenom)
        client2.nouveauJoueur(prenom,nom)
        client.partie(client.idJoueur(),client.cleJoueur())
        client2.partie(client2.idJoueur(),client2.cleJoueur(),client.partieLoc.id)
        assertDoesNotThrow { client.grilleAdversaire() }
    }

    @Test
    fun testGetIp1() {
        val client = Client(QuiEstCeClient(ADRESS, PORT))
        assertEquals(client.getIp(), "172.26.69.145")
    }

    @Test
    fun testGetIp2() {
        val client = Client(QuiEstCeClient(ADRESS, PORT))
        val ip = "${(0..255).random()}.${(0..255).random()}.${(0..255).random()}.${(0..255).random()}"
        try {
            client.connexionServeur(ip)
        } catch(e : Exception) {

        }
        assertEquals(client.getIp(), ip)
    }

    @Test
    fun testEtatPartie() {
        val QECC = QuiEstCeClient(ADRESS,PORT)
        val client = Client(QECC)
        val client2 = Client(QECC)
        val nom = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenom = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        client.nouveauJoueur(nom,prenom)
        client2.nouveauJoueur(prenom,nom)
        client.partie(client.idJoueur(),client.cleJoueur())
        client2.partie(client2.idJoueur(),client2.cleJoueur(),client.partieLoc.id)
        assertEquals(client.idJoueur(),client.partieLoc.etat.idJoueur1)
    }

}