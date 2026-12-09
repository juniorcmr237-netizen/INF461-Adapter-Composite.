import java.util.Arrays;
import java.util.List;

interface SourceDonnees {
    List<String> lireLignes();
}

class SourceNative implements SourceDonnees {
    public List<String> lireLignes() {
        return List.of("Amina;12000", "Paul;9500");
    }
}

class LecteurCsvLegacy {
    public void ouvrirFichier() {
        System.out.println("Ouverture du fichier CSV historique.");
    }
    public String[] lireEnregistrements() {
        return new String[] {"Amina;12000", "Paul;9500"};
    }
}

class AdaptateurCsv implements SourceDonnees {
    private final LecteurCsvLegacy lecteur;
    AdaptateurCsv(LecteurCsvLegacy lecteur) { this.lecteur = lecteur; }
    public List<String> lireLignes() {
        lecteur.ouvrirFichier();
        return Arrays.asList(lecteur.lireEnregistrements());
    }
}

class ApplicationComptable {
    public void importer(SourceDonnees source) {
        for (String ligne : source.lireLignes()) {
            System.out.println("Ligne importée : " + ligne);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        ApplicationComptable app = new ApplicationComptable();
        app.importer(new SourceNative());
        app.importer(new AdaptateurCsv(new LecteurCsvLegacy()));
    }
}
