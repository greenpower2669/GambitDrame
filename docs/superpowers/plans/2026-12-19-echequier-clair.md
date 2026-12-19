# Échiquier clair Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development or superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Livrer un essai Android distinct de la version 0.4.8.
**Architecture:** Politique Java pure sur candidats Stockfish et variantes, reliée au pont existant. Une vue Canvas plus lisible représente le plafond ; le journal garde les variantes validées à l'application de chaque coup.
**Tech Stack:** Java, Android Canvas/SharedPreferences, Stockfish UCI.
**Spec:** docs/superpowers/specs/2026-12-19-echequier-clair.md

- [x] Tester (rouge, puis vert) limite, absence de limite, cadeau détecté, absence de variante et sacrifice étayé dans CapPolicyTest.
- [x] Relier CapPolicy à StockfishBridge ; garder toute sélection et le journal liés à la position et à la révision déjà contrôlées dans MainActivity.
- [x] Remplacer les trois poignées visibles par le plafond ; dessin contrasté du plateau et pièces, réglage accessible et journal après la partie.
- [x] Vérifier les suites JVM, compiler Android si SDK disponible et distinguer l'essai visuel du test réel sur Samsung.
