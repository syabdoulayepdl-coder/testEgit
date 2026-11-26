import java.util.ArrayList;
import java.util.Scanner;

public class Main {

private static Scanner clavier = new Scanner(System.in);

public static void main(String[] args) {

// LISTE DES CONTINENTS (structure de depart, vide au lancement)
ArrayList<Continent> lesContinents = new ArrayList<Continent>();

int choix;

do {
System.out.println("\n MENU PRINCIPAL");
System.out.println("1 - Afficher tous les continents");
System.out.println("2 - Ajouter un continent");
System.out.println("3 - Ajouter un pays");
System.out.println("4 - Ajouter une ville");
System.out.println("5 - Rechercher un pays");
System.out.println("6 - Rechercher une ville");
System.out.println("0 - Quitter");
System.out.print("Votre choix : ");
choix = clavier.nextInt();
clavier.nextLine();

switch (choix) {

case 1:
// AFFICHAGE DE TOUS LES CONTINENTS (avec leurs pays et villes dedans)
for (Continent unContinent : lesContinents) {
System.out.println(unContinent.toString());
}
break;

case 2:
// AJOUT D'UN CONTINENT
System.out.print("Nom du continent : ");
String nomContinent = clavier.nextLine();

Continent unContinent = new Continent(nomContinent);
lesContinents.add(unContinent);

System.out.println("Continent ajoute !");
break;

case 3:
// AJOUT D'UN PAYS DANS UN CONTINENT DEJA CREE
System.out.print("Nom du continent : ");
String nomContinentPays = clavier.nextLine();

// on cherche le continent dans la liste, meme logique que rechercherVille
Continent continentChoisi = null;
for (Continent c : lesContinents) {
if (c.getNom().equals(nomContinentPays)) {
continentChoisi = c;
}
}

if (continentChoisi != null) {
System.out.print("Nom du pays : ");
String nomPays = clavier.nextLine();
System.out.print("Langue du pays : ");
String languePays = clavier.nextLine();
System.out.print("Monnaie du pays : ");
String monnaiePays = clavier.nextLine();

Pays unPays = new Pays(nomPays, languePays, monnaiePays);
continentChoisi.ajouteUnPays(unPays);

System.out.println("Pays ajoute !");
} else {
System.out.println("Continent introuvable !");
}
break;

case 4:
// AJOUT D'UNE VILLE DANS UN PAYS D'UN CONTINENT
System.out.print("Nom du continent : ");
String nomContinentVille = clavier.nextLine();

Continent continentPourVille = null;
for (Continent c : lesContinents) {
if (c.getNom().equals(nomContinentVille)) {
continentPourVille = c;
}
}

if (continentPourVille != null) {

System.out.print("Nom du pays : ");
String nomPaysVille = clavier.nextLine();
Pays paysChoisi = continentPourVille.rechercherPays(nomPaysVille);

if (paysChoisi != null) {
System.out.print("Nom de la ville : ");
String nomVille = clavier.nextLine();
System.out.print("Nombre d'habitants : ");
int habitants = clavier.nextInt();
clavier.nextLine();
System.out.print("Superficie : ");
double superficie = clavier.nextDouble();
clavier.nextLine();

// meme methode que celle deja ecrite dans Pays.java
paysChoisi.ajouteUnVille(nomVille, habitants, superficie);

System.out.println("Ville ajoutee !");
} else {
System.out.println("Pays introuvable !");
}
} else {
System.out.println("Continent introuvable !");
}
break;

case 5:
// RECHERCHE D'UN PAYS DANS UN CONTINENT
System.out.print("Nom du continent : ");
String contRecherche = clavier.nextLine();

Continent contPourRecherche = null;
for (Continent c : lesContinents) {
if (c.getNom().equals(contRecherche)) {
contPourRecherche = c;
}
}

if (contPourRecherche != null) {
System.out.print("Nom du pays a rechercher : ");
String nomPaysRecherche = clavier.nextLine();
Pays paysTrouve = contPourRecherche.rechercherPays(nomPaysRecherche);

if (paysTrouve != null) {
System.out.println("Pays trouve :\n" + paysTrouve.toString());
} else {
System.out.println("Pays introuvable !");
}
} else {
System.out.println("Continent introuvable !");
}
break;

case 6:
// RECHERCHE D'UNE VILLE DANS UN PAYS D'UN CONTINENT
System.out.print("Nom du continent : ");
String contPourVilleRecherche = clavier.nextLine();

Continent contVilleRecherche = null;
for (Continent c : lesContinents) {
if (c.getNom().equals(contPourVilleRecherche)) {
contVilleRecherche = c;
}
}

if (contVilleRecherche != null) {

System.out.print("Nom du pays : ");
String nomPaysPourVille = clavier.nextLine();
Pays paysPourVille = contVilleRecherche.rechercherPays(nomPaysPourVille);

if (paysPourVille != null) {
System.out.print("Nom de la ville a rechercher : ");
String nomVilleRecherche = clavier.nextLine();
// meme methode que celle deja ecrite dans Pays.java
Ville villeTrouvee = paysPourVille.rechercherVille(nomVilleRecherche);

if (villeTrouvee != null) {
System.out.println("Ville trouvee :" + villeTrouvee.toString());
} else {
System.out.println("Ville introuvable !");
}
} else {
System.out.println("Pays introuvable !");
}
} else {
System.out.println("Continent introuvable !");
}
break;

case 0:
System.out.println("fin ");
break;

default:
System.out.println("erreur ");
break;
}

} while (choix != 0);

}
}