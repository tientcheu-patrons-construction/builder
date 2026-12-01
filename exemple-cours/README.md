# Patron Builder – Exemple du cours

Devoir n°4 – Patrons de construction (INF461)
TIENTCHEU TCHOKOUATOU Emmanuel – 20Q2998

## Principe

Le patron **Builder** est un patron de construction. Il sépare la construction
d'un objet complexe de sa représentation, pour que **le même processus de
construction** puisse produire **des objets différents**.

Dans cet exemple, on construit des pizzas en trois étapes : la pâte, la sauce,
puis la garniture. `MonteurPizzaPiquante` et `MonteurPizzaReine` réalisent ces
étapes chacun à sa façon, et le `Directeur` s'en sert pour fournir à `App` une
pizza piquante et une pizza reine.
