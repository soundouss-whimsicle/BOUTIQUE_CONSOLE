# Note de conception : Boutique en ligne (Sujet 6)

## Description
Application console qui gère le catalogue d'une boutique (produits alimentaires, électroniques et vêtements), des clients, des paniers et des commandes.

## Lancer le projet
Ouvrir le dossier dans IntelliJ IDEA, puis exécuter `app.Main` (démonstration) ou `app.TestsManuels` (tests).

## Responsabilités des classes
| Classe | Responsabilité |
|---|---|
| Produit | Représenter un produit et garantir la validité de son état. |
| ProduitAlimentaire | Appliquer la remise liée à la péremption. |
| ProduitElectronique | Appliquer la majoration liée à la garantie. |
| Vetement | Appliquer la remise des soldes. |
| Taxable | Décrire la capacité d'être soumis à la TVA. |
| Imprimable | Décrire la capacité d'être imprimé. |
| Boutique | Gérer le catalogue et les clients inscrits. |
| Client | Représenter un client identifié par son e-mail. |
| LignePanier | Associer un produit à une quantité. |
| Panier | Gérer les lignes d'un achat en cours. |
| Commande | Conserver le contenu d'un panier validé pour un client. |
| Main | Démontrer le fonctionnement de l'application. |

## Trois décisions
1. `Produit` est abstraite : un produit « tout court » n'existe pas, et chaque type a sa propre règle de prix.
2. Le catalogue est une `HashMap` indexée par la référence : l'accès est direct et la référence reste unique.
3. `Commande` copie le panier : vider ou modifier le panier ensuite ne change pas les lignes commandées.

## Limites connues
- Les données sont perdues à la fermeture du programme (pas de fichier ni de base de données).
- Les montants sont des `double`, avec les imprécisions que cela implique.
- Le total d'une commande dépend des prix actuels : changer le prix d'un produit modifie le total d'une ancienne commande.
- La validation d’une commande se trouve dans `Main.validerPanier` ; elle serait mieux placée dans le package `service`.
- Le stock n'est déduit qu'à la validation, il n'est pas réservé à l'ajout au panier.
- Les tests sont manuels (sans JUnit).

## Tableau de couverture
| Exigence | Classe et méthode |
|---|---|
| Encapsulation et validation | `Produit.setPrix`, `Client.setEmail` |
| Constructeurs, `this(...)`, copie | constructeurs de `Produit`, `Panier(Panier)`, `Commande(Commande)` |
| `static`, `static final` | `Produit.getNbProduit`, `Produit.STOCK_MINIMAL` |
| Héritage, classe abstraite | `Produit` et ses trois classes filles |
| Polymorphisme | `LignePanier.getSousTotal` |
| `instanceof` et downcast | `Main.main`, `Boutique.supprimerPerimes` |
| Interfaces | `Taxable`, `Imprimable` |
| Exceptions vérifiées | `StockInsuffisantException`, `ProduitIntrouvableException` |
| Exception non vérifiée | `QuantiteInvalideException` |
| `finally`, multi-catch | `Main.validerPanier` |
| `ArrayList` | `Panier`, liste des paniers dans `Main` |
| `HashMap`, `HashSet` | `Boutique` |
| `equals`, `hashCode` | `Produit`, `Client` |
| `Comparable`, `Comparator` | `Produit.compareTo`, `ParNom`, `ParPrixPuisNom` |
| `Iterator` | `Boutique.supprimerPerimes` |
| Packages | `modele`, `exception`, `service`, `app` |
| Visibilité de paquetage | `LignePanier.setQuantite` |
| Tests (12 au minimum) | `TestsManuels` |
| UML | `docs/diagramme_uml.pdf` |
