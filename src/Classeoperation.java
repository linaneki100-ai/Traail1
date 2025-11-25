

import java.time.LocalDateTime;
    public class Classeoperation {
        private TypeOperation type;
        private String medicamentCode;
        private int quantite;
        private LocalDateTime date;

        public Class Classeoperation(TypeOperation type, String medicamentCode, int quantite) {
            this.type = type;
            this.medicamentCode = medicamentCode;
            this.quantite = quantite;
            this.date = LocalDateTime.now();}
        @Override
        public String toString() {
            return type + " | Médicament : " + medicamentCode + " | Qte : " + quantite + " | " + date;
        }
    }




