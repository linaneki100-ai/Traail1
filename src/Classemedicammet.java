
public class Classemedicamment {
        private String code;
        private String nom;
        private double prix;
        private int stock;

        public Classemedicamment(String code, String nom, double prix, int stock) {
            this.code = code;
            this.nom = nom;
            this.prix = prix;
            this.stock = stock;
        }

        public String getCode() { return code; }
        public String getNom() { return nom; }
        public double getPrix() { return prix; }
        public int getStock() { return stock; }

        public void setPrix(double prix) { this.prix = prix; }
        public void setStock(int stock) { this.stock = stock; }

        @Override
        public String toString() {
            return "Medicament { code='" + code + "', nom='" + nom + "', prix=" + prix + " CDF, stock=" + stock + " }";
        }
    }

}
