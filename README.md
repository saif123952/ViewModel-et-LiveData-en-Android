# Rapport de Laboratoire : Architecture Android MVVM (ViewModel & LiveData)

## 1. Introduction
Ce projet démontre l'utilisation des composants de l'architecture Android Jetpack, spécifiquement le **ViewModel** et le **LiveData**. L'objectif est de créer une application de compteur robuste qui survit aux changements de configuration (comme la rotation de l'écran).

## 2. Problématique
Dans une activité Android classique, les variables d'instance sont perdues lors de la destruction/recréation de l'activité (par exemple, lors d'un basculement entre le mode portrait et paysage). L'utilisation de `onSaveInstanceState` est limitée aux petits volumes de données et ne gère pas la logique asynchrone.

## 3. Solution Implémentée
L'application suit le modèle **MVVM** (Model-View-ViewModel) :
- **Vue (MainActivity)** : Responsable uniquement de l'affichage et de la capture des interactions utilisateur.
- **ViewModel (ScoreProcessor)** : Gère la logique métier et conserve l'état des données.
- **LiveData** : Permet à la Vue de s'abonner aux changements de données de manière réactive et sécurisée vis-à-vis du cycle de vie.

### Fonctionnalités :
- Incrémentation du compteur.
- Décrémentation du compteur.
- Réinitialisation complète.
- Persistance des données lors de la rotation de l'écran.

## 4. Démonstration
Voici un aperçu du fonctionnement de l'application :
<img width="358" height="768" alt="image" src="https://github.com/user-attachments/assets/866f8e3b-9f81-4ca1-a20d-dc1689dd039b" />
<img width="1107" height="458" alt="image" src="https://github.com/user-attachments/assets/17aa7379-10c6-4d66-94f8-4a27c0ddd75d" />



## 5. Conclusion
L'intégration du ViewModel et du LiveData permet de séparer proprement la logique de l'interface graphique. Cela rend le code plus testable, plus propre et évite les fuites de mémoire.

---
**Développé par :** [Votre Nom]
**Cours :** Développement Mobile
**Date :** 2024
