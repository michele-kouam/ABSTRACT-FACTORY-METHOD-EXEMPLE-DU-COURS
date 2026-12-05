public class produitFactory2 implements IProduitFactory {
    public ProduitA getproduitA(){
        return new ProduitA2();
    }
     public ProduitB getproduitB(){
        return new ProduitB2();
}
}
