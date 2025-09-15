package controleur

import info.but1.sae2025.data.Personnage
import vue.vueChoixPerso


class ControleurChoixPerso(vue : vueChoixPerso, tab : List<List<Personnage>>) {

    // Index sélectionné
    private var selectedIndex: Int = 7
    val current = vue
    val tab = tab

    // Fonction appelée quand un personnage est cliqué
    fun personnageClique(index: Int, onUpdate: (ancienIndex: Int, nouveauIndex: Int) -> Unit) {
        if (index == selectedIndex) return

        val posPersoSelectionne = current.lienTabGrille[index]
        val persoSelectionne = tab[posPersoSelectionne[0]][posPersoSelectionne[1]]
        current.nomSelectionneLabel.text = "${persoSelectionne.prenom}  ${persoSelectionne.nom}"

        current.selectedIndex = index

        val ancien = selectedIndex
        selectedIndex = index
        onUpdate(ancien, index)

    }

    fun getIndexSelectionne(): Int {
        return selectedIndex
    }
}
