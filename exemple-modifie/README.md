# Patron Builder – Exemple modifié

Devoir n°4 – Patrons de construction (INF461)
TIENTCHEU TCHOKOUATOU Emmanuel – 20Q2998

## Idée

On applique le patron **Builder** à la préparation de **sujets d'examen**. Un
sujet se construit toujours en quatre étapes : l'en-tête, les consignes, les
exercices et le barème. Chaque monteur concret (`MonteurSujetCC`,
`MonteurSujetNormale`, `MonteurSujetRattrapage`) remplit ces étapes à sa façon
(durée, documents autorisés, nombre d'exercices…).

## Modification : on passe le monteur au Directeur

Dans l'exemple du cours, le `Directeur` crée lui-même ses monteurs
(`new MonteurPizzaReine()`). Il est donc **fortement couplé** à chaque monteur
concret : pour ajouter une nouvelle pizza, il faut modifier le `Directeur`.

Ici, le `Directeur` **reçoit** le monteur, par son constructeur ou par
`setMonteur()`. Il ne connaît que la classe abstraite `MonteurSujet` :

```java
Directeur directeur = new Directeur(new MonteurSujetCC());
SujetExamen sujetCC = directeur.construireSujet();

directeur.setMonteur(new MonteurSujetRattrapage());
SujetExamen sujetRattrapage = directeur.construireSujet();
```

Ajouter un nouveau type de sujet (comme `MonteurSujetRattrapage`) demande
seulement une nouvelle classe : le `Directeur` ne change pas.

Le monteur est créé directement dans l'appel, sans être gardé par le `Client` :
le `Directeur` en est le seul propriétaire, d'où la composition entre
`Directeur` et `MonteurSujet` dans le diagramme.
