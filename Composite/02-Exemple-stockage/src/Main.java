import java.util.ArrayList;
import java.util.List;

interface ElementStockage {
    void decrire();
    long taille();
}

class Fichier implements ElementStockage {
    private final String nom;
    private final long octets;
    Fichier(String nom, long octets) {
        if (octets < 0) throw new IllegalArgumentException("Taille invalide");
        this.nom = nom; this.octets = octets;
    }
    public void decrire() { System.out.println("- " + nom + " (" + octets + " octets)"); }
    public long taille() { return octets; }
}

class Dossier implements ElementStockage {
    private final String nom;
    private final List<ElementStockage> elements = new ArrayList<>();
    Dossier(String nom) { this.nom = nom; }
    public void ajouter(ElementStockage e) {
        if (e == null) throw new IllegalArgumentException("Élément obligatoire");
        elements.add(e);
    }
    public void supprimer(ElementStockage e) { elements.remove(e); }
    public void decrire() {
        System.out.println("+ " + nom);
        for (ElementStockage e : elements) e.decrire();
    }
    public long taille() {
        long total = 0;
        for (ElementStockage e : elements) total += e.taille();
        return total;
    }
}

public class Main {
    public static void main(String[] args) {
        Dossier racine = new Dossier("Projet-INF461");
        Dossier sources = new Dossier("sources");
        sources.ajouter(new Fichier("Main.java", 2400));
        sources.ajouter(new Fichier("Diagramme.puml", 900));
        racine.ajouter(sources);
        racine.ajouter(new Fichier("README.md", 650));
        racine.decrire();
        System.out.println("Taille totale : " + racine.taille() + " octets");
    }
}
