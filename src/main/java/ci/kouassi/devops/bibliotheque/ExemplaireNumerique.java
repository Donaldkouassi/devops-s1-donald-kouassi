package ci.kouassi.devops.bibliotheque;

public class ExemplaireNumerique {
    private final Livre livre;
    private String emprunteur;

    public ExemplaireNumerique(Livre livre) {
        this.livre = livre;
    }

    public Livre livre() {
        return livre;
    }

    public boolean estDisponible() {
        return emprunteur == null;
    }

    public boolean emprunter(String lecteur) {
        if (lecteur == null || lecteur.isBlank() || !estDisponible()) {
            return false;
        }

        emprunteur = lecteur;
        return true;
    }

    public boolean rendre(String lecteur) {
        if (lecteur == null || !lecteur.equals(emprunteur)) {
            return false;
        }

        emprunteur = null;
        return true;
    }
}