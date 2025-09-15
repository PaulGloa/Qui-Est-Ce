import controleur.controleurBtnConnexionAccueil
import controleur.controleurBtnInscriptionAccueil
import javafx.application.Application
import javafx.scene.Scene
import javafx.stage.Stage
import vue.vueAccueil

class Main() : Application() {
    val scene = Scene(vueAccueil(), 500.0, 400.0)

    override fun start(primaryStage: Stage) {
        val vueAccueil : vueAccueil = vueAccueil()
        vueAccueil.fixeControleurBtnInscription(controleurBtnInscriptionAccueil(this, vueAccueil))
        vueAccueil.fixeControleurBtnConnexion(controleurBtnConnexionAccueil(this, vueAccueil))
        this.scene.root = vueAccueil

        primaryStage.title="Qui est-ce ?"
        primaryStage.scene = scene
        primaryStage.show()

    }
}

fun main(){
    println("Hello, World!")

    Application.launch(Main::class.java)
}
