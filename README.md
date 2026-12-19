# Fiches techniques · moteur de calcul en Java

Application en console qui calcule le coût matière d'une fiche technique de cuisine, son coût par portion, ses allergènes et son prix de vente conseillé. Les prix viennent d'une mercuriale : quand un prix change, toutes les fiches sont recalculées.

## Lancer l'application

Prérequis : Java 25 et Maven.

```
mvn compile exec:java -Dexec.mainClass=fr.tonprenom.fiches.Application
```

Ou dans IntelliJ : clic droit sur `Application.java`, puis **Run**.

## Lancer les tests

```
mvn test
```

## Capture

![Menu en console](images/menu.png)

## Ce que j'ai appris

- Les classes, les objets, l'encapsulation (prix jamais négatif).
- Les `record` et les `enum` (unités, catégories, 14 allergènes).
- Les collections : `List`, `Set` (allergènes sans doublon), `Map` (la mercuriale).
- Les exceptions : aucune saisie ne fait planter le programme.
- Les tests JUnit.