# GambitDrame — tâches ouvertes, 19/10/2026

## Réalisé et vérifié sur branche `proposal/stockfish-multipv-human-training-v1`
- [x] Lecture FabCopilot + cinq mémoires + deux spécifications, audit Java/Gradle/workflow, identification des deux échecs initiaux.
- [x] Correction SDK : binaire sdkmanager par chemin absolu, suppression de la dépendance obsolète `android-actions/setup-android`.
- [x] `ChessGame.java` moteur Java sans Android pour coups légaux, règles spéciales, mat/pat, nulles simplifiées.
- [x] `MainActivity.java` plateau tactile, entrée UCI, annuler, historique, persistence locale, import et export FEN, lancement Gambit de dame.
- [x] Bot de démonstration aléatoire avec coups légaux, explicitement non calibré et distingué des profils humains réels.
- [x] Icône cavalier vectorielle + marges système Android 16.
- [x] 18 assertions Java dont perft(2)=400 et perft(3)=8902.
- [x] CI run 4 `success`, `BUILD SUCCESSFUL`, APK directe v0.2.1 sur https://github.com/greenpower2669/GambitDrame/releases/tag/gd-test-5 ; SHA256 dans debughistorical.
- [x] Cohérence du registre et des quatre mémoires mise à jour dans le même cycle de commits.
- [ ] Test d'installation/lancement sur Samsung SM-A576B Android 16 : dépend du test réel de Fab (non revendiqué).

## Missions utilisateur encore ouvertes — ne pas effacer GD-001 à GD-005
- [ ] GD-001 : audit approfondi des règles FIDE (répétitions, compte 75 coups, bugs positions spécifiques), perft Kiwipete, annulation et sauvegarde sur appareil, PGN et navigation dans l'historique, accessibilité virtuelle TalkBack de chaque case.
- [ ] GD-002 : Stockfish UCI à part de l'adversaire, jauge CP, WDL distinctes, MultiPV, analyse des coups et reproductibilité CPU/mémoire/température, licences GPL de distribution.
- [ ] GD-003 : obtenir et filtrer cohortes Lichess par cadence, classement non provisoire stable, >=1000 parties/joueur, jusqu'à 100 dernières parties, validation cotes historiques, couverture des niveaux 400/500 (plancher officiel 400 confirmé, volume des cohortes non quantifié).
- [ ] GD-003 : implémenter distributions de coups humains (tirage hiérarchique joueur/coup), continuité de style, politique de repli non-Stockfish et tests de parties complètes avec incertitude.
- [ ] GD-004 : menus d'ouvertures extensibles, variantes, répétitions espacées, exercices, explication d'erreurs.
- [ ] GD-005 : retours d'essai physique, build AAB seulement si publication Play demandée, contrôles accessibilité et confidentialité.

## Décisions et limites de la recherche
- Archives officielles Lichess standard (CC0) : lot de septembre 2026 ~29,2 Go compressés, volume inadapté à une ingestion aveugle dans l'APK ou par GitHub Actions. Préférer corpus prétraité hors ligne, cohorte limitée et cache local. Source : https://database.lichess.org/
- Code Lichess officiel : le classement minimum est **400** (`Glicko.minRating`), avec plafond 4000 ; au plancher, les différences de niveau inférieur sont censurées. Cela ne prouve pas l'existence de cohortes éligibles avec 1000 parties. Source : https://github.com/lichess-org/lila/blob/master/modules/rating/src/main/Glicko.scala
- Export utilisateur API possible en principe, avec filtres cadence et nombre maximal de parties ; les 400/500 à 1000 parties classées n'ont PAS été quantifiés. Docs et retours : https://lichess.org/api#operation/apiGamesUser
- Stockfish en GPLv3 : licence et code source correspondant obligatoires en cas de distribution du binaire. Ne pas embarquer sans vérifier le modèle de liaison/déploiement. Source : https://github.com/official-stockfish/Stockfish
- Aucun profil Lichess, aucun Stockfish et aucun classement 400–900 opérationnels aujourd'hui.

## Suite de travail
Tester la v0.2.1 sur Samsung, puis construire le corpus humain mesuré et le moteur d'échantillonnage ; le champ « niveaux » reste désactivé tant que leur force n'est pas prouvée. Ne pas merger `main`.

## CI
Les commits purement Markdown n'ont pas besoin de recompiler Android ; workflow désormais configuré pour ignorer les changements `*.md` seuls.

## Intervention v0.3.0 — corrections demandées par Fab
- [x] Ajouter algorithme de coups humains probabiliste distinct de Stockfish + Lichess ouverture (<1000 sans garantie de cohorte) + repli local + cible 400–900/style.
- [x] Ajouter pont Stockfish 18 UCI MultiPV3, WDL et centipions + source GPL3 et compilation NDK ARM64 (non vérifié jusqu'au CI).
- [x] Interface : sélecteurs réellement activés, analyse adaptée à l'orientation, logs de provenance humain, Internet optionnel.
- [x] Tests JVM de la politique et de la légalité intégrés au workflow.
- [x] CI #6 réussie : 18 tests de règles + 130 tirages de politique humains (e4=61 d4=39), Stockfish 18 ARM64 avec GPLv3 présent dans APK, Release directe `gd-test-6`, SHA256 consigné dans debughistorical.
- [ ] Installer sur SM-A576B Android 16 et confirmer qu'un vrai processus UCI Stockfish répond `uciok`, `readyok` et `info ... multipv ... wdl` ; vérifier chauffe et consommation.
- [ ] Cohortes Lichess vérifiées >= 1000 parties/joueur, niveaux 400 et 500, statistiques par cadence et cotes historiques ; niveaux cibles actuels NON calibrés.
- [ ] WDL sous forme de jauge graphique, vraie navigation MultiPV et analyse des coups précédents ; ce lot donne uniquement un panneau texte et 3 variantes.
- [ ] Vérification juridique de l'assemblage MIT+GPL/obligation de fournir sources et notes app.

## Statut réel du transfert 0.3.0
- CI et .apk **produites et vérifiées** par GitHub, sans ZIP pour Fab.
- À valider sur Samsung : ouverture de l'APK 79,8 Mo, première analyse Stockfish multiPV/WDL, téléchargement Lichess (si connecté), coups du bot et reprise.
- Les préréglages 400–900 demeurent expérimentaux, non étalonnés. Pas de fusion `main`.

## Mission GD-007 — jauge et télécommande de relecture
- [x] Coder colonne verticale noir haut/blanc bas de 44dp à gauche intégrée au canvas du plateau ; interpolation centipions/mat, indicateur accessible.
- [x] Coder boutons début/précédent/play-pause/suivant/fin, lecture auto ~900ms par coup, sortie relecture explicite, sans modifier l'historique sauvegardé.
- [x] Sécuriser bot contre navigation, intégrer affichage FEN historique et synchronisation d'analyse UCI avec tag FEN + barrière isready.
- [x] Ajouter tests JVM `ReviewTest` (curseur, évaluation) et vérifications dans le workflow.
- [x] Build 0.3.1 / workflow #7 réussi, 18+130+21 tests, Stockfish ARM64+GPL vérifiés dans l'APK et .apk directe `gd-test-7` publiée; lien et SHA256 dans debughistorical.
- [ ] Vérifier sur Samsung SM-A576B : jauge noire/blanche visible à gauche même en portrait, largeur, tactile case a..h, navigation, autoplay, reprise, et scores qui ne se mélangent pas en recul/avance rapides.

## Mission GD-008 accessibilité sonore et Piper
- [x] Traduction coups/positions en phrases françaises testables, annonce échec, prise, promotion, roque, case touchée, coup illégal.
- [x] Sons sélection/coup/prise/échec/erreur/relecture, switch son/voix indépendants et persistants.
- [x] Boutons Décrire la position/Lire l'échiquier/Coups possibles/Répéter/Écouter Stockfish, contrôle du débit et des profils voix Jessica/Pierre.
- [x] Code d'intégration Piper Sherpa VITS UPMC local (+ secours Android TTS) et CI prépare les modèles par SHA256.
- [x] CI #12 réussi et APK `0.3.2` directe publiée `gd-test-12`; ONNX Piper, Sherpa ARM64 et Stockfish dans APK, licences incluses, 15 tests de narration + autres tests réussis ; lien/empreinte dans debughistorical.
- [ ] Tester sur Samsung Android 16 sid 0 Jessica et sid 1 Pierre, audioTrack startup/warmup, latence, priorité audio, talkback et annonce de pions/gauche droite + mode voix désactivé.
- [ ] Améliorer l'accessibilité TalkBack des 64 cases (canvas actuel a une seule description globale) et gérer le contrôle de jeu par voix si validé plus tard.

- [ ] Urgent : vérifier sur Samsung SM-A576B Jessica sid0 / Pierre sid1, voix parlante par défaut, bascule ON/OFF, vitesse, boutons d'écoute, relecture, premier warmup muet.
- [ ] Mesurer espace mémoire de l'APK 176,6 Mo + assets extraits, vérifier TalkBack ne double pas la parole, CPU Piper/Stockfish ne chauffe pas excessivement.
- [ ] Retours utilisateur sur prononciation des colonnes A-H (étiquettes phonétiques) et éventuel ajout commandes vocales d'échecs, sans confusion sur les niveaux Elo 400–900.

## GD-009 livrable 0.4.0
- [x] Voix Piper warmup muet réel, file phrases non interruptives, délai de fin configurable et fallback Android seulement si échec Piper.
- [x] Stockfish full MultiPV et précision relative gaussienne cible 0..100 sigma 0..30 en mode de jeu distinct de Lichess; tests mathématiques.
- [x] Essais fictifs indépendants de partie, annuler/quitter, analyser chaque étape.
- [x] Flèches Canvas par glissé, toggle et effacement; tests des segments.
- [x] Pièces stylisées ivoire/ébène, minimal et haut contraste avec choix enregistré.
- [x] CI #13 réussie et APK directe gd-test-13 publiée ; tests totaux 18+130+21+15+10+4, binaire Stockfish ARM64+Piper présents ; lien/hash consignés.
- [ ] Audit matériel SM-A576B indispensable : Stockfish MultiPV=N (N coups légaux) peut coûter temps et RAM; jouer des parties complètes, mesurer délais. Vérifier queue Piper et fin de phrases par lecture réelle. Tester essai + annotations sur l'échiquier.
- [ ] Validation Samsung : début/fin véritables phrases, latence, moteur Stockfish recherche tous coups, mémoire, styles, flèches, cases et mode essais.

## GD-010 — Essai v0.4.1 demandé par Fab le 20/10/2026
- [x] Nouveau sélectionneur Stockfish rapide : appliquer chaque coup légal sur copie, évaluer FEN fille UCI à profondeur 1, inverser le signe vers joueur initial, classer les scores 0–100, tirer selon cible sigma.
- [x] Paramètres par défaut à la migration v0.4.1 : Stockfish Noir, cible 80 %, sigma 5 ; mode MultiPV profond optionnel et profondeur réglable, profil Lichess distinct préservé.
- [x] Styles bois : silhouettes demi-pièces en coupe longitudinale au sol et mode relief/perspective, anciens thèmes préservés.
- [x] Flèches semi-transparentes, aperçu durant glisser, désactivation interception ScrollView + échiquier plein écran immersif.
- [x] Tests supplémentaires pure-Java pour la conversion du score enfant et classement meilleur/pire.
- [x] Vérifier CI #22 success et existence APK v0.4.1 directe dans gd-test-22.
- [ ] Essai visuel et tactile du vrai rendu bois/perspective et flèches plein écran sur Samsung SM-A576B Android 16 par Fab.
- [ ] Tester sorties terminales (mat/pat), promotion, coups égaux en CP, analyse sur des positions avec beaucoup de coups, latence, mémoire et absence d'interruption de la voix sur appareil.
- [ ] Réduire consommation si engine Stockfish d'analyse et sélectionneur simultanément posent problème; ne pas cacher les erreurs.
- [ ] Vérifier les obligations GPLv3 de distribution APK; ne pas fusionner main sans aval explicite.

## GD-010 — Validation CI finale, 20/10/2026
- GitHub Actions #22 (39394368345) sur d8aac2e3d21d47b3ac35340f34cf9d9c94b76b63 : completed success ; BUILD SUCCESSFUL in 58s, règles 18 tests, politique humaine 130, précision/orientation Stockfish 15, flèches 4.
- APK directe .apk (pas ZIP), v0.4.1 code 8, dans gd-test-22 : https://github.com/greenpower2669/GambitDrame/releases/download/gd-test-22/GambitDrame-v0.4.1-debug-arm64.apk ; taille 176659809 octets.
- Livrée pour test réel Samsung SM-A576B Android 16. CI ne vérifie pas la qualité de l'affichage 3D, les gestes physiques ni le temps de réponse de Stockfish sur ce téléphone. Pas de merge main.

## GD-011 — 20/10/2026 : Stockfish 0.4.1 peut jouer à 100 % malgré curseur 80 %
- [x] Audit source : curseur sauvegardé et transmis. Ratio 0/100 relatif par position ; l'algorithme du plus proche peut sélectionner 100 même avec cible 80, notamment grands écarts ou scores tous égaux.
- [x] Ajouter diagnostic automatique par coup : mode, profondeur, valeurs cible/sigma (y compris sauvegardées), FEN, CP pour tous coups, pourcentages de classement, valeur gaussienne tirée, résultat réellement joué, raisons ALL_SCORES_EQUAL / BEST_FORCED_BY_NEAREST_SCORE.
- [x] Ajouter GET ERR près de l'échiquier : journal local persistant, lecture, copier tout, partage explicite ; stacktrace en cas d'erreur, erreurs UCI manquantes détaillées.
- [x] Tests de régression prouvant qu'une cible 80 % peut aboutir à un coup classé 100 % ; ne pas modifier le gameplay avant collecte de logs.
- [x] CI v0.4.2 code9 et asset .apk direct vérifiés (run 27). 
- [ ] Tester physiquement sur Samsung Android16 le bouton GET ERR, la journalisation de plusieurs coups et copier le résultat.
- [ ] Faire plusieurs coups noirs avec cible 0 %, 30 %, 80 % et 100 %, copier GET ERR complet et analyser les écarts CP / valeurs relatives / causes, temps de réponse et FEN.
- [ ] Après preuve, revoir mapping cible-vers-force (rang, CP, distribution, seuil de pertes positionnelles), sans prétendre Elo ou précision officielle.

## GD-011 — Livrable v0.4.2 vérifié en CI, 20/10/2026
- GitHub Actions #27 `39415650189` sur commit `4b5b68dc23f4c6c2938ec77c4db4509b8ea5906c`: completed success, BUILD SUCCESSFUL (1m20s). Tests précision 18, règles 18, revue/jauge 21, narrations 15, flèches 4.
- Prérelease `gd-test-27` : APK directe `GambitDrame-v0.4.2-debug-arm64.apk` (176 673 417 octets), lien https://github.com/greenpower2669/GambitDrame/releases/download/gd-test-27/GambitDrame-v0.4.2-debug-arm64.apk ; pas de ZIP à décompresser.
- GET ERR : journal Stockfish local copiable et partageable, scores CP et rangs de tous les candidats, curseurs/modes, score réellement sélectionné, cas `BEST_FORCED_BY_NEAREST_SCORE` et `ALL_SCORES_EQUAL`, traces de l'analyse gauche en profondeur 11 vs choix profondeur 1, erreurs moteur.
- Tests manuels Samsung Android 16 restent requis pour vérifier le moteur UCI et l'ergonomie réelle. Rien fusionné sur main.


## GD-012 — Garde-fou tactique / jauges juxtaposées, 20/10/2026
- [x] Réutiliser le processus UCI de Stockfish de la jauge : profondeur11 terminée puis recherche de tous les coups au niveau12, table hash conservée.
- [x] Implémenter limite de pertes centipions selon précision + regression pure Java sur exemple dame offerte, conserver les sacrifices évalués correctement.
- [x] Case cochable Garde-fou tactique persistée, activée initialement dans le mode rapide, désactivable ; garder mode MultiPV approfondi séparé et mode1 historique.
- [x] Superposition fine dans jauge gauche (prédiction score choisi et meilleur possible), texte explicatif, journal GET ERR pour tous les scores/override.
- [x] Tests JVM, compilation Android et APK directe v0.4.3 vérifiés dans GitHub Actions #37.
- [ ] Faire tester sur Samsung SM-A576B Android16 : temps de réponse à 20–40 coups légaux MultiPV12, réponse vs force, animation jauges et bouton checkbox, légalité coups et absence de mémoire excessive, GET ERR et reprise après pause.
- [ ] Si délais >tolérance réelle ou scores insuffisants, optimiser le plan profond (budgets, cache, recherche ciblée avec preuve), sans fausse prétention de réutilisation d'un simple CP.

## GD-012 — Livraison CI confirmée
- GitHub Actions #37, https://github.com/greenpower2669/GambitDrame/actions/runs/39426144750 : success, commit `faa696ba9e86c52808087e8f3f04a640b4a36c59`.
- Tests confirmés dans le log : `TACTICAL_GUARD_TESTS_OK 8`, `STOCKFISH_PRECISION_TESTS_OK 18`, `CHESS_TESTS_OK 18`, `BOARD_ARROWS_TESTS_OK 4`; `BUILD SUCCESSFUL in 1m 19s`.
- Prérelease `gd-test-37`, APK **directe non ZIP** `GambitDrame-v0.4.3-debug-arm64.apk`, 176684097 octets : https://github.com/greenpower2669/GambitDrame/releases/download/gd-test-37/GambitDrame-v0.4.3-debug-arm64.apk.
- ⚠️ Validation Android 16 physique à faire : UCI pause/reprise, latence MultiPV12, score et bande prédictive, voix, journal GET ERR. CI ≠ preuve de performance réelle sur Samsung. Pas de fusion main.


## GD-013 — Analyse des parties et tendances (20/10/2026)
- [x] Moteur d'étude local à profondeur 9 sur les positions historisées, hors du moteur de sélection de l'adversaire et annulable sur pause ; aucune partie modifiée pendant analyse.
- [x] Mesure indicative par coup basée sur la perte en centipions, moyenne et écart-type séparés Blancs/Noirs, erreurs graves et suivi qualitatif après une erreur ; NE PAS confondre avec Lichess Accuracy ou sigma du curseur.
- [x] Bibliothèque locale limitée d'ouvertures et proportion du début concordant ; sortie du livre non considérée comme erreur.
- [x] Journal local de 40 dernières analyses, détails coup par coup, conservation pendant mises à jour, export/import SAF JSON avec validation des coups, dédoublonnage, graphiques précision par partie.
- [x] Résultat des parties terminées et synthèse de réussite par ouverture (points Blancs, échantillons faibles signalés).
- [x] Tests JVM StudyMetricsTest intégrés CI et version 0.4.4 code 11 ; garde-fou activé par défaut préservé.
- [ ] Vérifier CI GitHub v0.4.4 Android complète et l'existence de l'APK directe ; les tentatives #42/#43 ont échoué à cause de StudyTrendView.drawText avant correctif, corrigé au commit 7dcb94c.
- [ ] Tester Samsung SM-A576B Android 16 : durée d'analyse 30–100 demi-coups, mémoire concurrente, annulation sur pause, restauration après retour, graphique lisible et TalkBack, SAF export/import réel, journal inchangé à réinstallation sans effacement des données.
- [ ] Implémenter plus tard un vrai répertoire d'ouverture exhaustif et statistiques cohérentes selon couleur/rating via Lichess, comparer les résultats par variante plutôt qu'étiquette sommaire.
- [ ] Vérifier calibration de la métrique de précision et de variabilité avec corpus de parties ; ne pas présenter l'écart-type individuel comme sigma du sélecteur sans validation.
- [ ] Ajouter le PGN/SAN pour importer des parties externes ; l'import initial accepte uniquement les sauvegardes de journal JSON v1.
- [ ] Pas de merge main/release publique sans autorisation explicite de Fab.

### GD-013 — Livraison confirmée, 20/10/2026
- [x] CI GitHub Actions #48 `39431587270` : completed success, tests JVM + compilation Gradle Android + release directe.
- [x] APK : https://github.com/greenpower2669/GambitDrame/releases/download/gd-test-48/GambitDrame-v0.4.4-debug-arm64.apk (176715029 octets), tag prérelease gd-test-48. Aucune fusion main.
- [ ] Tester en conditions réelles le flux Android 16 et la conservation d'un journal après installation de versions signées différemment ; sauvegarder/exporter le JSON avant désinstallation éventuelle.

## GD-014 — Flèches individuelles et annonces brèves, 20/10/2026
- [x] Remplacer la flèche orange unique par une couleur semi-transparente propre à chaque identité de pièce (32 couleurs pour l’échiquier standard, pas un code Blanc/Noir).
- [x] Rejouer l’historique pour suivre l’identité depuis la position de départ, y compris prises, roques, prises en passant et promotions ; mode relecture et essais pris en compte.
- [x] Conserver la couleur capturée dans chaque annotation ; même pièce = même couleur pour toutes ses flèches, y compris après déplacement. Une flèche tracée depuis une case vide reçoit une couleur de secours liée à la case.
- [x] Uniquement dire la destination à la voix après un geste flèche (« E4 »), sans annonce du départ ni phrase « flèche vers ».
- [x] Tests JVM de couleurs uniques, opacité, identité mobile, roques, promotion et en passant, et conservation des annotations ; CI exécutée automatiquement.
- [x] GitHub Actions run #53 (39439482987) : tests JVM, compilation Android, vérification du binaire et publication de l’APK directe 0.4.5 dans gd-test-53, 176717305 octets. Essais Samsung encore à faire.
- [ ] Vérification physique Samsung Android 16 : flèches en demi-transparence et couleurs différenciées sur cases claires/foncées, lecture vocale, plein écran, interactions, deux cavaliers/pions distincts.
- [ ] Pas de merge vers main ni release publique sans accord explicite.


## GD-015 — Exécution 20/10/2026, candidature v0.4.6
- [x] Lire les cinq mémoires projet, Djipie et méthode FabCopilot, auditer les chemins moteur/voix/plateau actuels ; préserver package et branche.
- [x] Mode adaptatif sélectionnable, force nominale sans erreur forcée chaque coup, récupération via CP de jauge, profondeur accrue 13/14 en difficulté, plan persistant léger et journal des décisions. Mode précédent conservé.
- [x] Préférences sensibilité, récupération, stabilité, profondeur maximale 12–16 ; réglages 80%/sigma5 inchangés.
- [x] Audio Piper suivi jusqu'au dernier sample réellement joué, secours TTS onDone, blocage de l'application du coup adversaire tant que parole humaine pas terminée ; gestion voix OFF/stop/timeout.
- [x] Flèches anciennes conservées ; repères départ bleu/arrivée orange sur jeu et historique.
- [x] Aide explicite Stockfish PV et petit livre d'ouvertures, origine différenciée, explications courtes et longues, pas de coup exécuté.
- [x] Tests Java simulés AdaptiveOpponent et OpeningCoach dans workflow ; version candidate 0.4.6 code 13.
- [x] CI #70, tests JVM et asset APK directe 0.4.6 vérifiés dans gd-test-70.
- [ ] Scénarios matériels Samsung Android16: annonces longues réelles/fin AudioTrack, voix OFF/fallback, réponse anticipée, arrière-plan, mode plein écran et repères.
- [ ] Mesurer sur des parties complètes Stockfish vs anciens paramètres, analyse de jauge, pertes CP, défense stratégique, contre-attaque, risque de répétition/stagnation, latence MultiPV12/13/14.
- [ ] Développer une base d'ouvertures plus large et vérifiable ; l'aide actuelle propose seulement les 15 lignes locales; aucune erreur attribuée à un coup hors livre.
- [ ] Calibrer la force moyenne et l'Elo expérimental via cohortes humaines valides : 80% ne correspond pas à un Elo vérifié.
- [ ] Certifier préservation des sauvegardes et la compatibilité des signatures debug avant désinstallation/réinstallation, garder export JSON.

## GD-015 — Résultat final de CI 20/10/2026
- GitHub Actions run #70 : https://github.com/greenpower2669/GambitDrame/actions/runs/39497491157 ; `success`, `BUILD SUCCESSFUL in 1m 17s`, code testé 294c4e0f60e6374cc12db7ca7c8c8b6f3557f0a4.
- Tests confirmés : ADAPTIVE_OPPONENT_TESTS_OK 504, OPENING_COACH_TESTS_OK 10, BOARD_ARROWS_TESTS_OK 46, CHESS_TESTS_OK 18, HUMAN_POLICY_TESTS_OK 130, STOCKFISH_PRECISION_TESTS_OK 18, TACTICAL_GUARD_TESTS_OK 8, STUDY_METRICS_TESTS_OK 9.
- APK ARM64 directe, sans ZIP : https://github.com/greenpower2669/GambitDrame/releases/download/gd-test-70/GambitDrame-v0.4.6-debug-arm64.apk ; taille 176749305 octets, MIME application/vnd.android.package-archive ; Release https://github.com/greenpower2669/GambitDrame/releases/tag/gd-test-70.
- Statut : livré à valider sur Samsung SM-A576B Android16. Pas de test physique, pas de mesure sur parties complètes, pas de calibration Elo ni de certification AudioTrack sur téléphone. Ancien mode conservé, main inchangé.


## GD-016 — Séparation du seuil positionnel et niveau (21/10/2026)
- [x] Lire invariants et mémoire projet ; auditer ADAPTIVE et UI ; cause niveau30→97 confirmée dans `effectiveTarget`.
- [x] Extraire objectif de récupération en centipions (défaut −100 côté IA), hystérésis d'entrée/sortie ; conserver niveau nominal constant.
- [x] Distribution de coups plus large à 30% qu'à 90%, perte CP et récupération contrôlées, pas de catastrophe imposée par coup ; garder anciens modes et préférences.
- [x] Brancher seuil réglable et indépendant au panneau Android, logs GET ERR, recherche profondeur 12–14 guidée par la distance au seuil.
- [x] Ajouter tests Java de seuil et comparaison répétée des sélections 30%/90%.
- [x] CI #79 succès, APK ARM64 directe v0.4.7 vérifiée sur prérelease gd-test-79 ; 1113 assertions adaptatives réussies.
- [ ] Sur Samsung Android16, jouer plusieurs parties à 30 puis 90 et observer fréquence des meilleurs coups, perte moyenne en CP, maintien défense/contre-jeu, temps CPU, comportement après atteinte du seuil.
- [ ] Calibrer une force jouée réelle : chiffres % nominal restent un réglage expérimental, pas un Elo ni un taux de coups exact.

## GD-016 — Vérification CI finale et APK 0.4.7 (21/10/2026)
- GitHub Actions run #79 https://github.com/greenpower2669/GambitDrame/actions/runs/39669050938 : **completed success**, BUILD SUCCESSFUL (1m17s) ; commit code `525f333139f957be6b3e8c18b9bb9defd977f856`. Couverture : ADAPTIVE_OPPONENT_TESTS_OK **1113**, CHESS_TESTS_OK 18, STOCKFISH_PRECISION_TESTS_OK 18, TACTICAL_GUARD_TESTS_OK 8, BOARD_ARROWS_TESTS_OK 46, STUDY_METRICS_TESTS_OK 9, OPENING_COACH_TESTS_OK 10.
- Prérelease gd-test-79 https://github.com/greenpower2669/GambitDrame/releases/tag/gd-test-79 ; APK directe non ZIP, MIME application/vnd.android.package-archive, **176754465 octets** : https://github.com/greenpower2669/GambitDrame/releases/download/gd-test-79/GambitDrame-v0.4.7-debug-arm64.apk.
- Jauge turquoise signale l'objectif de récupération (score du côté Noir dans le mode actuel), sans modifier la valeur nominale 30/40/90. Test CI de logique oui ; **test de jeu réel Samsung non réalisé**. Conserver ancien mode et toutes les données ; main non fusionnée.


## GD-017 — Trois curseurs colorés sur jauge (21/10/2026)
- [x] Audit v0.4.7 et lecture consignes FabCopilot / cinq mémoires, index Djipie.
- [x] Nouveau modèle indépendant gris/rang, rouge/limite d'écrasement, vert/limite de soumission ; progression continue et explication numérique des deux tenseurs ; conservation anciennes options.
- [x] Modifier la jauge Android N/R/V : glisser/toucher dans trois colonnes, sauvegarde directe, légende en couleurs, invalider la décision de l'IA prise avant le changement ; anciennes commandes masquées dans Avancé.
- [x] GET ERR journalise tensions, rang souhaité/tiré/joué, perte CP, variantes et motifs maintien/changement du plan.
- [x] Tests unitaires Java ciblés, version candidate 0.4.8 code 15, workflow APK directe ARM64.
- [x] CI #88 dernier commit vérifié : BUILD SUCCESSFUL, GaugeTensorPolicyTest 17 et APK directe v0.4.8 dans gd-test-88.
- [ ] Essai sur Samsung SM-A576B Android16 : drag des 3 marqueurs, lisibilité accessible, plein écran, barres système, stabilité partie/voix et sauvegardes ; contraste des flèches et jauge.
- [ ] Mesurer séries de parties à gris 30/50/90 avec différents seuils, fréquence coups plus forts/faibles, bascule jauge et continuité des plans ; calibrer force réelle sans assimiler pourcentage à Elo.
- [ ] Surveiller temps/mémoire du MultiPV profondeur12–14, interaction avec changement de paramètres durant la réflexion et aucune sélection sur FEN périmée.

## GD-017 — Livraison vérifiée GitHub Actions (21/10/2026)
- CI **#88** https://github.com/greenpower2669/GambitDrame/actions/runs/39681424964 : completed success, BUILD SUCCESSFUL 1m22s. Commit code `aa1a6e403657aa88ed70f9bb367fcfea0a4526c2`.
- Tests CI explicitement confirmés : `GAUGE_TENSOR_TESTS_OK 17` (50% = milieu du classement, rouge/vert progressive, maintien de plan/filtre), `ADAPTIVE_OPPONENT_TESTS_OK 1113`, `CHESS_TESTS_OK 18`, `STOCKFISH_PRECISION_TESTS_OK 18`, `BOARD_ARROWS_TESTS_OK 46`.
- Pré-release `gd-test-88` https://github.com/greenpower2669/GambitDrame/releases/tag/gd-test-88 ; APK directe `GambitDrame-v0.4.8-debug-arm64.apk`, 176771129 octets, MIME application/vnd.android.package-archive (sans ZIP) https://github.com/greenpower2669/GambitDrame/releases/download/gd-test-88/GambitDrame-v0.4.8-debug-arm64.apk.
- Statut : **livré pour tests sur Samsung SM-A576B Android16**. Compilation et tests Java ne prouvent PAS qualité visuelle, tactile, variation d'Elo ou absence de retard MultiPV en usage réel. Branch proposal préservée, pas de merge main.

## GD-018 — Essai Échiquier clair
- [x] Politique déterministe du plafond, sans limite, protection contre les cadeaux et journal de variante.
- [x] Vue de dessus, poignée unique, accès accessible au plafond et choix distinct de profondeur.
- [x] Suite JVM : 13 programmes de test passent via `bash scripts/test-jvm.sh`.
- [x] APK ARM64 construite par les outils Android SDK, signée en debug et vérifiée : `43f7587098a93c1158a263b16f38922442a31698fcaf4ab1ce88118580a4d1e7`. Les fichiers Stockfish et Piper de la prérelease 0.4.8 ont été repris avec leurs notices.
- [ ] Vérifier la réactivité et la lecture sur Samsung, sur une courte partie à profondeur 10 puis 12 ; ouvrir le journal en fin de partie.
- [ ] Évaluer les sacrifices positionnels sans récupération rapide ; aucune classification experte ou calibration Elo revendiquée.

## GD-019 — Vérifications
- [x] Palette et gestes intégrés ; suite JVM séparée du rendu.
- [ ] Sur Samsung : comparer les six formes et coordonnées à distance de jeu, glisser une pièce en plein écran, vérifier le retour du menu sans déplacement involontaire.
- [ ] La version `fr.gambitdrame.reperes` s’installe à côté de l’essai précédent ; les données et le réglage de l’ancien essai ne sont pas migrés.

## GD-020 — Atelier
- [x] Import PGN et suivi de la ligne principale, relecture puis reprise avec les Blancs ou les Noirs.
- [x] Repère, marge bornée et bouton Son dans les deux vues.
- [x] 16 suites JVM via `scripts/test-jvm.sh` ; PGN réel vérifié hors dépôt.
- [ ] Samsung : coller un PGN, rejouer depuis le 20e coup, dévier puis vérifier le relais moteur ; couper et rétablir le son pendant une partie.

## GD-021 — Vérifications
- [x] Taille et rotation logique du plateau, coordonnées et commandes de vue.
- [x] 17 suites de tests JVM vertes avec `scripts/test-jvm.sh`.
- [ ] Samsung : reprendre les Noirs, tester un glisser-déposer puis retourner la vue à la main.
- [ ] Identité séparée `fr.gambitdrame.orientation` car l’ancien certificat privé
      d’essai n’est pas disponible dans cette session. Coller à nouveau le PGN
      dans l’application d’orientation ; Atelier existant laissé intact.

## GD-022 — Suite
- [x] Projection de jauge et inverse unifiés ; 18 suites JVM.
- [ ] Sur Samsung : retourner un plateau avec une position déséquilibrée,
      vérifier la couleur, le repère et la marge sans changer leurs valeurs.
- [ ] Essai `fr.gambitdrame.jauge` installé séparément de l’APK Orientation.
