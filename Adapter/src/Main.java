interface Exporteur {
    void exporter(String contenu);
}

// Classe existante : son interface ne correspond pas à Exporteur.
class MoteurPdf {
    public void genererDocument(String contenu) {
        System.out.println("PDF généré : " + contenu);
    }
}

// Adaptateur : rend MoteurPdf compatible avec le contrat attendu.
class AdaptateurPdf implements Exporteur {
    private final MoteurPdf moteur;

    public AdaptateurPdf(MoteurPdf moteur) {
        this.moteur = moteur;
    }

    @Override
    public void exporter(String contenu) {
        moteur.genererDocument(contenu);
    }
}

public class Main {
    public static void main(String[] args) {
        Exporteur exporteur = new AdaptateurPdf(new MoteurPdf());
        exporteur.exporter("Rapport INF461");
    }
}
