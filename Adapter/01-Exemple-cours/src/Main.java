interface Document {
    void definirContenu(String texte);
    int obtenirLongueur();
}

class DocumentHtml implements Document {
    private String contenu = "";
    public void definirContenu(String texte) { contenu = texte; }
    public int obtenirLongueur() { return contenu.length(); }
}

class MoteurPdf {
    private String texte = "";
    public void injecterTexte(String texte) { this.texte = texte; }
    public int compterCaracteres() { return texte.length(); }
}

class AdaptateurPdf implements Document {
    private final MoteurPdf moteur;
    public AdaptateurPdf(MoteurPdf moteur) { this.moteur = moteur; }
    public void definirContenu(String texte) { moteur.injecterTexte(texte); }
    public int obtenirLongueur() { return moteur.compterCaracteres(); }
}

class ServeurWeb {
    public void publier(Document doc, String contenu) {
        doc.definirContenu(contenu);
        System.out.println("Document publié (" + doc.obtenirLongueur() + " caractères).");
    }
}

public class Main {
    public static void main(String[] args) {
        ServeurWeb serveur = new ServeurWeb();
        Document html = new DocumentHtml();
        Document pdf = new AdaptateurPdf(new MoteurPdf());
        serveur.publier(html, "Page d'accueil INF461");
        serveur.publier(pdf, "Rapport de conception logicielle");
    }
}
