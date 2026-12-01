# Patron Builder

Devoir n°4 – Patrons de construction (INF461)
TIENTCHEU TCHOKOUATOU Emmanuel – 20Q2998

## Principe

Le patron Builder sépare la construction d'un objet complexe de sa
représentation : le même processus de construction permet d'obtenir des
objets différents. La classe abstraite `MonteurPizza` déclare une méthode pour
chaque étape de construction (`monterPate()`, `monterSauce()`,
`monterGarniture()`) et fixe l'ordre de ces étapes dans `getPizza()`. Chaque
monteur concret (`MonteurPizzaPiquante`, `MonteurPizzaReine`) implémente les
étapes à sa façon pour produire une `Pizza` différente. Le `Directeur` choisit
le monteur et pilote la construction, de sorte que le client (`App`) obtient
une pizza prête sans connaître les détails de sa fabrication.

## Contenu du dépôt

| Dossier | Description |
|---|---|
| `exemple-cours/` | Exemple vu en cours : construction d'une pizza piquante et d'une pizza reine |
| `exemple-modifie/` | Exemple modifié : construction de sujets d'examen (contrôle continu, session normale, rattrapage) |

## Rôle des classes (exemple du cours)

| Classe | Rôle dans le patron |
|---|---|
| `Pizza` | Produit construit (pâte, sauce, garniture) |
| `MonteurPizza` | Monteur abstrait : déclare les étapes et les enchaîne dans `getPizza()` |
| `MonteurPizzaPiquante` | Monteur concret : pâte feuilletée, sauce piquante, pepperoni et salami |
| `MonteurPizzaReine` | Monteur concret : pâte croisée, sauce douce, jambon et champignons |
| `Directeur` | Choisit le monteur et lance la construction |
| `App` | Client : demande les pizzas au `Directeur` et les affiche |

## Modification apportée

- Nouveau thème : le produit est un `SujetExamen` (en-tête, consignes,
  exercices, barème)
- Monteur abstrait `MonteurSujet` et trois monteurs concrets :
  `MonteurSujetCC`, `MonteurSujetNormale` et `MonteurSujetRattrapage`
- Le `Directeur` ne crée plus les monteurs : il **reçoit** le monteur par son
  constructeur ou par `setMonteur()`, et sa méthode `construireSujet()` renvoie
  le sujet construit
- Le `Client` crée chaque monteur directement dans l'appel
  (`new Directeur(new MonteurSujetCC())`)

Dans l'exemple du cours, le `Directeur` fait lui-même `new MonteurPizzaReine()` :
il est fortement couplé à chaque monteur concret, et ajouter une nouvelle pizza
oblige à le modifier. En lui passant le monteur, le `Directeur` ne dépend plus
que de la classe abstraite `MonteurSujet` : ajouter un nouveau type de sujet
(comme `MonteurSujetRattrapage`) demande seulement une nouvelle classe, sans
toucher au `Directeur`.
