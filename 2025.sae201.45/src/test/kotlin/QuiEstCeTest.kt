import info.but1.sae2025.QuiEstCeClient
import info.but1.sae2025.data.ETAPE
import info.but1.sae2025.exceptions.QuiEstCeException
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertDoesNotThrow
import org.junit.jupiter.api.assertThrows
import java.net.ConnectException
import java.nio.channels.UnresolvedAddressException
import kotlin.test.assertEquals
import kotlin.test.assertTrue
import io.mockk.*
import java.util.UUID
import kotlin.random.Random
import kotlin.test.assertFalse

val ADRESS : String = "172.26.69.145" // faut mettre 0.0.0.0 pour lancer le serv local, et ici mettre l'ip de host0
val PORT : Int = 8080

class QuiEstCeTest {

    @Test
    fun testRequeteEssai1() {
        /*
        Intention : verifier que la fonction renvoie bien "Prêt à jouer à Qui-est-ce ?"
         */
        val cli  = QuiEstCeClient(ADRESS, PORT)
        assertEquals("Prêt à jouer à Qui-est-ce ?", cli.requeteEssai())
    }

    @Test
    fun testRequeteEssai2() {
        /*
        Intention : verifier que la fonction renvoie une UnresolvedAddressException si l'adresse (hote) est fausse.
         */
        assertThrows<UnresolvedAddressException> {QuiEstCeClient("chepatrokoi", PORT) }
    }

    @Test
    fun testRequeteEssai3() {
        /*
        Intention : verifier que la fonction renvoie une ConnectException si le port est faux.
         */
        assertThrows<ConnectException> {QuiEstCeClient(ADRESS, 12) }
    }

    @Test
    fun testRequeteEssai4() {
        /*
        Intention : verifier que la fonction ne renvoie pas d'exception dans un cadre normal d'utilisation.
         */
        val cli  = QuiEstCeClient(ADRESS, PORT)
        assertDoesNotThrow { cli.requeteEssai() }
    }

    @Test
    fun testRequeteCreationJoueur1() {
        /*
        Intention : verifier que la fonction ne renvoie pas d'exception dans un cadre normal d'utilisation.
         */
        val cli = QuiEstCeClient(ADRESS, PORT)
        val nom = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenom = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        assertDoesNotThrow { cli.requeteCreationJoueur(nom, prenom) }
    }

    @Test
    fun testRequeteCreationJoueur2() {
        /*
        Intention : verifier que la fonction renvoie une exception si nom est vide.
         */
        val cli = QuiEstCeClient(ADRESS, PORT)
        assertThrows<IllegalArgumentException> { cli.requeteCreationJoueur("", "Moi") }
    }

    @Test
    fun testRequeteCreationJoueur3() {
        /*
        Intention : verifier que la fonction renvoie une exception si nom est vide.
         */
        val cli = QuiEstCeClient(ADRESS, PORT)
        assertThrows<IllegalArgumentException> { cli.requeteCreationJoueur("Moche et Mechant", "") }
    }

    @Test
    fun testRequeteCreationJoueur4() {
        /*
        Intention : verifier que la fonction renvoie une exception si le joueur existe déjà.
         */
        val QECC = QuiEstCeClient(ADRESS,PORT)
        val nom = UUID.randomUUID().toString().take(Random.nextInt(2,10))
        val prenom = UUID.randomUUID().toString().take(Random.nextInt(2,10))
        QECC.requeteCreationJoueur(nom,prenom)
        assertThrows<QuiEstCeException> { QECC.requeteCreationJoueur(nom,prenom) }
    }

    @Test
    fun testRequeteCreationJoueur5() {
        /*
        Intention : verifier que la fonction ne renvoie pas d'exception même si le nom et le prenom sont longs.
         */
        val cli = QuiEstCeClient(ADRESS, PORT)
        val nomLong = UUID.randomUUID().toString().take(Random.nextInt(98,100))
        val prenomLong = UUID.randomUUID().toString().take(Random.nextInt(98,100))
        assertDoesNotThrow { cli.requeteCreationJoueur(nomLong, prenomLong) }
    }

    @Test
    fun testRequeteJoueurs1() {
        val QECC = mockk<QuiEstCeClient>()
        assertThrows<MockKException> { QECC.requeteJoueurs() }
    }

    @Test
    fun testRequeteJoueurs2() {
        /*
        Intention : verifier que la fonction renvoie bien une liste d'entiers.
         */
        val QECC = QuiEstCeClient(ADRESS,PORT)
        assertTrue(QECC.requeteJoueurs() is List<Int>)
    }

    @Test
    fun testRequeteJoueurs3() {
        /*
        Intention : verifier que la fonction ajoute bien un joueur créé à la liste.
         */
        val QECC = QuiEstCeClient(ADRESS,PORT)
        val nom = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenom = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val joueurId = QECC.requeteCreationJoueur(nom, prenom).id
        assertTrue(QECC.requeteJoueurs().contains(joueurId))
    }

    @Test
    fun testRequeteJoueurs4() {
        /*
        Intention : verifier que la liste est bien dynamique et pas écrite en dur.
         */
        val QECC = QuiEstCeClient(ADRESS,PORT)
        val taille = QECC.requeteJoueurs().size
        val nom = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenom = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        QECC.requeteCreationJoueur(nom, prenom)
        assertFalse(QECC.requeteJoueurs().size == taille)
    }

    @Test
    fun testRequeteJoueur1() {
        /*
       Intention : vérifier que la méthode requeteJoueur ne lève pas d'exception pour un joueur existant.
       */
        val QECC = QuiEstCeClient(ADRESS,PORT)
        val nom = UUID.randomUUID().toString().take(Random.nextInt(2,10))
        val prenom = UUID.randomUUID().toString().take(Random.nextInt(2,10))
        val infoJoueur = QECC.requeteCreationJoueur(nom, prenom)
        assertDoesNotThrow { QECC.requeteJoueur(infoJoueur.id) }
    }

    @Test
    fun testRequeteJoueur2() {
        /*
       Intention : vérifier que la méthode requeteJoueur lève une exception pour un ID de joueur invalide.
       */
        val QECC = QuiEstCeClient(ADRESS,PORT)
        assertThrows<IllegalArgumentException> {QECC.requeteJoueur(-1)}
    }

    @Test
    fun testRequeteJoueur4() {
        /*
        Intention : vérifier que la méthode requeteJoueur lève une exception pour un ID de joueur inexistant.
        */
        val QECC = QuiEstCeClient(ADRESS,PORT)
        val listeJoueurs = QECC.requeteJoueurs()
        assertThrows<QuiEstCeException> {QECC.requeteJoueur(Int.MAX_VALUE)}
    }

    @Test
    fun testRequeteJoueur3() {
        /*
        Intention : vérifier que la méthode requeteJoueur renvoie bien les bonnes informations pour un joueur existant.
        */
        val QECC = QuiEstCeClient(ADRESS,PORT)
        val nom = UUID.randomUUID().toString().take(Random.nextInt(2,10))
        val prenom = UUID.randomUUID().toString().take(Random.nextInt(2,10))
        val infoJoueur = QECC.requeteCreationJoueur(nom, prenom)

        val resultRequete = QECC.requeteJoueur(infoJoueur.id)
        assertTrue(resultRequete.nom == nom && resultRequete.prenom == prenom)
    }

    @Test
    fun testRequeteCreationPartie1() {
        /*
        Intention : vérifier que la méthode requeteCreationPartie ne lève pas d'exception pour un joueur existant.
        */
        val QECC = QuiEstCeClient(ADRESS, PORT)
        val nom = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenom = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nom, prenom)

        assertDoesNotThrow { QECC.requeteCreationPartie(j1.id, j1.cle) }
    }

    @Test
    fun testRequeteCreationPartie2() {
        /*
        Intention : vérifier que la méthode requeteCreationPartie lève une exception pour un ID de joueur inexistant.
        */
        val QECC = QuiEstCeClient(ADRESS, PORT)
        assertThrows<QuiEstCeException> { QECC.requeteCreationPartie(Int.MAX_VALUE, "clé d'un joueur qui n'existe pas") }
        // "clé d'un joueur qui n'existe pas" fait 32 caractères (j'ai compté)
    }

    @Test
    fun testRequeteCreationPartie3() {
        /*
        Intention : vérifier que la méthode requeteCreationPartie lève une exception pour un ID de joueur invalide.
        */
        val QECC = QuiEstCeClient(ADRESS, PORT)
        assertThrows<IllegalArgumentException> { QECC.requeteCreationPartie(-1, "clé d'un joueur qui n'existe pas") }
    }

    @Test
    fun testRequeteCreationPartie4() {
        /*
        Intention : vérifier que la méthode requeteCreationPartie lève une exception pour une clé de joueur invalide.
        */
        val QECC = QuiEstCeClient(ADRESS, PORT)
        assertThrows<IllegalArgumentException> { QECC.requeteCreationPartie(Int.MAX_VALUE, "13 caractères") }
    }

    @Test
    fun testRequeteCreationPartie5() {
        /*
        Intention : vérifier que la méthode requeteCreationPartie lève une exception si l'id et la clé existent mais ne se correspondent pas.
        */
        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        assertThrows<QuiEstCeException> { QECC.requeteCreationPartie(j1.id, j2.cle) }
    }

    @Test
    fun testRequeteEtatPartie1() {
        /*
       Intention : vérifier que la méthode requeteEtatPartie renvoie les bonnes informations.
       */
        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)


        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)
        val etat = QECC.requeteEtatPartie(partieId)

        assertEquals(etat.idJoueur1,  j1.id)

    }

    @Test
    fun testRequeteEtatPartie2() {
        /*
        Intention : vérifier que la méthode requeteEtatPartie renvoie les bonnes informations pour le joueur 2.
        */
        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)
        QECC.requeteRejoindrePartie(partieId, j2.id, j2.cle)
        val etat = QECC.requeteEtatPartie(partieId)

        assertEquals(etat.idJoueur2,  j2.id)
    }

    @Test
    fun testRequeteEtatPartie3() {
        /*
       Intention : vérifier que la méthode requeteEtatPartie renvoie bien l'étape CREEE pour une partie créée.
       */
        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)
        val etat = QECC.requeteEtatPartie(partieId)

        assertEquals(ETAPE.CREEE, etat.etape)
    }

    @Test
    fun testRequeteEtatPartie4() {
        /*
        Intention : vérifier que la méthode requeteEtatPartie renvoie bien l'étape INITIALISATION pour une partie rejointe.
        */
        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)
        QECC.requeteRejoindrePartie(partieId, j2.id, j2.cle)
        val etat = QECC.requeteEtatPartie(partieId)

        assertEquals(ETAPE.INITIALISATION, etat.etape)
    }

    @Test
    fun testRequeteEtatPartie5() {
        /*
        Intention : vérifier que la méthode requeteEtatPartie renvoie bien l'étape INITIALISATION pour une partie où un personnage a été choisi.
        */
        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)
        QECC.requeteRejoindrePartie(partieId, j2.id, j2.cle)
        QECC.requeteChoixPersonnage(partieId, j1.id, j1.cle, 0, 0)
        val etat = QECC.requeteEtatPartie(partieId)

        assertEquals(ETAPE.INITIALISATION, etat.etape)
    }

    @Test
    fun testRequeteEtatPartie6() {
        /*
        Intention : vérifier que la méthode requeteEtatPartie renvoie bien l'étape ATTENTE_QUESTION pour une partie où les personnages ont été choisis.
        */
        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)
        QECC.requeteRejoindrePartie(partieId, j2.id, j2.cle)
        QECC.requeteChoixPersonnage(partieId, j1.id, j1.cle, 0, 0)
        QECC.requeteChoixPersonnage(partieId, j2.id, j2.cle, 0, 0)
        val etat = QECC.requeteEtatPartie(partieId)

        assertEquals(ETAPE.ATTENTE_QUESTION, etat.etape)
    }

    @Test
    fun testRequeteEtatPartie7() {
        /*
        Intention : vérifier que la méthode requeteEtatPartie renvoie bien l'étape ATTENTE_REPONSE pour une partie où une question a été posée.
        */
        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)
        QECC.requeteRejoindrePartie(partieId, j2.id, j2.cle)
        QECC.requeteChoixPersonnage(partieId, j1.id, j1.cle, 0, 0)
        QECC.requeteChoixPersonnage(partieId, j2.id, j2.cle, 0, 0)
        QECC.requetePoserQuestion(partieId, j1.id, j1.cle, "question")

        val etat = QECC.requeteEtatPartie(partieId)

        assertEquals(ETAPE.ATTENTE_REPONSE, etat.etape)
    }

    @Test
    fun testRequeteEtatPartie8() {
        /*
        Intention : vérifier que la méthode requeteEtatPartie renvoie bien l'étape ATTENTE_REFLEXION pour une partie où une réponse a été donnée.
        */
        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)
        QECC.requeteRejoindrePartie(partieId, j2.id, j2.cle)
        QECC.requeteChoixPersonnage(partieId, j1.id, j1.cle, 0, 0)
        QECC.requeteChoixPersonnage(partieId, j2.id, j2.cle, 0, 0)
        QECC.requetePoserQuestion(partieId, j1.id, j1.cle, "question")
        QECC.requeteDonnerReponse(partieId, j2.id, j2.cle, "oui")

        val etat = QECC.requeteEtatPartie(partieId)

        assertEquals(ETAPE.ATTENTE_REFLEXION, etat.etape)
    }

    @Test
    fun testRequeteEtatPartie9() {
        /*
        Intention : vérifier que la méthode requeteEtatPartie renvoie bien l'étape TERMINEE pour une partie où un joueur a trouvé le personnage.
        */
        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)
        QECC.requeteRejoindrePartie(partieId, j2.id, j2.cle)
        QECC.requeteChoixPersonnage(partieId, j1.id, j1.cle, 0, 0)
        QECC.requeteChoixPersonnage(partieId, j2.id, j2.cle, 0, 0)
        QECC.requetePoserQuestion(partieId, j1.id, j1.cle, "question")
        QECC.requeteDonnerReponse(partieId, j2.id, j2.cle, "oui")
        QECC.requeteTrouve(partieId, j1.id, j1.cle, 0, 0)

        val etat = QECC.requeteEtatPartie(partieId)

        assertEquals(ETAPE.TERMINEE, etat.etape)
    }

    @Test
    fun testRequeteEtatPartie10() {
        /*
        Intention : vérifier que la méthode requeteEtatPartie lève une exception pour un ID de partie invalide.
        */
        val QECC = QuiEstCeClient(ADRESS, PORT)
        assertThrows<IllegalArgumentException> {QECC.requeteEtatPartie(-1)}
    }

    @Test
    fun testRequeteEtatPartie11() {
        /*
        Intention : vérifier que la méthode requeteEtatPartie lève une exception pour un ID de partie inexistant.
        */
        val QECC = QuiEstCeClient(ADRESS, PORT)
        assertThrows<QuiEstCeException> {QECC.requeteEtatPartie(Int.MAX_VALUE)}
    }

    @Test
    fun testRequeteListeParties1() {
        /*
        Intention : vérifier que la méthode requeteListeParties contient bien l'ID d'une partie créée.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)

        assertTrue(QECC.requeteListeParties().contains(partieId))
    }

    @Test
    fun testRequeteListeParties2() {
        /*
        Intention : vérifier que la méthode requeteListeParties met bien à jour la liste des parties.
        */
        val QECC = QuiEstCeClient(ADRESS, PORT)
        val taille = QECC.requeteListeParties().size

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)

        assertFalse(QECC.requeteListeParties().size == taille)
    }

    @Test
    fun testRequeteListePartiesCrees1() {
        /*
        Intention : vérifier que la méthode requeteListePartiesCreees contient bien l'ID d'une partie créée.
        */
        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)

        assertTrue(QECC.requeteListePartiesCreees().contains(partieId))
    }

    @Test
    fun testRequeteListePartiesCrees2() {
        /*
        Intention : vérifier que la méthode requeteListePartiesCreees met bien à jour la liste des parties créées.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)
        val taille = QECC.requeteListeParties().size

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)

        assertFalse(QECC.requeteListePartiesCreees().size == taille)
    }

    @Test
    fun testRequeteListePartiesTerminees1() {
        /*
        Intention : vérifier que la méthode requeteListePartiesTerminees contient bien l'ID d'une partie terminée.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)
        QECC.requeteRejoindrePartie(partieId, j2.id, j2.cle)
        QECC.requeteChoixPersonnage(partieId, j1.id, j1.cle, 0, 0)
        QECC.requeteChoixPersonnage(partieId, j2.id, j2.cle, 0, 0)
        QECC.requetePoserQuestion(partieId, j1.id, j1.cle, "question")
        QECC.requeteDonnerReponse(partieId, j2.id, j2.cle, "oui")
        QECC.requeteTrouve(partieId, j1.id, j1.cle, 0, 0)

        assertTrue(QECC.requeteListePartiesTerminees().contains(partieId))
    }

    @Test
    fun testRequeteListePartiesTerminees2() {
        /*
        Intention : vérifier que la méthode requeteListePartiesTerminees met bien à jour la liste des parties terminées.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)
        val taille = QECC.requeteListePartiesTerminees().size

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)
        QECC.requeteRejoindrePartie(partieId, j2.id, j2.cle)
        QECC.requeteChoixPersonnage(partieId, j1.id, j1.cle, 0, 0)
        QECC.requeteChoixPersonnage(partieId, j2.id, j2.cle, 0, 0)
        QECC.requetePoserQuestion(partieId, j1.id, j1.cle, "question")
        QECC.requeteDonnerReponse(partieId, j2.id, j2.cle, "oui")
        QECC.requeteTrouve(partieId, j1.id, j1.cle, 0, 0)

        assertFalse(taille == QECC.requeteListePartiesTerminees().size)
    }

    @Test
    fun testRequeteRejoindrePartie1() {
        /*
        Intention : vérifier que la méthode requeteRejoindrePartie lève une exception pour un ID de partie invalide.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        assertThrows<IllegalArgumentException> { QECC.requeteRejoindrePartie(-1, j1.id, j1.cle)}
    }

    @Test
    fun testRequeteRejoindrePartie2() {
        /*
        Intention : vérifier que la méthode requeteRejoindrePartie lève une exception pour un ID de joueur invalide.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)

        assertThrows<IllegalArgumentException> { QECC.requeteRejoindrePartie(partieId, -1, j1.cle)}
    }

    @Test
    fun testRequeteRejoindrePartie3() {
        /*
        Intention : vérifier que la méthode requeteRejoindrePartie lève une exception pour une clé de joueur invalide.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)

        assertThrows<IllegalArgumentException> { QECC.requeteRejoindrePartie(partieId, j1.id, "13 caractères")}
    }

    @Test
    fun testRequeteRejoindrePartie4() {
        /*
        Intention : vérifier que la méthode requeteRejoindrePartie lève une exception pour un ID de partie inexistant.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        assertThrows<QuiEstCeException> { QECC.requeteRejoindrePartie(Int.MAX_VALUE, j1.id, j1.cle)}
    }

    @Test
    fun testRequeteRejoindrePartie5() {
        /*
        Intention : vérifier que la méthode requeteRejoindrePartie lève une exception pour un ID de joueur inexistant.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)

        assertThrows<QuiEstCeException> { QECC.requeteRejoindrePartie(partieId, Int.MAX_VALUE, j2.cle)}
    }

    @Test
    fun testRequeteRejoindrePartie6() {
        /*
        Intention : vérifier que la méthode requeteRejoindrePartie lève une exception pour une clé de joueur inexistante.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)

        assertThrows<QuiEstCeException> { QECC.requeteRejoindrePartie(partieId, j2.id, "clé d'un joueur qui n'existe pas")}
    }

    @Test
    fun testRequeteRejoindrePartie7() {
        /*
        Intention : vérifier que la méthode requeteRejoindrePartie met bien à jour l'état de la partie.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)
        QECC.requeteRejoindrePartie(partieId, j2.id, j2.cle)
        val etat = QECC.requeteEtatPartie(partieId)

        assertTrue(etat.idJoueur1 == j1.id && etat.idJoueur2 == j2.id && etat.etape == ETAPE.INITIALISATION)
    }

    @Test
    fun testRequeteChoixPersonnage1() {
        /*
        Intention : vérifier que la méthode requeteChoixPersonnage lève une exception pour un ID de partie invalide.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        assertThrows<IllegalArgumentException> { QECC.requeteChoixPersonnage(-1, j1.id, j1.cle, 0, 0) }
    }

    @Test
    fun testRequeteChoixPersonnage2() {
        /*
        Intention : vérifier que la méthode requeteChoixPersonnage lève une exception pour un ID de joueur invalide.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)
        QECC.requeteRejoindrePartie(partieId, j2.id, j2.cle)

        assertThrows<IllegalArgumentException> { QECC.requeteChoixPersonnage(partieId, -1, j1.cle, 0, 0)}
    }

    @Test
    fun testRequeteChoixPersonnage3() {
        /*
        Intention : vérifier que la méthode requeteChoixPersonnage lève une exception pour une clé de joueur invalide.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)
        QECC.requeteRejoindrePartie(partieId, j2.id, j2.cle)

        assertThrows<IllegalArgumentException> { QECC.requeteChoixPersonnage(partieId, j1.id, "13 caractères", 0, 0)}
    }

    @Test
    fun testRequeteChoixPersonnage4() {
        /*
        Intention : vérifier que la méthode requeteChoixPersonnage lève une exception pour un numéro de ligne invalide.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)
        QECC.requeteRejoindrePartie(partieId, j2.id, j2.cle)

        assertThrows<IllegalArgumentException> { QECC.requeteChoixPersonnage(partieId, j1.id, j1.cle, -1, 0)}
    }

    @Test
    fun testRequeteChoixPersonnage5() {
        /*
        Intention : vérifier que la méthode requeteChoixPersonnage lève une exception pour un numéro de colonne invalide.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)
        QECC.requeteRejoindrePartie(partieId, j2.id, j2.cle)

        assertThrows<IllegalArgumentException> { QECC.requeteChoixPersonnage(partieId, j1.id, j1.cle, 0, -1)}

    }

    @Test
    fun testRequeteChoixPersonnage6() {
        /*
        Intention : vérifier que la méthode requeteChoixPersonnage lève une exception pour un ID de partie inexistant.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)
        QECC.requeteRejoindrePartie(partieId, j2.id, j2.cle)

        assertThrows<QuiEstCeException> { QECC.requeteChoixPersonnage(Int.MAX_VALUE, j1.id, j1.cle, 0, 0)}

    }

    @Test
    fun testRequeteChoixPersonnage7() {
        /*
        Intention : vérifier que la méthode requeteChoixPersonnage lève une exception pour un ID de joueur inexistant.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)
        QECC.requeteRejoindrePartie(partieId, j2.id, j2.cle)

        assertThrows<QuiEstCeException> { QECC.requeteChoixPersonnage(partieId, Int.MAX_VALUE, j1.cle, 0, 0)}
    }

    @Test
    fun testRequeteChoixPersonnage8() {
        /*
        Intention : vérifier que la méthode requeteChoixPersonnage lève une exception pour une clé de joueur inexistante.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)
        QECC.requeteRejoindrePartie(partieId, j2.id, j2.cle)

        assertThrows<QuiEstCeException> { QECC.requeteChoixPersonnage(partieId, j1.id, "clé d'un joueur qui n'existe pas", 0, 0)}
    }

    @Test
    fun testRequeteChoixPersonnage9() {
        /*
        Intention : vérifier que la méthode requeteChoixPersonnage ne lève pas d'exception pour des paramètres valides.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)
        QECC.requeteRejoindrePartie(partieId, j2.id, j2.cle)

        assertDoesNotThrow { QECC.requeteChoixPersonnage(partieId, j1.id, j1.cle, 0, 0) }
    }

    @Test
    fun testRequeteGrilleJoueur1() {
        /*
        Intention : vérifier que la méthode requeteGrilleJoueur lève une exception pour un ID de partie invalide.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)

        assertThrows<IllegalArgumentException> { QECC.requeteGrilleJoueur(-1, j1.id) }
    }

    @Test
    fun testRequeteGrilleJoueur2() {
        /*
        Intention : vérifier que la méthode requeteGrilleJoueur lève une exception pour un ID de joueur invalide.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)

        assertThrows<IllegalArgumentException> { QECC.requeteGrilleJoueur(partieId, -1) }
    }

    @Test
    fun testRequeteGrilleJoueur3() {
        /*
        Intention : vérifier que la méthode requeteGrilleJoueur lève une exception pour un ID de partie inexistant.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)

        assertThrows<QuiEstCeException> { QECC.requeteGrilleJoueur(Int.MAX_VALUE, j1.id) }
    }

    @Test
    fun testRequeteGrilleJoueur4() {
        /*
        Intention : vérifier que la méthode requeteGrilleJoueur lève une exception pour un ID de joueur inexistant.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)

        assertThrows<QuiEstCeException> { QECC.requeteGrilleJoueur(partieId, Int.MAX_VALUE) }
    }

    @Test
    fun testRequeteGrilleJoueur5() {
        /*
        Intention : vérifier que la méthode requeteGrilleJoueur ne lève pas d'exception pour des paramètres valides.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)

        assertDoesNotThrow { QECC.requeteGrilleJoueur(partieId, j1.id) }
    }

    @Test
    fun testRequetePoserQuestion1() {
        /*
        Intention : vérifier que la méthode requetePoserQuestion lève une exception pour un ID de partie invalide.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)
        QECC.requeteRejoindrePartie(partieId, j2.id, j2.cle)

        QECC.requeteChoixPersonnage(partieId, j1.id, j1.cle, 0, 0)
        QECC.requeteChoixPersonnage(partieId, j2.id, j2.cle, 0, 0)

        assertThrows<IllegalArgumentException> { QECC.requetePoserQuestion(-1, j1.id, j1.cle, "question") }
    }

    @Test
    fun testRequetePoserQuestion2() {
        /*
        Intention : vérifier que la méthode requetePoserQuestion lève une exception pour un ID de joueur invalide.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)
        QECC.requeteRejoindrePartie(partieId, j2.id, j2.cle)

        QECC.requeteChoixPersonnage(partieId, j1.id, j1.cle, 0, 0)
        QECC.requeteChoixPersonnage(partieId, j2.id, j2.cle, 0, 0)

        assertThrows<IllegalArgumentException> { QECC.requetePoserQuestion(partieId, -1, j1.cle, "question") }
    }

    @Test
    fun testRequetePoserQuestion3() {
        /*
        Intention : vérifier que la méthode requetePoserQuestion lève une exception pour une clé de joueur invalide.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)
        QECC.requeteRejoindrePartie(partieId, j2.id, j2.cle)

        QECC.requeteChoixPersonnage(partieId, j1.id, j1.cle, 0, 0)
        QECC.requeteChoixPersonnage(partieId, j2.id, j2.cle, 0, 0)

        assertThrows<IllegalArgumentException> { QECC.requetePoserQuestion(partieId, j1.id, "13 caractères", "question") }
    }

    @Test
    fun testRequetePoserQuestion4() {
        /*
        Intention : vérifier que la méthode requetePoserQuestion lève une exception pour une question vide.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)
        QECC.requeteRejoindrePartie(partieId, j2.id, j2.cle)

        QECC.requeteChoixPersonnage(partieId, j1.id, j1.cle, 0, 0)
        QECC.requeteChoixPersonnage(partieId, j2.id, j2.cle, 0, 0)

        assertThrows<IllegalArgumentException> { QECC.requetePoserQuestion(partieId, j1.id, j1.cle, "") }
    }

    @Test
    fun testRequetePoserQuestion5() {
        /*
        Intention : vérifier que la méthode requetePoserQuestion lève une exception pour un ID de partie inexistant.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)
        QECC.requeteRejoindrePartie(partieId, j2.id, j2.cle)

        QECC.requeteChoixPersonnage(partieId, j1.id, j1.cle, 0, 0)
        QECC.requeteChoixPersonnage(partieId, j2.id, j2.cle, 0, 0)

        assertThrows<QuiEstCeException> { QECC.requetePoserQuestion(Int.MAX_VALUE, j1.id, j1.cle, "question") }
    }

    @Test
    fun testRequetePoserQuestion6() {
        /*
        Intention : vérifier que la méthode requetePoserQuestion lève une exception pour un ID de joueur inexistant.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)
        QECC.requeteRejoindrePartie(partieId, j2.id, j2.cle)

        QECC.requeteChoixPersonnage(partieId, j1.id, j1.cle, 0, 0)
        QECC.requeteChoixPersonnage(partieId, j2.id, j2.cle, 0, 0)

        assertThrows<QuiEstCeException> { QECC.requetePoserQuestion(partieId, Int.MAX_VALUE, j1.cle, "question") }
    }

    @Test
    fun testRequetePoserQuestion7() {
        /*
        Intention : vérifier que la méthode requetePoserQuestion lève une exception pour une clé de joueur inexistante.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)
        QECC.requeteRejoindrePartie(partieId, j2.id, j2.cle)

        QECC.requeteChoixPersonnage(partieId, j1.id, j1.cle, 0, 0)
        QECC.requeteChoixPersonnage(partieId, j2.id, j2.cle, 0, 0)

        assertThrows<QuiEstCeException> { QECC.requetePoserQuestion(partieId, j1.id, "clé d'un joueur qui n'existe pas", "question") }
    }

    @Test
    fun testRequetePoserQuestion8() {
        /*
        Intention : vérifier que la méthode requetePoserQuestion met bien à jour la question courante dans l'état de la partie.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)
        QECC.requeteRejoindrePartie(partieId, j2.id, j2.cle)

        QECC.requeteChoixPersonnage(partieId, j1.id, j1.cle, 0, 0)
        QECC.requeteChoixPersonnage(partieId, j2.id, j2.cle, 0, 0)

        QECC.requetePoserQuestion(partieId, j1.id, j1.cle, "question")

        assertEquals("question", QECC.requeteEtatPartie(partieId).questionCourante)
    }

    @Test
    fun testRequeteDonnerReponse1() {
        /*
        Intention : vérifier que la méthode requeteDonnerReponse lève une exception pour un ID de partie invalide.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)
        QECC.requeteRejoindrePartie(partieId, j2.id, j2.cle)

        QECC.requeteChoixPersonnage(partieId, j1.id, j1.cle, 0, 0)
        QECC.requeteChoixPersonnage(partieId, j2.id, j2.cle, 0, 0)

        QECC.requetePoserQuestion(partieId, j1.id, j1.cle, "question")

        assertThrows<IllegalArgumentException> { QECC.requeteDonnerReponse(-1, j2.id, j2.cle, "oui") }
    }

    @Test
    fun testRequeteDonnerReponse2() {
        /*
        Intention : vérifier que la méthode requeteDonnerReponse lève une exception pour un ID de joueur invalide.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)
        QECC.requeteRejoindrePartie(partieId, j2.id, j2.cle)

        QECC.requeteChoixPersonnage(partieId, j1.id, j1.cle, 0, 0)
        QECC.requeteChoixPersonnage(partieId, j2.id, j2.cle, 0, 0)

        QECC.requetePoserQuestion(partieId, j1.id, j1.cle, "question")

        assertThrows<IllegalArgumentException> { QECC.requeteDonnerReponse(partieId, -1, j2.cle, "oui") }
    }

    @Test
    fun testRequeteDonnerReponse3() {
        /*
        Intention : vérifier que la méthode requeteDonnerReponse lève une exception pour une clé de joueur invalide.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)
        QECC.requeteRejoindrePartie(partieId, j2.id, j2.cle)

        QECC.requeteChoixPersonnage(partieId, j1.id, j1.cle, 0, 0)
        QECC.requeteChoixPersonnage(partieId, j2.id, j2.cle, 0, 0)

        QECC.requetePoserQuestion(partieId, j1.id, j1.cle, "question")

        assertThrows<IllegalArgumentException> { QECC.requeteDonnerReponse(partieId, j2.id, "13 caractères", "oui") }
    }

    @Test
    fun testRequeteDonnerReponse4() {
        /*
        Intention : vérifier que la méthode requeteDonnerReponse lève une exception pour une réponse invalide.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)
        QECC.requeteRejoindrePartie(partieId, j2.id, j2.cle)

        QECC.requeteChoixPersonnage(partieId, j1.id, j1.cle, 0, 0)
        QECC.requeteChoixPersonnage(partieId, j2.id, j2.cle, 0, 0)

        QECC.requetePoserQuestion(partieId, j1.id, j1.cle, "question")

        assertThrows<IllegalArgumentException> { QECC.requeteDonnerReponse(partieId, j2.id, j2.cle, "ptet' ben") }
    }

    @Test
    fun testRequeteDonnerReponse5() {
        /*
        Intention : vérifier que la méthode requeteDonnerReponse lève une exception pour un ID de partie inexistant.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)
        QECC.requeteRejoindrePartie(partieId, j2.id, j2.cle)

        QECC.requeteChoixPersonnage(partieId, j1.id, j1.cle, 0, 0)
        QECC.requeteChoixPersonnage(partieId, j2.id, j2.cle, 0, 0)

        QECC.requetePoserQuestion(partieId, j1.id, j1.cle, "question")

        assertThrows<QuiEstCeException> { QECC.requeteDonnerReponse(Int.MAX_VALUE, j2.id, j2.cle, "oui") }
    }

    @Test
    fun testRequeteDonnerReponse6() {
        /*
        Intention : vérifier que la méthode requeteDonnerReponse lève une exception pour un ID de joueur inexistant.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)
        QECC.requeteRejoindrePartie(partieId, j2.id, j2.cle)

        QECC.requeteChoixPersonnage(partieId, j1.id, j1.cle, 0, 0)
        QECC.requeteChoixPersonnage(partieId, j2.id, j2.cle, 0, 0)

        QECC.requetePoserQuestion(partieId, j1.id, j1.cle, "question")

        assertThrows<QuiEstCeException> { QECC.requeteDonnerReponse(partieId, Int.MAX_VALUE, j2.cle, "oui") }
    }

    @Test
    fun testRequeteDonnerReponse7() {
        /*
        Intention : vérifier que la méthode requeteDonnerReponse lève une exception pour une clé de joueur inexistante.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)
        QECC.requeteRejoindrePartie(partieId, j2.id, j2.cle)

        QECC.requeteChoixPersonnage(partieId, j1.id, j1.cle, 0, 0)
        QECC.requeteChoixPersonnage(partieId, j2.id, j2.cle, 0, 0)

        QECC.requetePoserQuestion(partieId, j1.id, j1.cle, "question")

        assertThrows<QuiEstCeException> { QECC.requeteDonnerReponse(partieId, j2.id, "clé d'un joueur qui n'existe pas", "oui") }
    }

    @Test
    fun testRequeteDonnerReponse8() {
        /*
        Intention : vérifier que la méthode requeteDonnerReponse met bien à jour la réponse courante et l'étape dans l'état de la partie.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)
        QECC.requeteRejoindrePartie(partieId, j2.id, j2.cle)

        QECC.requeteChoixPersonnage(partieId, j1.id, j1.cle, 0, 0)
        QECC.requeteChoixPersonnage(partieId, j2.id, j2.cle, 0, 0)

        QECC.requetePoserQuestion(partieId, j1.id, j1.cle, "question")
        QECC.requeteDonnerReponse(partieId, j2.id, j2.cle, "oui")

        val etat = QECC.requeteEtatPartie(partieId)
        assertTrue(etat.etape == ETAPE.ATTENTE_REFLEXION && etat.reponseCourante == "oui")
    }

    @Test
    fun testRequeteChercherEncore1() {
        /*
        Intention : vérifier que la méthode requeteChercherEncore lève une exception pour un ID de partie invalide.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)
        QECC.requeteRejoindrePartie(partieId, j2.id, j2.cle)

        QECC.requeteChoixPersonnage(partieId, j1.id, j1.cle, 0, 0)
        QECC.requeteChoixPersonnage(partieId, j2.id, j2.cle, 0, 0)

        QECC.requetePoserQuestion(partieId, j1.id, j1.cle, "question")
        QECC.requeteDonnerReponse(partieId, j2.id, j2.cle, "oui")

        assertThrows<IllegalArgumentException> { QECC.requeteChercherEncore(-1, j1.id, j1.cle) }
    }

    @Test
    fun testRequeteChercherEncore2() {
        /*
        Intention : vérifier que la méthode requeteChercherEncore lève une exception pour un ID de joueur invalide.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)
        QECC.requeteRejoindrePartie(partieId, j2.id, j2.cle)

        QECC.requeteChoixPersonnage(partieId, j1.id, j1.cle, 0, 0)
        QECC.requeteChoixPersonnage(partieId, j2.id, j2.cle, 0, 0)

        QECC.requetePoserQuestion(partieId, j1.id, j1.cle, "question")
        QECC.requeteDonnerReponse(partieId, j2.id, j2.cle, "oui")

        assertThrows<IllegalArgumentException> { QECC.requeteChercherEncore(partieId, -1, j1.cle) }
    }

    @Test
    fun testRequeteChercherEncore3() {
        /*
        Intention : vérifier que la méthode requeteChercherEncore lève une exception pour une clé de joueur invalide.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)
        QECC.requeteRejoindrePartie(partieId, j2.id, j2.cle)

        QECC.requeteChoixPersonnage(partieId, j1.id, j1.cle, 0, 0)
        QECC.requeteChoixPersonnage(partieId, j2.id, j2.cle, 0, 0)

        QECC.requetePoserQuestion(partieId, j1.id, j1.cle, "question")
        QECC.requeteDonnerReponse(partieId, j2.id, j2.cle, "oui")

        assertThrows<IllegalArgumentException> { QECC.requeteChercherEncore(partieId, j1.id, "13 caractères") }
    }

    @Test
    fun testRequeteChercherEncore4() {
        /*
        Intention : vérifier que la méthode requeteChercherEncore lève une exception pour un ID de partie inexistant.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)
        QECC.requeteRejoindrePartie(partieId, j2.id, j2.cle)

        QECC.requeteChoixPersonnage(partieId, j1.id, j1.cle, 0, 0)
        QECC.requeteChoixPersonnage(partieId, j2.id, j2.cle, 0, 0)

        QECC.requetePoserQuestion(partieId, j1.id, j1.cle, "question")
        QECC.requeteDonnerReponse(partieId, j2.id, j2.cle, "oui")

        assertThrows<QuiEstCeException> { QECC.requeteChercherEncore(Int.MAX_VALUE, j1.id, j1.cle) }
    }

    @Test
    fun testRequeteChercherEncore5() {
        /*
        Intention : vérifier que la méthode requeteChercherEncore lève une exception pour un ID de joueur inexistant.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)
        QECC.requeteRejoindrePartie(partieId, j2.id, j2.cle)

        QECC.requeteChoixPersonnage(partieId, j1.id, j1.cle, 0, 0)
        QECC.requeteChoixPersonnage(partieId, j2.id, j2.cle, 0, 0)

        QECC.requetePoserQuestion(partieId, j1.id, j1.cle, "question")
        QECC.requeteDonnerReponse(partieId, j2.id, j2.cle, "oui")

        assertThrows<QuiEstCeException> { QECC.requeteChercherEncore(j1.id, Int.MAX_VALUE, j1.cle) }
    }

    @Test
    fun testRequeteChercherEncore6() {
        /*
        Intention : vérifier que la méthode requeteChercherEncore lève une exception pour une clé de joueur inexistante.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)
        QECC.requeteRejoindrePartie(partieId, j2.id, j2.cle)

        QECC.requeteChoixPersonnage(partieId, j1.id, j1.cle, 0, 0)
        QECC.requeteChoixPersonnage(partieId, j2.id, j2.cle, 0, 0)

        QECC.requetePoserQuestion(partieId, j1.id, j1.cle, "question")
        QECC.requeteDonnerReponse(partieId, j2.id, j2.cle, "oui")

        assertThrows<QuiEstCeException> { QECC.requeteChercherEncore(j1.id, j1.id, "clé d'un joueur qui n'existe pas") }
    }

    @Test
    fun testRequeteChercherEncore7() {
        /*
        Intention : vérifier que la méthode requeteChercherEncore met bien à jour l'étape de la partie à ATTENTE_QUESTION.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)
        QECC.requeteRejoindrePartie(partieId, j2.id, j2.cle)

        QECC.requeteChoixPersonnage(partieId, j1.id, j1.cle, 0, 0)
        QECC.requeteChoixPersonnage(partieId, j2.id, j2.cle, 0, 0)

        QECC.requetePoserQuestion(partieId, j1.id, j1.cle, "question")
        QECC.requeteDonnerReponse(partieId, j2.id, j2.cle, "oui")

        QECC.requeteChercherEncore(partieId, j1.id, j1.cle)

        assertTrue(QECC.requeteEtatPartie(partieId).etape == ETAPE.ATTENTE_QUESTION)
    }

    @Test
    fun testRequeteTrouve1() {
        /*
        Intention : vérifier que la méthode requeteTrouve lève une exception pour un ID de partie invalide.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)
        QECC.requeteRejoindrePartie(partieId, j2.id, j2.cle)

        QECC.requeteChoixPersonnage(partieId, j1.id, j1.cle, 0, 0)
        QECC.requeteChoixPersonnage(partieId, j2.id, j2.cle, 0, 0)

        QECC.requetePoserQuestion(partieId, j1.id, j1.cle, "question")
        QECC.requeteDonnerReponse(partieId, j2.id, j2.cle, "oui")

        assertThrows<IllegalArgumentException> { QECC.requeteTrouve(-1, j1.id, j1.cle, 0, 0) }
    }

    @Test
    fun testRequeteTrouve2() {
        /*
        Intention : vérifier que la méthode requeteTrouve lève une exception pour un ID de joueur invalide.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)
        QECC.requeteRejoindrePartie(partieId, j2.id, j2.cle)

        QECC.requeteChoixPersonnage(partieId, j1.id, j1.cle, 0, 0)
        QECC.requeteChoixPersonnage(partieId, j2.id, j2.cle, 0, 0)

        QECC.requetePoserQuestion(partieId, j1.id, j1.cle, "question")
        QECC.requeteDonnerReponse(partieId, j2.id, j2.cle, "oui")

        assertThrows<IllegalArgumentException> { QECC.requeteTrouve(partieId, -1, j1.cle, 0, 0) }
    }

    @Test
    fun testRequeteTrouve3() {
        /*
        Intention : vérifier que la méthode requeteTrouve lève une exception pour une clé de joueur invalide.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)
        QECC.requeteRejoindrePartie(partieId, j2.id, j2.cle)

        QECC.requeteChoixPersonnage(partieId, j1.id, j1.cle, 0, 0)
        QECC.requeteChoixPersonnage(partieId, j2.id, j2.cle, 0, 0)

        QECC.requetePoserQuestion(partieId, j1.id, j1.cle, "question")
        QECC.requeteDonnerReponse(partieId, j2.id, j2.cle, "oui")

        assertThrows<IllegalArgumentException> { QECC.requeteTrouve(partieId, j1.id, "13 caractères", 0, 0) }
    }

    @Test
    fun testRequeteTrouve4() {
        /*
        Intention : vérifier que la méthode requeteTrouve lève une exception pour un numéro de ligne invalide.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)
        QECC.requeteRejoindrePartie(partieId, j2.id, j2.cle)

        QECC.requeteChoixPersonnage(partieId, j1.id, j1.cle, 0, 0)
        QECC.requeteChoixPersonnage(partieId, j2.id, j2.cle, 0, 0)

        QECC.requetePoserQuestion(partieId, j1.id, j1.cle, "question")
        QECC.requeteDonnerReponse(partieId, j2.id, j2.cle, "oui")

        assertThrows<IllegalArgumentException> { QECC.requeteTrouve(partieId, j1.id, j1.cle, -1, 0) }
    }

    @Test
    fun testRequeteTrouve5() {
        /*
        Intention : vérifier que la méthode requeteTrouve lève une exception pour un numéro de colonne invalide.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)
        QECC.requeteRejoindrePartie(partieId, j2.id, j2.cle)

        QECC.requeteChoixPersonnage(partieId, j1.id, j1.cle, 0, 0)
        QECC.requeteChoixPersonnage(partieId, j2.id, j2.cle, 0, 0)

        QECC.requetePoserQuestion(partieId, j1.id, j1.cle, "question")
        QECC.requeteDonnerReponse(partieId, j2.id, j2.cle, "oui")

        assertThrows<IllegalArgumentException> { QECC.requeteTrouve(partieId, j1.id, j1.cle, 0, -1) }
    }

    @Test
    fun testRequeteTrouve6() {
        /*
        Intention : vérifier que la méthode requeteTrouve lève une exception pour un ID de partie inexistant.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5,20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)
        QECC.requeteRejoindrePartie(partieId, j2.id, j2.cle)

        QECC.requeteChoixPersonnage(partieId, j1.id, j1.cle, 0, 0)
        QECC.requeteChoixPersonnage(partieId, j2.id, j2.cle, 0, 0)

        QECC.requetePoserQuestion(partieId, j1.id, j1.cle, "question")
        QECC.requeteDonnerReponse(partieId, j2.id, j2.cle, "oui")

        assertThrows<QuiEstCeException> { QECC.requeteTrouve(Int.MAX_VALUE, j1.id, j1.cle, 0, 0) }
    }

    @Test
    fun testRequeteTrouve7() {
        /*
        Intention : vérifier que la méthode requeteTrouve lève une exception pour un ID de joueur inexistant.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5, 20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5, 20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5, 20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5, 20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)
        QECC.requeteRejoindrePartie(partieId, j2.id, j2.cle)

        QECC.requeteChoixPersonnage(partieId, j1.id, j1.cle, 0, 0)
        QECC.requeteChoixPersonnage(partieId, j2.id, j2.cle, 0, 0)

        QECC.requetePoserQuestion(partieId, j1.id, j1.cle, "question")
        QECC.requeteDonnerReponse(partieId, j2.id, j2.cle, "oui")

        assertThrows<QuiEstCeException> { QECC.requeteTrouve(partieId, Int.MAX_VALUE, j1.cle, 0, 0) }
    }

    @Test
    fun testRequeteTrouve8() {
        /*
        Intention : vérifier que la méthode requeteTrouve lève une exception pour une clé de joueur inexistante.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5, 20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5, 20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5, 20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5, 20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)
        QECC.requeteRejoindrePartie(partieId, j2.id, j2.cle)

        QECC.requeteChoixPersonnage(partieId, j1.id, j1.cle, 0, 0)
        QECC.requeteChoixPersonnage(partieId, j2.id, j2.cle, 0, 0)

        QECC.requetePoserQuestion(partieId, j1.id, j1.cle, "question")
        QECC.requeteDonnerReponse(partieId, j2.id, j2.cle, "oui")

        assertThrows<QuiEstCeException> { QECC.requeteTrouve(partieId, j1.id, "clé d'un joueur qui n'existe pas", 0, 0) }
    }

    @Test
    fun testRequeteTrouve9() {
        /*
        Intention : vérifier que la méthode requeteTrouve met bien à jour l'étape de la partie à TERMINEE.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5, 20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5, 20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5, 20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5, 20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)
        QECC.requeteRejoindrePartie(partieId, j2.id, j2.cle)

        QECC.requeteChoixPersonnage(partieId, j1.id, j1.cle, 0, 0)
        QECC.requeteChoixPersonnage(partieId, j2.id, j2.cle, 0, 0)

        QECC.requetePoserQuestion(partieId, j1.id, j1.cle, "question")
        QECC.requeteDonnerReponse(partieId, j2.id, j2.cle, "oui")
        QECC.requeteTrouve(partieId, j1.id, j1.cle, 0, 0)

        val etat = QECC.requeteEtatPartie(partieId)
        assertTrue(etat.etape == ETAPE.TERMINEE)
    }

    @Test
    fun testRequeteTrouve10() {
        /*
        Intention : vérifier que la méthode requeteTrouve ne termine pas la partie si le personnage trouvé n'est pas le bon.
        */

        val QECC = QuiEstCeClient(ADRESS, PORT)

        val nomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5, 20))
        val prenomJ1 = UUID.randomUUID().toString().take(Random.nextInt(5, 20))
        val j1 = QECC.requeteCreationJoueur(nomJ1, prenomJ1)

        val nomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5, 20))
        val prenomJ2 = UUID.randomUUID().toString().take(Random.nextInt(5, 20))
        val j2 = QECC.requeteCreationJoueur(nomJ2, prenomJ2)

        val partieId = QECC.requeteCreationPartie(j1.id, j1.cle)
        QECC.requeteRejoindrePartie(partieId, j2.id, j2.cle)

        QECC.requeteChoixPersonnage(partieId, j1.id, j1.cle, 0, 0)
        QECC.requeteChoixPersonnage(partieId, j2.id, j2.cle, 0, 0)

        QECC.requetePoserQuestion(partieId, j1.id, j1.cle, "question")
        QECC.requeteDonnerReponse(partieId, j2.id, j2.cle, "oui")
        QECC.requeteTrouve(partieId, j1.id, j1.cle, 1, 0)

        val etat = QECC.requeteEtatPartie(partieId)
        assertTrue(etat.etape == ETAPE.ATTENTE_QUESTION)
    }
}