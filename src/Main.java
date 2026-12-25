public class Main {
    public static void main(String[] args) {

        Client c1 = new Client("Amine", "Karim", "amine@gmail.com");
        Client c2 = new Client("Sara", "Ali", "sara@gmail.com");

        System.out.println(c1);
        System.out.println(c2);

        System.out.println("Nombre de clients : " + Client.getCompteurClients());
    }
}