
public class Client{
    public static void main(String[] args){
        IProduitFactory produitFactory1 = new produitFactory1();
        IProduitFactory produitFactory2 = new produitFactory2();

        ProduitA produitA = null;
        ProduitB produitB = null;

        System.out.println("utilisation de la premiere fabrique");
        produitA = produitFactory1.getproduitA();
        produitB = produitFactory1.getproduitB();
        produitA.methodeA();
        produitB.methodeB();

        System.out.println("utilisation de la seconde fabrique");
        produitA = produitFactory2.getproduitA();
        produitB = produitFactory2.getproduitB();
        produitA.methodeA();
        produitB.methodeB();
    }
}