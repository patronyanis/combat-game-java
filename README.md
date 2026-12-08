# ⚔️ Java OOP Turn-Based Combat Game

A console-based, turn-based combat game built in **Java** to demonstrate core **Object-Oriented Programming (OOP)** principles including inheritance, abstraction, encapsulation, and polymorphism.

---

## 🎮 Game Overview

Three players are selected from a roster of four distinct character classes to battle in a free-for-all arena until only one survivor remains. On each turn, a player selects an active opponent and chooses between a standard attack or their class-specific special ability.

---

## 🛡️ Character Classes

| Class | Base HP | Base Damage | Special Ability |
| :--- | :---: | :---: | :--- |
| **Chevalier** (Knight) | 150 | 18 | **Coup Sacré (Sacred Strike):** Deals `25` fixed damage to the target. |
| **Guerrier** (Warrior) | 120 | 20 | **Rage:** Deals double damage (`40` damage) to the target. |
| **Magicien** (Mage) | 100 | 20 | **Bouclier Magique (Magic Shield):** Activates a shield that completely blocks the next incoming attack. |
| **Vampire** | — | — | Drain-based special ability *(extends `Personnage`)*. |

---

## 🏗️ Project Architecture & OOP Concepts

```text
src/
├── Personnage.java   # Abstract base class defining shared attributes and methods
├── Chevalier.java    # Subclass overriding pouvoirSpecial()
├── Guerrier.java     # Subclass overriding pouvoirSpecial()
├── Magicien.java     # Subclass overriding pouvoirSpecial() and subirDegats()
├── Vampire.java      # Subclass extending Personnage
└── Combat.java       # Main game loop, player selection, and turn management
