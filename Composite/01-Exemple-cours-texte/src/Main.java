import java.util.ArrayList;
import java.util.List;

interface Texte {
    int longueur();
    void afficher();
}

class Paragraphe implements Texte {
    private final String contenu;
    Paragraphe(String contenu) { this.contenu = contenu; }
    public int longueur() { return contenu.length(); }
    public void afficher() { System.out.println(contenu); }
}

class Section implements Texte {
    private final String titre;
    private final List<Texte> sousSections = new ArrayList<>();
    Section(String titre) { this.titre = titre; }
    public void ajouter(Texte texte) {
        if (texte == null) throw new IllegalArgumentException("Texte obligatoire");
        sousSections.add(texte);
    }
    public void retirer(Texte texte) { sousSections.remove(texte); }
    public int longueur() {
        int total = titre.length();
        for (Texte t : sousSections) total += t.longueur();
        return total;
    }
    public void afficher() {
        System.out.println("# " + titre);
        for (Texte t : sousSections) t.afficher();
    }
}

public class Main {
    public static void main(String[] args) {
        Section chapitre = new Section("Chapitre 1 — Patrons");
        chapitre.ajouter(new Paragraphe("Adapter permet de faire collaborer des interfaces."));
        Section sousSection = new Section("Composite");
        sousSection.ajouter(new Paragraphe("Les objets sont organisés en arbre."));
        chapitre.ajouter(sousSection);
        chapitre.afficher();
        System.out.println("Longueur totale : " + chapitre.longueur());
    }
}
