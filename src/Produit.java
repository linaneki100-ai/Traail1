public class Produit {
    private int idproduit;
    private String nom;
    private String categories;
    private double prixAchat;
    private double PrixVente;
    private int quantitestock;

    public Produit(int idproduit,String nom,String categories,double prixAchat,double prixVente,int quantitestock){
        this.idproduit = idproduit;
        this.nom= nom;
        this.categories = categories;
        this.prixAchat = prixAchat;
        this.prixAchat = prixVente;
        this.quantitestock = quantitestock; }

    public int getIdproduit() {
        return idproduit;
    }

    public void setIdproduit(int idproduit) {
        this.idproduit = idproduit;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getCategories() {
        return categories;
    }

    public void setCategories(String categories) {
        this.categories = categories;
    }

    public double getPrixAchat() {
        return prixAchat;
    }

    public void setPrixAchat(double prixAchat) {
        this.prixAchat = prixAchat;
    }

    public double getPrixVente() {
        return PrixVente;
    }

    public void setPrixVente(double prixVente) {
        PrixVente = prixVente;
    }

    public int getQuantitestock() {
        return quantitestock;
    }

    public void setQuantitestock(int quantitestock) {
        this.quantitestock = quantitestock;
    }


        }
