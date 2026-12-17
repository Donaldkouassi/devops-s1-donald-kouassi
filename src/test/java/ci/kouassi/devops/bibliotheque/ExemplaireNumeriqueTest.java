package ci.kouassi.devops.bibliotheque;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ExemplaireNumeriqueTest {

    @Test
    void seulLeRetourParLEmprunteurAutoriseLePretSuivant() {
        Livre livre = new Livre("PROBA-001", "Introduction aux probabilités", "Auteur du TP");
        ExemplaireNumerique exemplaire = new ExemplaireNumerique(livre);

        assertTrue(exemplaire.emprunter("Awa"), "Awa doit pouvoir emprunter le livre disponible");
        assertFalse(exemplaire.emprunter("Donald"), "Un deuxième prêt doit être refusé");
        assertFalse(exemplaire.rendre("Donald"), "Donald ne peut pas rendre le livre d’Awa");
        assertFalse(exemplaire.estDisponible(), "Le retour refusé doit laisser le prêt actif");

        assertTrue(exemplaire.rendre("Awa"), "Awa doit pouvoir rendre son livre");
        assertTrue(exemplaire.emprunter("Donald"), "Donald peut ensuite emprunter le livre");
    }

    @Test
    void unNomVideLaisseLeLivreDisponible() {
        Livre livre = new Livre("PROBA-001", "Introduction aux probabilités", "Auteur du TP");
        ExemplaireNumerique exemplaire = new ExemplaireNumerique(livre);

        assertFalse(exemplaire.emprunter("   "));
        assertTrue(exemplaire.estDisponible());
    }
}
