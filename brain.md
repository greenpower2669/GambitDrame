# GambitDrame — état fonctionnel et contrat (19/10/2026)
Objectif : application d'échecs accessible Android jouable, à terme entraîneur contre des joueurs humains crédibles.
L'adversaire humain doit échantillonner des coups humains réels, avec continuité de style, et ne doit jamais être assimilé aux meilleurs coups de Stockfish. Les tranches sont des classements Lichess par cadence, non FIDE ; cohorte 400/500 non vérifiée.

## Code compilé et tests Java vérifiés sur branche (CI run 4)
- `ChessGame.java` : état FEN, coups légaux, attaque/échecs, roque, prise en passant, quatre promotions, rois protégés, mat/pat, détection simplifiée 50 coups et triple répétition au niveau activité, matériel insuffisant.
- `MainActivity.java` : plateau tactile, saisie UCI alternative, historique, annulation, reprise et sauvegarde locale, import/copie FEN, chargement de l'ouverture Gambit de dame, bot de démonstration aléatoire **NON calibré**.
- Profils Lichess 400–900 affichés mais désactivés ; Stockfish non intégré ; pas d'import PGN, ni navigation des variantes.
- CI 0.2.1 validée : 18 assertions Java, perft profondeur 2=400 et profondeur 3=8902, assembleDebug réussi et APK Release directe publiée. Aucun test d'installation / gameplay physique réalisé. Profil humain réel, Stockfish et notation PGN toujours absents.

## Principes à conserver
- Accessibilité : fort contraste, plateau responsive, taille raisonnable, entrée de coups au clavier en alternative, icône chevalier vectorielle et marges système Android 16 ; accessibilité TalkBack virtuelle des 64 cases restant à développer.
- Hors ligne par défaut ; pas d'INTERNET dans le manifeste.
- Licence MIT du code original ; ne pas embarquer Stockfish avant clarification licence/source de distribution.
- Mémoires du projet à conserver distinctes des mémoires Djipie et FabCopilot.

## Source Lichess vérifiée (19/10/2026)
- Source officielle `lichess-org/lila/modules/rating/src/main/Glicko.scala` sur master : `minRating = IntRating(400)`, `maxRating = IntRating(4000)`, `standardRankableDeviation = 75`. La notation 400 est donc atteignable comme plancher logiciel, mais un joueur au plancher peut être encore moins fort, ce qui biaise une calibration empirique si ignoré.
- La présence de cohortes **actives, non provisoires, avec ≥ 1000 parties/cadence** pour 400 et 500 n'est toujours pas quantifiée. Ne pas confondre plage admise par le moteur de classement et disponibilité de données.
- Source : https://github.com/lichess-org/lila/blob/master/modules/rating/src/main/Glicko.scala

## Lot v0.3.0 — implémentation à valider par CI et test matériel
- Profil de coups "humain" : tirage stochastique sans vote majoritaire parmi les coups observés par l'explorateur Lichess <1000 en blitz/rapid quand Internet répond ; sinon politique heuristique locale avec bruit, capture/développement/risque, six cibles 400–900 exploratoires et style agressif paramétrable.
- Limites STRICTES : les statistiques de l'explorateur ne vérifient pas individuellement les comptes actifs à 1000 parties, la stabilité de rating, ni une calibration séparée 400–900. Les six étiquettes sont **cibles expérimentales, PAS des scores Elo prouvés**.
- Analyse Stockfish 18 : processus UCI binaire natif ARM64 Android NDK r27c, 1 thread, 32 Mo Hash, MultiPV 3, profondeur 11, centipions côté Blancs et WDL côté Blancs. Ne sélectionne jamais les coups de HumanPolicy.
- Application hybride : Internet facultatif uniquement pour statistiques publiques, repli hors ligne ; build inclus binaire Stockfish et licence GPLv3/source exacte.
- Matrice distribution : téléphone Android 16 ARM64 ; aucun matériel installé par CI, aucun test WDL réel jusqu'au lancement.

## Vérifications CI v0.3.0 réussies
- Runner GitHub du 19/10/2026 : `CHESS_TESTS_OK 18`; `HUMAN_POLICY_TESTS_OK 130 choices e4=61 d4=39` prouve l'échantillonnage non majoritaire dans ce scénario.
- Stockfish 18 officiel `sf_18` commit cb3d4ee9... compilé avec NDK r27c, binaire ARM64 de 113 750 704 octets inclus dans l'APK avec GPLv3 et notice source ; Gradle `BUILD SUCCESSFUL`.
- APK directe 0.3.0 de 79 814 857 octets vérifiée par métadonnées GitHub Release gd-test-6. SHA256 82103cdb09eb578ac6c7644270e9bbd55a1ac809e5437da8fd6e6da87d9af39b.
- **Limite** : ni uciok/readyok, ni panneau affiché, ni coups réels Lichess sous Android, ni parties complètes ne sont confirmés par CI ; appareil Samsung requis.

## Lot v0.3.1 — jauge Stockfish et relecture
- L'échiquier dessine dans sa propre surface une colonne gauche de 44dp alignée à sa hauteur : noir en haut, blanc en bas, séparateur doré ; case 0cp → moitié, transition logistique symétrique centipions, presque pleine pour un mat. Accessible via description « Évaluation Stockfish côté blancs ».
- `ReviewCursor` sépare position courante affichée et dernière position de la partie en cours : changement de position sans muter `positions`, `moves`, FEN de départ ni sauvegarde. Cinq boutons début/avant/play-pause/après/fin, plus reprise explicite.
- 900ms par demi-coup en lecture automatique, interruption par pause/navigation/Android onPause. Lorsqu'une relecture est active, aucun coup humain ni bot n'est appliqué ; tâches bot et réseau obsolètes ignorées par révision.
- `StockfishBridge` étiquette ses évaluations par FEN, associe score CP/mat blanc à MultiPV 1, et utilise `stop`+`isready` comme barrière pour limiter l'affichage de lignes périmées lors d'une navigation rapide. Les positions passées restent analysables.
- Les fonctions sont définies dans le code; certification de compilation/test matériel et lien d'APK attendus avant validation.

## État réellement confirmé v0.3.1
- GitHub Actions #7 : succès, compilation Gradle `BUILD SUCCESSFUL in 46s`. `CHESS_TESTS_OK 18`, `HUMAN_POLICY_TESTS_OK 130`, `REVIEW_AND_GAUGE_TESTS_OK 21`.
- APK prérelease `gd-test-7` publiée : `https://github.com/greenpower2669/GambitDrame/releases/download/gd-test-7/GambitDrame-v0.3.1-debug-arm64.apk`, taille 79 825 609 octets, SHA256 `d5b1062633a218914088fa1d5db70d03a74d7697ba300f755265675c32c5c8f7`. Pas de zip.
- Contrôle zip CI : fichier binaire `lib/arm64-v8a/libstockfish.so` de 113 750 704 octets et `assets/licenses/STOCKFISH-GPLv3.txt` de 35 149 octets.
- Réserve : le rendu graphique de l'échiquier et la réactivité tactile ne sont pas testés sur téléphone par les tests JVM/Gradle.

## Lot 0.3.2 — guidage non visuel
- `ChessNarration.java` transforme position et coups légaux en phrases courtes françaises, annonce matériel/prise en passant/roque/promotion, échec/mat/pat et avantage évalué en CP.
- `AccessibleAudio.java` combine sons Android ToneGenerator, choix Piper Jessica/Pierre, synthèse TTS locale de secours, interruptions/reprise et préférences distinctes sons/voix/vitesse ; aucun flux réseau pour les annonces.
- `PiperSpeechEngine.kt` : Piper VITS `fr_FR-upmc-medium` via Sherpa-ONNX 1.13.8 CPU, sid 0 Jessica et sid 1 Pierre, warmup voix muette, exécuteur arrière-plan, AudioTrack et annulations par génération. Audio de secours via Android si Piper non prêt.
- `MainActivity.java` : sélection tactile parlante, annonce de chaque coup et événements, menus « Décrire la position », « Lire l'échiquier », « Coups possibles », « Répéter », « Écouter l'avantage Stockfish », réglages persistants et voix Piper féminine/masculine.
- CI télécharge et vérifie SHA256 Sherpa AAR et modèle Piper, ajoute notices de sources/licence, vérifie le .onnx packagé et compile les tests Java de phrases.
- LIMITES : pas de reconnaissance vocale pour entrer des coups ; voix Piper installée dans APK mais usage réel Samsung requiert test. Aucun mélange du moteur Stockfish à l'adversaire.

## Intégration v0.3.2 vérifiée en CI
- Release directe `gd-test-12` : https://github.com/greenpower2669/GambitDrame/releases/download/gd-test-12/GambitDrame-v0.3.2-debug-arm64.apk; 176 621 445 octets, SHA256 `641ea821ecf57b696b5c3b1179a597745d4d8eb8543ea2c153dfd528cd306ff0`.
- Build GitHub Actions #12 : `BUILD SUCCESSFUL in 1m 8s` ; 18 tests de règles, 130 sélections humain, 21 jauge/navigation et **15 narrations** verts.
- Archives AAR Sherpa et archive modèle vocal vérifiées par SHA-256 dans CI. L'APK contient `assets/tts/piper/pierre/fr_FR-upmc-medium.onnx` (76 682 529 octets), Sherpa libs `libonnxruntime.so`, `libsherpa-onnx-*.so`, GPL Stockfish et Apache licence Sherpa.
- Du fait du modèle local hors ligne et de Stockfish, la taille de l'APK augmente à ~176,6 Mo : prévenir Fab de l'espace nécessaire pour téléchargement et installation.
- L'expérience réelle Android AudioTrack + warmup + synthèse de Jessica/Pierre et latences n'est PAS encore confirmée par test sur le téléphone.

## 0.4.0 : développement en attente de confirmation CI
- StockfishPrecision.java : candidats évalués en centipions depuis le trait, qualité min0/max100, distribution gaussienne autour de moyenne 75 sigma 10 par défaut; candidats égaux tous 100; pas une métrique Elo/Chess.com.
- StockfishOpponent.java : moteur secondaire UCI Stockfish 18, MultiPV=N coups légaux, profondeur 7, timeout 25 secondes, refus complet si moins de N scores, aucune substitution de mauvais coups au hasard. Risques performance et mémoire à tester.
- MainActivity : choix joueur humain Lichess / Stockfish / bot désactivé (deux humains), paramètres cible/sigma, essais non persistants et flèches vectorielles, thèmes pièces contrastés accessibles.
- PiperSpeechEngine.kt remplace annulation immédiate de chaque phrase par une file sérialisée; conserve AudioTrack, warmup muet, attend progression du playbackHeadPosition et pause configurable APRES audio, max12 messages. AccessibleAudio.java réserve Android TTS au cas d'échec de Piper.
- Ne pas confondre code poussé, CI et test téléphone SM-A576B; audit évaluation correcte des coups et coupures vocales en condition réelle.

## GD-009 — Livraison build v0.4.0 vérifiée 20/10/2026
- GitHub Actions run #13 : https://github.com/greenpower2669/GambitDrame/actions/runs/39385921496 => completed success, source 4069713b1d96aaaea77566650d88da8b8d22eebe.
- APK directe NON ZIP : https://github.com/greenpower2669/GambitDrame/releases/download/gd-test-13/GambitDrame-v0.4.0-debug-arm64.apk, taille 176 645 865 octets, SHA256 c9d35ce9d65a8004ed3c0224f44c5d55a20afaa3416bd472e2feeaa65932f838, release gd-test-13, asset uploaded.
- Tests logs : CHESS_TESTS_OK 18 ; HUMAN_POLICY_TESTS_OK 130 choices e4=61 d4=39 ; REVIEW_AND_GAUGE_TESTS_OK 21 ; CHESS_NARRATION_TESTS_OK 15 ; STOCKFISH_PRECISION_TESTS_OK 10 ; BOARD_ARROWS_TESTS_OK 4 ; BUILD SUCCESSFUL in 1m18s.
- Contenus natifs vérifiés ZIP APK : libstockfish.so ARM64 113 750 704 octets + GPL3, Piper fr_FR-upmc-medium.onnx 76 682 529 octets + Sherpa licences.
- ATTENTION : CI n'a pas testé l'exécution réelle sur Samsung, ni la sélection all-MultiPV à profondeur7 sur téléphone, ni audio Piper avec première phrase / enchaînement, ni glissés/couleurs en contexte réel. Ne pas prétendre « testé téléphone ».

## GD-010 — Nouveau protocole de coups rapides (20/10/2026)
- Fab préfère le classement des **positions après chacun des coups légaux**, en exploitant les centipions qui sous-tendent la jauge à gauche. Ce n'est pas une lecture des pixels de la jauge.
- Stockfish adversaire Noirs par défaut, cible 80 % et sigma 5 (gaussienne), qualité relative entre pire 0 et meilleur 100; Lichess expérimental conservé en option. Profondeur 1 sur chaque FEN fille avec un seul moteur réutilisé, orientation de score renversée pour le parent. En cas d'échec, aucune substitution aléatoire.
- Mode MultiPV complet existant conservé désactivé par défaut; profondeur réglable, testé plus lent.
- Stylistique : demi-pièces coupées longitudinalement en bois à plat, vue du dessus; second rendu 3D perspective; thème classique conservé; pas de cercle autour des pièces bois.
- Plein écran dialogue immersif, contrôle de flèches, prévisualisation live, annotation translucide et demande de désactiver l'interception tactile parent ScrollView.
- Vérifier sur SM-A576B Android 16 le temps de réponse de l'engine, précision des coups, lecture et lisibilité des silhouettes, toucher plein écran, coût mémoire. CI ne teste pas physiquement le téléphone.

## GD-010 — Validation CI finale, 20/10/2026
- GitHub Actions #22 (39394368345) sur d8aac2e3d21d47b3ac35340f34cf9d9c94b76b63 : completed success ; BUILD SUCCESSFUL in 58s, règles 18 tests, politique humaine 130, précision/orientation Stockfish 15, flèches 4.
- APK directe .apk (pas ZIP), v0.4.1 code 8, dans gd-test-22 : https://github.com/greenpower2669/GambitDrame/releases/download/gd-test-22/GambitDrame-v0.4.1-debug-arm64.apk ; taille 176659809 octets.
- Livrée pour test réel Samsung SM-A576B Android 16. CI ne vérifie pas la qualité de l'affichage 3D, les gestes physiques ni le temps de réponse de Stockfish sur ce téléphone. Pas de merge main.

## GD-011 — Instrumentation Stockfish (20/10/2026)
- Retour matériel Fab sur 0.4.1 : le niveau perçu du moteur ne reflète pas le curseur, parfois 100 % malgré réglage faible ou 80 %. Capture 20 demi-coups, pas de preuve sur la cause de chaque sélection.
- Cause potentielle établie dans le code : normalisation linéaire entre min et max, puis choix du voisin le plus proche de la cible; grands écarts CP => choix 100 même si 80 demandé; scores tous identiques => tous 100. Profondeur 1 n'est pas un indicateur de précision humaine.
- 0.4.2 candidate : EngineDiagnostics journal SharedPreferences borné (~65k chars), logcat GambitEngine, persistant; StockfishOpponent enregistre par coup FEN, score CP enfant/racine, candidates qualifiés, score souhaité et réel, cas spéciaux, temps et erreurs; MainActivity affiche bouton GET ERR (copier/partager).
- Ne pas modifier l'algorithme de sélection sur cette livraison : priorité à comprendre les données réelles. Branche proposal uniquement; test smartphone nécessaire.

## GD-011 — Livrable v0.4.2 vérifié en CI, 20/10/2026
- GitHub Actions #27 `39415650189` sur commit `4b5b68dc23f4c6c2938ec77c4db4509b8ea5906c`: completed success, BUILD SUCCESSFUL (1m20s). Tests précision 18, règles 18, revue/jauge 21, narrations 15, flèches 4.
- Prérelease `gd-test-27` : APK directe `GambitDrame-v0.4.2-debug-arm64.apk` (176 673 417 octets), lien https://github.com/greenpower2669/GambitDrame/releases/download/gd-test-27/GambitDrame-v0.4.2-debug-arm64.apk ; pas de ZIP à décompresser.
- GET ERR : journal Stockfish local copiable et partageable, scores CP et rangs de tous les candidats, curseurs/modes, score réellement sélectionné, cas `BEST_FORCED_BY_NEAREST_SCORE` et `ALL_SCORES_EQUAL`, traces de l'analyse gauche en profondeur 11 vs choix profondeur 1, erreurs moteur.
- Tests manuels Samsung Android 16 restent requis pour vérifier le moteur UCI et l'ergonomie réelle. Rien fusionné sur main.


## GD-012 — Filtre tactique profondeur11→12 avec témoin visuel
- Fab souhaite récupérer le calcul profondeur 11 de la jauge avant de pousser Stockfish d'un cran; ancien calcul séparé profondeur1 insuffisant (dame f6f5 perdue).
- `StockfishBridge` assure jauge à 11 puis, quand l'adversaire Stockfish joue et la case garde-fou est activée, poursuit dans le même processus UCI/hash avec MultiPV égal au nombre de coups légaux à profondeur12. Cache de transposition conservé, sans prétendre qu'ajouter 1 au CP soit valide.
- `TacticalGuard` : échantillonnage relatif existant puis plafond autorisé de perte par rapport au meilleur CP; à 80 %, limite 60cp ; à 0 %, 1020cp. Valeurs expérimentales non calibrées Elo.
- `MainActivity` : CheckBox garde-fou en haut; en mode rapide sans case garde l'ancien moteur profondeur1; profondeur approfondie legacy reste paramétrable. Deuxième jauge fine juxtaposée dans la jauge gauche; bleu clair=future position profondeur12, doré=choix, rose=meilleur candidat. GET ERR encore accessible.
- Portée : ne garantit ni détection absolue de tous les pièges profonds ni force humaine calibrée ; MultiPV12 de tous les coups peut être coûteux sur Samsung, avec délai maximal 90sec et erreur visible plutôt qu'un choix non évalué.

## GD-012 — Livraison CI confirmée
- GitHub Actions #37, https://github.com/greenpower2669/GambitDrame/actions/runs/39426144750 : success, commit `faa696ba9e86c52808087e8f3f04a640b4a36c59`.
- Tests confirmés dans le log : `TACTICAL_GUARD_TESTS_OK 8`, `STOCKFISH_PRECISION_TESTS_OK 18`, `CHESS_TESTS_OK 18`, `BOARD_ARROWS_TESTS_OK 4`; `BUILD SUCCESSFUL in 1m 19s`.
- Prérelease `gd-test-37`, APK **directe non ZIP** `GambitDrame-v0.4.3-debug-arm64.apk`, 176684097 octets : https://github.com/greenpower2669/GambitDrame/releases/download/gd-test-37/GambitDrame-v0.4.3-debug-arm64.apk.
- ⚠️ Validation Android 16 physique à faire : UCI pause/reprise, latence MultiPV12, score et bande prédictive, voix, journal GET ERR. CI ≠ preuve de performance réelle sur Samsung. Pas de fusion main.


## GD-013 — Analyseur de partie expérimental (20/10/2026)
- Branche proposal : GameStudyEngine.java (Stockfish 18 local profondeur 9 par position, processus séparé et cache préservé entre positions), StudyMetrics.java (perte CP, précision expérimentale exp(-loss/180), sigma écart-type), OpeningTheory.java (répertoire OFFLINE restreint), StudyTrendView.java (graphe natif Android), MainActivity (analyse, journal, sauvegarde/import/export JSON), StudyMetricsTest.
- Code v0.4.4 code11, CI en vérification. Garder en tête que précision interne n'est ni Lichess Accuracy ni sigma du réglage Stockfish ; fidélité à notre petit livre n'est pas la qualité du coup, taux de succès théorique est séparé de résultat réel.
- Archive SAF JSON pour migrer entre versions ; import ne modifie pas partie en cours, vérifie replay légal et méta. Limitation 40 études conservées localement, exporter périodiquement.
- La capture du résultat de la partie (1-0,0-1,1/2-1/2,*) permet les points Blancs par ouverture. Source non exhaustive.
- Tests Samsung non encore réalisés. Aucun merge main.


### GD-013 — Preuve de livraison
- GitHub Actions #48 https://github.com/greenpower2669/GambitDrame/actions/runs/39431587270 : SUCCESS, APK v0.4.4 ARM64 direct 176715029 octets dans gd-test-48. Compilation/test JVM OK ; exécution Samsung non vérifiée. Attention : signature debug non garantie stable entre builds ; sauvegarde JSON avant remplacement potentiellement destructif.


## GD-015 — Contrat actuel v0.4.6 candidat (20/10/2026)
- Nouveau mode adaptatif par défaut : `AdaptiveOpponent` classe les candidats MultiPV/centipions du moteur de jauge, ajuste sa sélectivité selon le désavantage numérique, préfère une continuité du plan si la perte est faible; n'impose pas une erreur à chaque coup. Paramètres conservés 80/sigma5 + sensibilité, récupération, stabilité, limite profondeur 12..16 (cherche 13/14 en difficulté). Ce n'est PAS une calibration Elo ni une stratégie garantie humaine.
- `StockfishBridge` conserve le processus et sa table de transposition : jauge 11 → MultiPV 12 par défaut, 13/14 si désavantage. Mémoire légère plan/dernier coup en préférences, ouverture détectée à partir de `OpeningTheory.measure`. Ancien moteur rapide/garde-fou/MultiPV toujours sélectionnable en décochant adaptatif.
- `AccessibleAudio.sayTracked` s'appuie sur `PiperSpeechEngine.speakTracked` : callback au drainage réel AudioTrack, Android TTS en secours via `UtteranceProgressListener.onDone`, erreurs/cancellations libèrent l'attente. Le worker moteur peut calculer avant ; `MainActivity` retarde l'application réelle du bot jusqu'au callback (fallback 45 secondes, journalisé), voix OFF sans délai. Tous les commentaires de jauge et de variantes automatiques sont supprimés; conseils sur clic explicite.
- Dernier coup : liserés bleu/orange distincts sous pièces aux cases d'origine et arrivée, recalculés depuis historique en relecture. Flèches colorées inchangées.
- Aides Stockfish : PV1–3 et profondeur/FEN depuis moteur de jauge ; petit livre de 15 lignes indépendamment attribué, aucune sortie du livre jugée mauvaise. Description heuristique prudente; pas de coup joué sur conseil.
- Régressions et limites : CI ne vérifie pas AudioTrack Samsung, stratégies mesurées contre humains ou parties entières, performance MultiPV >12, précision de l'oral en conditions réelles. Essai utilisateur requis; conserver les données avant changement de signature debug.

## GD-015 — Résultat final de CI 20/10/2026
- GitHub Actions run #70 : https://github.com/greenpower2669/GambitDrame/actions/runs/39497491157 ; `success`, `BUILD SUCCESSFUL in 1m 17s`, code testé 294c4e0f60e6374cc12db7ca7c8c8b6f3557f0a4.
- Tests confirmés : ADAPTIVE_OPPONENT_TESTS_OK 504, OPENING_COACH_TESTS_OK 10, BOARD_ARROWS_TESTS_OK 46, CHESS_TESTS_OK 18, HUMAN_POLICY_TESTS_OK 130, STOCKFISH_PRECISION_TESTS_OK 18, TACTICAL_GUARD_TESTS_OK 8, STUDY_METRICS_TESTS_OK 9.
- APK ARM64 directe, sans ZIP : https://github.com/greenpower2669/GambitDrame/releases/download/gd-test-70/GambitDrame-v0.4.6-debug-arm64.apk ; taille 176749305 octets, MIME application/vnd.android.package-archive ; Release https://github.com/greenpower2669/GambitDrame/releases/tag/gd-test-70.
- Statut : livré à valider sur Samsung SM-A576B Android16. Pas de test physique, pas de mesure sur parties complètes, pas de calibration Elo ni de certification AudioTrack sur téléphone. Ancien mode conservé, main inchangé.


## GD-016 — Contrat de la correction niveau vs jauge (21/10/2026)
- **Niveau habituel** : `precisionTarget` / nominal (0–100) reste inchangé à tous les coups, même quand l'IA est en grande difficulté; aucune montée fictive `effectiveTarget(30,-300) ≈97`.
- **Objectif de récupération** : `recoveryGoalCp`, valeur positionnelle côté IA réglable de −5,00 à 0,00 pion (défaut −1,00); la récupération s'active avec une hystérésis dépendant de sensibilité, persiste jusqu'à rejoindre le seuil, puis cesse. L'objectif peut ne jamais être atteint.
- Intensité de récupération : renforce modérément les préférences de contre-jeu et la profondeur 13/14 quand sous le seuil, sans changer le nominal. Choix aléatoire pondéré par force et sigma; distribution nominale 30% plus large qu'à 90%, avec limite de perte en centipions, pas d'erreur systématique. Elo non calibré.
- UI : niveau habituel distinct de l'objectif positionnel ; GET ERR trace rootCp, goalCp, nominal, état de récupération et perte. Compatible anciens modes manuel et tactique.
- Tests pure Java : seuil activé/maintenu/atteint/retiré; niveau 30 constant en récupération, distribution statistique 30 vs 90, plafonds CP; test appareil Android encore requis.

## GD-016 — Vérification CI finale et APK 0.4.7 (21/10/2026)
- GitHub Actions run #79 https://github.com/greenpower2669/GambitDrame/actions/runs/39669050938 : **completed success**, BUILD SUCCESSFUL (1m17s) ; commit code `525f333139f957be6b3e8c18b9bb9defd977f856`. Couverture : ADAPTIVE_OPPONENT_TESTS_OK **1113**, CHESS_TESTS_OK 18, STOCKFISH_PRECISION_TESTS_OK 18, TACTICAL_GUARD_TESTS_OK 8, BOARD_ARROWS_TESTS_OK 46, STUDY_METRICS_TESTS_OK 9, OPENING_COACH_TESTS_OK 10.
- Prérelease gd-test-79 https://github.com/greenpower2669/GambitDrame/releases/tag/gd-test-79 ; APK directe non ZIP, MIME application/vnd.android.package-archive, **176754465 octets** : https://github.com/greenpower2669/GambitDrame/releases/download/gd-test-79/GambitDrame-v0.4.7-debug-arm64.apk.
- Jauge turquoise signale l'objectif de récupération (score du côté Noir dans le mode actuel), sans modifier la valeur nominale 30/40/90. Test CI de logique oui ; **test de jeu réel Samsung non réalisé**. Conserver ancien mode et toutes les données ; main non fusionnée.


## GD-017 — Contrat de conception jauge colorée (21/10/2026)
- Nouveau comportement par défaut : trois contrôles **N gris** (niveau 0–100% = rang nominal parmi coups classés), **R rouge** (limite de domination du camp IA en centipions, positive) et **V vert** (limite de soumission du camp IA en centipions, négative). Paramètres enregistrés gd017TensorMode (défaut true), gd017RedCp (défaut +250), gd017GreenCp (défaut -250), niveau réutilisant precisionTarget pour préserver la migration; sigma existant conservé. Cible 50 = coup autour du milieu du classement de tous les coups évalués, modulo plafond tactique et continuité du plan.
- Tenseurs progressifs continus smoothstep de 0 près de l'équilibre à 1 au seuil rouge ou vert : rang cible = gris × (1−tRouge) + (100−gris) × tVert, sans multiplier le niveau nominal ou imposer une erreur chaque tour. Rouge attire vers des rangs plus faibles à mesure que l'IA écrase, vert attire vers les meilleurs quand elle perd. Un coup faible peut être écarté si catastrophe tactique déraisonnable; cela peut rendre le rang réalisé différent du rang demandé.
- La jauge est la barre Stockfish verticale réelle; colonnes tactiles gauche/milieu/droite respectivement N/R/V, légende avec valeurs en couleurs, drag met à jour les préférences pendant le geste et invalide le calcul IA en cours. Les anciens modes/curseurs restent repliés dans Options avancées.
- `GaugeTensorPolicy` (Java pur) trie TOUS les coups légaux selon score CP racine Stockfish depth12 (ou profondeur approfondie en crise), calcule rang cible/tirage sigma, limite les pertes CP graves, bonus raisonnable à la continuité du plan/variation précédemment calculée. GET ERR détaille décompte, rang et changements de plan sans prétendre interpréter des intentions humaines complexes.
- Réserves à tester sur Samsung : ergonomie trois cibles étroites, propagation immédiate des nouvelles valeurs à la prochaine décision IA, performance MultiPV, et compatibilité visuelle avec la jauge prédictive; suite CI ≠ preuve de jeu calibré Elo.

## GD-017 — Livraison vérifiée GitHub Actions (21/10/2026)
- CI **#88** https://github.com/greenpower2669/GambitDrame/actions/runs/39681424964 : completed success, BUILD SUCCESSFUL 1m22s. Commit code `aa1a6e403657aa88ed70f9bb367fcfea0a4526c2`.
- Tests CI explicitement confirmés : `GAUGE_TENSOR_TESTS_OK 17` (50% = milieu du classement, rouge/vert progressive, maintien de plan/filtre), `ADAPTIVE_OPPONENT_TESTS_OK 1113`, `CHESS_TESTS_OK 18`, `STOCKFISH_PRECISION_TESTS_OK 18`, `BOARD_ARROWS_TESTS_OK 46`.
- Pré-release `gd-test-88` https://github.com/greenpower2669/GambitDrame/releases/tag/gd-test-88 ; APK directe `GambitDrame-v0.4.8-debug-arm64.apk`, 176771129 octets, MIME application/vnd.android.package-archive (sans ZIP) https://github.com/greenpower2669/GambitDrame/releases/download/gd-test-88/GambitDrame-v0.4.8-debug-arm64.apk.
- Statut : **livré pour tests sur Samsung SM-A576B Android16**. Compilation et tests Java ne prouvent PAS qualité visuelle, tactile, variation d'Elo ou absence de retard MultiPV en usage réel. Branch proposal préservée, pas de merge main.

## GD-018 — Contrat de l’essai Échiquier clair
- Une seule poignée à gauche règle un plafond d’avantage du bot ; le bouton accessible ajuste le même repère. « Sans limite » joue le meilleur score moteur au lieu d’appliquer un tirage ou un frein rouge/vert. La profondeur 6–16 (10 par défaut) est séparée ; elle ne prétend pas simuler un Elo.
- Sous plafond, choisir le meilleur candidat raisonnable. Limiter l’écart à 80 cp, et ne retenir un sacrifice apparent de pièce alternatif que si la PV montre une récupération ou un mat annoncé, à 30 cp du meilleur au plus. À défaut, dépasser avec le candidat raisonnable le plus proche. Ce filtre n’est pas une garantie générale de qualité ni de détection de tout sacrifice.
- Journal consultable une fois la partie terminée : variante sous-jacente enregistrée à l’application du coup, réponse effectivement jouée, distinction entre réponse différente et prochain coup prévu rendu illégal. Ce dernier contrôle ne constitue pas une preuve de réfutation stratégique.

## GD-019 — Jeu et accessibilité visuelle
Palette vert/crème contrastée, pièces d’origine recolorées, coordonnées aux bords et repères distincts de départ, d’arrivée et de sélection. Le geste touche ou glisse une pièce ; le parent ne défile pas pendant le geste. Le plein écran et son engrenage conservent le plafond, la profondeur, la voix et le journal séparés de l’échiquier.

## GD-020 — Atelier et tolérance
Le PGN collé est validé hors ligne ; seule sa ligne principale est prise en
compte. L’atelier conserve la partie locale précédente, permet de relire la
source et de reprendre la main avec les Blancs ou Noirs. À demi-coup et position
identiques, le coup adverse d’origine prime sur l’évaluation ; en dehors de la
ligne, Stockfish reprend. Le plafond de l’essai normal est élargi par une marge
de 0 à 0,50 pion, nulle au départ et inactive en mode Sans limite. Le filtre des
sacrifices gratuits reste prioritaire. Le bouton Son coupe voix et effets et
rétablit les choix précédents.

## GD-021 — Vue de son camp
Dans l’Atelier, choisir les Noirs place les Noirs en bas ; choisir les Blancs
place les Blancs en bas. « Retourner l’échiquier » dans l’engrenage change la
vue sans toucher à la partie. Les libellés, surlignages et gestes suivent le
plateau ; le code couleur de la jauge reste inchangé.

## GD-022 — Contrat de jauge
Le plateau peut retourner sans altérer la valeur du score ni du plafond, la
marge ou la profondeur. Les portions et lettres suivent les camps ; le
sélecteur « sans limite » reste du côté vers lequel se déplace la coupure
quand le bot domine, quel que soit son camp. Le moteur reçoit les mêmes valeurs.
