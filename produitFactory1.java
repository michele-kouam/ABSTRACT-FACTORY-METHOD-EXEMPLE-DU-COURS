public class produitFactory1 implements IProduitFactory {
    public ProduitA getproduitA(){
        return new ProduitA1();
    }
     public ProduitB getproduitB(){
        return new ProduitB1();
}
}