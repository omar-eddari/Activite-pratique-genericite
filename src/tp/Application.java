package tp;

import java.util.List;
import java.util.Scanner;

public class Application {
    public static void main(String[] args) {
        MetierProduitImpl metier = new MetierProduitImpl();

        // sample data
        metier.add(new Produit(1L, "Ordinateur", "Dell", 1200.0, "Portable 15\"", 5));
        metier.add(new Produit(2L, "Téléphone", "Samsung", 700.0, "Android 12", 12));

        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("----- Menu -----");
            System.out.println("1. Afficher la liste des produits.");
            System.out.println("2. Rechercher un produit par son id.");
            System.out.println("3. Ajouter un nouveau produit dans la liste.");
            System.out.println("4. Supprimer un produit par id.");
            System.out.println("5. Quitter ce programme.");
            System.out.print("Votre choix: ");

            String choix = sc.nextLine().trim();
            System.out.println();
            switch (choix) {
                case "1":
                    List<Produit> produits = metier.getAll();
                    if (produits.isEmpty()) System.out.println("Aucun produit disponible.");
                    else produits.forEach(System.out::println);
                    break;
                case "2":
                    try {
                        System.out.print("Entrez l'id: ");
                        long id = Long.parseLong(sc.nextLine());
                        Produit p = metier.findById(id);
                        if (p == null) System.out.println("Produit introuvable.");
                        else System.out.println(p);
                    } catch (NumberFormatException e) {
                        System.out.println("Id invalide.");
                    }
                    break;
                case "3":
                    try {
                        System.out.print("Id: ");
                        long nid = Long.parseLong(sc.nextLine());
                        System.out.print("Nom: ");
                        String nom = sc.nextLine();
                        System.out.print("Marque: ");
                        String marque = sc.nextLine();
                        System.out.print("Prix: ");
                        double prix = Double.parseDouble(sc.nextLine());
                        System.out.print("Description: ");
                        String desc = sc.nextLine();
                        System.out.print("Nombre en stock: ");
                        int stock = Integer.parseInt(sc.nextLine());

                        metier.add(new Produit(nid, nom, marque, prix, desc, stock));
                        System.out.println("Produit ajouté avec succès.");
                    } catch (NumberFormatException e) {
                        System.out.println("Entrée invalide. Le produit n'a pas été ajouté.");
                    }
                    break;
                case "4":
                    try {
                        System.out.print("Entrez l'id à supprimer: ");
                        long did = Long.parseLong(sc.nextLine());
                        Produit toDelete = metier.findById(did);
                        if (toDelete == null) System.out.println("Produit introuvable.");
                        else {
                            metier.delete(did);
                            System.out.println("Produit supprimé.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Id invalide.");
                    }
                    break;
                case "5":
                    System.out.println("Au revoir !");
                    sc.close();
                    return;
                default:
                    System.out.println("Choix invalide. Veuillez choisir entre 1 et 5.");
            }
            System.out.println();
        }
    }
}