# Atelier PGN Implementation Plan
> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development or superpowers:executing-plans.

**Goal:** Coller et retravailler une partie sans perdre la précédente, régler la tolérance et couper facilement le son.
**Architecture:** Analyse SAN et suivi de la ligne pure Java ; l'activité gère un point de reprise et l'UI. La tolérance étend le plafond dans CapPolicy, avec garde-fou inchangé.
**Tech stack:** Java Android, Stockfish UCI.
**Spec:** docs/superpowers/specs/2026-12-19-atelier-pgn.md

- [x] Tester lecture SAN, import invalide, position initiale FEN, sortie de ligne et coup PGN original.
- [x] Tester marge bornée, zéro et sans limite ; intégrer les deux réglages simples.
- [x] Intégrer relecture, reprise contre la partie modèle et bouton Son.
- [ ] Vérifier JVM, APK puis retour Samsung.
