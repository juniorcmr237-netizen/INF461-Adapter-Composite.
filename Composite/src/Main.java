import java.util.ArrayList;
import java.util.List;

interface ElementBibliotheque {
    void afficher(String indentation);
}

// Feuille : élément individuel.
class Document implements ElementBibliotheque {
    private final String titre;

    public Document(String titre) {
        this.titre = titre;
    }

    @Override
    public void afficher(String indentation) {
        System.out.println(indentation + "- " + titre);
    }
}

// Composite : peut contenir des feuilles et d'autres composites.
class CollectionDocuments implements ElementBibliotheque {
    private final String nom;
    private final List<ElementBibliotheque> elements = new ArrayList<>();

    public CollectionDocuments(String nom) {
        this.nom = nom;
    }

    public void ajouter(ElementBibliotheque element) {
        if (element == null) throw new IllegalArgumentException("Élément requis");
        elements.add(element);
    }

    public void retirer(ElementBibliotheque element) {
        elements.remove(element);
    }

    @Override
    public void afficher(String indentation) {
        System.out.println(indentation + "+ " + nom);
        for (ElementBibliotheque element : elements) {
            element.afficher(indentation + "  ");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        CollectionDocuments racine = new CollectionDocuments("Bibliothèque INF461");
        CollectionDocuments cours = new CollectionDocuments("Cours");
        cours.ajouter(new Document("INF461.pdf"));
        cours.ajouter(new Document("Notes.txt"));

        CollectionDocuments travaux = new CollectionDocuments("Travaux pratiques");
        travaux.ajouter(new Document("TP-Adapter.java"));
        travaux.ajouter(new Document("TP-Composite.java"));

        racine.ajouter(cours);
        racine.ajouter(travaux);
        racine.afficher("");
    }
}
