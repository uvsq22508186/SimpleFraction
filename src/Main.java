

public class Main {
    public static void main(String[] args) {
        System.out.println("Mon programme Fraction démarre !");
        
        // Crée une instance de Fraction et teste toString()
        Fraction maFraction = new Fraction();
        System.out.println(maFraction.toString());
        
        // Version courte : println appelle automatiquement toString()
        System.out.println(maFraction);
    }
}



// public class Main {
//     public static void main(String[] args) {
//         System.out.println("demarrage!");
//     }
// }