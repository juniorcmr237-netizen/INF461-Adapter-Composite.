interface Forme {
    double aire();
    double perimetre();
}

class Cercle implements Forme {
    private final double rayon;
    Cercle(double rayon) { this.rayon = rayon; }
    public double aire() { return Math.PI * rayon * rayon; }
    public double perimetre() { return 2 * Math.PI * rayon; }
}

// Classe héritée dont les noms de méthodes sont différents.
class RectangleAncien {
    private final double largeur, hauteur;
    RectangleAncien(double largeur, double hauteur) {
        this.largeur = largeur; this.hauteur = hauteur;
    }
    double surface() { return largeur * hauteur; }
    double contour() { return 2 * (largeur + hauteur); }
}

class AdaptateurRectangle implements Forme {
    private final RectangleAncien rectangle;
    AdaptateurRectangle(RectangleAncien rectangle) { this.rectangle = rectangle; }
    public double aire() { return rectangle.surface(); }
    public double perimetre() { return rectangle.contour(); }
}

public class Main {
    public static void main(String[] args) {
        Forme cercle = new Cercle(3);
        Forme rectangle = new AdaptateurRectangle(new RectangleAncien(4, 5));
        System.out.printf("Cercle : aire=%.2f, périmètre=%.2f%n",
                cercle.aire(), cercle.perimetre());
        System.out.printf("Rectangle : aire=%.2f, périmètre=%.2f%n",
                rectangle.aire(), rectangle.perimetre());
    }
}
