# IMMUTABLE / À PRÉSERVER
- Identité Android du squelette : `fr.gambitdrame` (aucune identité Play Store connue ; ne pas changer sans accord).
- Code original MIT ; intégration/distribution Stockfish sous GPLv3 à examiner avant ajout binaire.
- Branche de travail : `proposal/stockfish-multipv-human-training-v1`. Aucune fusion `main` sans approbation explicite de Fab.
- APK debug directement téléchargeable depuis GitHub Release de test ; ne jamais annoncer build ou asset sans preuve.
- Ne jamais qualifier de profils humains calibrés les bots de démonstration.

# Missions explicites de Fab — 19/10/2026
- **GD-001 — Jeu d'échecs Android** : règles légales, touch, roque, en passant, promotions, mats/pats/nulles, historique, annulation, reprise et sauvegarde ; **première version testée par CI, à valider sur téléphone ; les règles FIDE complètes restent à auditer**.
- **GD-002 — Stockfish analytique indépendant** : panneau gauche/adaptatif, centipions, jauge, WDL distinctes, MultiPV, navigation, reproductibilité et bilan GPL. **Non produit**.
- **GD-003 — Adversaires humains Lichess 400/500/600/700/800/900** : joueurs actifs, cote non provisoire, >=1000 parties par cadence, jusqu'à 100 parties récentes/joueur, distribution probabiliste, styles stables, repli documenté, calibration complète. **Non produit** ; bot de démonstration non calibré.
- **GD-004 — Ouvertures extensibles** : Entraînement > Ouvertures > Gambit de dame, exercices, variantes, répétition et feedback. **Point d'entrée initial, cursus non produit**.
- **GD-005 — Livraison Android** : CI réparable, build validé, APK direct, installation humaine sur Samsung SM-A576B Android 16, logs et mémoire synchronisée. **CI et APK v0.2.1 confirmées, installation Samsung à valider**.

## Livraison intermédiaire vérifiée
- Build run 3 (19/10/2026) : **succès**, moteur testé par javac, APK v0.2.0 publiée sur `gd-test-3`, SHA256 `cdec6b6362f1ab2a1354ad3b43e812c1a564830d625ee53c007b4e8e622f6686`.
- Correctifs 0.2.1 : import FEN, icône et insets, perft : **en cours de revalidation CI** ; cette ligne ne constitue pas une preuve de build 0.2.1.

- Run 4 : https://github.com/greenpower2669/GambitDrame/actions/runs/39175569139 ; 18 contrôles Java, build et publication réussis. APK `GambitDrame-v0.2.1-debug.apk` dans `gd-test-4`, SHA256 `e83a3f364118d2129d7ff0488bbeeb5ba14429059fe261c630850fe3ecad6474`.

- Dernière livraison test vérifiée : CI run 5 réussie (commit `fd44e601`), pré-release `gd-test-5`, APK directe v0.2.1, SHA256 `dff95559977bf63bd1166d78b19322e27177fe54e342df4ffcac0d46a7db8ee7`. Statut **Livré, à valider sur Android 16** ; GD-002 et GD-003 non livrées.

## GD-006 — Ordre supplémentaire de Fab (19 octobre 2026)
- Fab a constaté : « Il est vide pas de joueur humain ni stockfish ^^ ... push ça ». Mission : intégrer les deux éléments et une APK directe.
- Intervention v0.3.0 sur la branche autorisée : modèle de coups probabilistes Lichess (<1000 non filtré) + politique heuristique locale ; Stockfish 18 ARM64 pour analyse UCI seulement (panneau évaluations/WDL/MultiPV).
- **Livraison provisoire non validée** tant que compilation/résultat réel du workflow et installation Samsung ne sont pas confirmés. Le calibrage strict 400–900 et les critères >=1000 parties/joueur restent ouverts (GD-003). Pas de merge main.

## GD-006 — livraison intermédiaire vérifiée (19/10/2026)
- Workflow #6 : https://github.com/greenpower2669/GambitDrame/actions/runs/39218250281 — succès sur commit `6f2839f147f0a90d2f9c00919bf7b44adcfbacbe`.
- Stockfish 18 compilé ARM64, moteur `lib/arm64-v8a/libstockfish.so` et licence GPLv3 vérifiés dans l'APK ; application Android compilée.
- APK directe publiée : https://github.com/greenpower2669/GambitDrame/releases/download/gd-test-6/GambitDrame-v0.3.0-debug-arm64.apk (79 814 857 octets, SHA256 `82103cdb09eb578ac6c7644270e9bbd55a1ac809e5437da8fd6e6da87d9af39b`).
- **Livré à valider sur Samsung** : présence binaire prouvée, lancement effectif et qualité des coups encore non testés physiquement. Cohortes 400–900 et engagements de performance non validés.

## GD-007 — Ordre explicite de Fab : jauge et télécommande de relecture (19/10/2026)
- Jauge Stockfish façon Lichess **collée verticalement à gauche du plateau même en mode portrait**, noirs en haut, blancs en bas, rapport 50/50 à zéro, progression contraste élevé selon score centipions ou mat, lue vocalement par libellé d'accessibilité.
- Navigation de partie : 5 boutons visibles **début / précédent / lecture automatique-pause / suivant / fin**, plus « Reprendre la partie » pour revenir au jeu. Les positions parcourues **ne mutent pas** la partie sauvegardée.
- Chaque position affichée déclenche une nouvelle recherche Stockfish ; le moteur humain reste indépendant de Stockfish et ne joue pas pendant une relecture. Contrôles TalkBack en français.
- Version 0.3.1, travail sur branche `proposal/stockfish-multipv-human-training-v1`. APK directe GitHub. Pas de merge main. Vérifier CI et matériel avant d'annoncer les fonctions comme éprouvées.

## GD-007 — Livraison vérifiée, CI GitHub #7
- Build Android 0.3.1 : succès `https://github.com/greenpower2669/GambitDrame/actions/runs/39297601721`, code source commit `47aaf2d35968ce2299de7e52c8c223ed6621459b`.
- APK directe (sans zip) publiée : https://github.com/greenpower2669/GambitDrame/releases/download/gd-test-7/GambitDrame-v0.3.1-debug-arm64.apk; taille 79 825 609 octets ; SHA256 `d5b1062633a218914088fa1d5db70d03a74d7697ba300f755265675c32c5c8f7`.
- Tests : règles 18 ; choix d'adversaire probabiliste 130 ; navigation/jauge 21. Stockfish natif ARM64 et GPLv3 vérifiés à l'intérieur de l'APK.
- Validation matérielle Android 16/visibilité de la jauge/exécution UCI reste à effectuer sur le Samsung ; ne pas confondre build réussi et essai matériel.

## GD-008 — Demande de Fab : son et voix IA pour déficience visuelle (19/10/2026)
- Fab demande des effets sonores et de la voix pour compenser la difficulté à voir les pièces et la jauge. Livraison à **vérifier** : lecture des pièces touchées, destinations légales, déplacements, prises, échec/mat/promotion/roque, historique, lecture d'ensemble du plateau et avantage Stockfish.
- Sons courts différenciés : sélection, pose, prise, échec, erreur, navigation. Options ON/OFF indépendantes, volume Android respecté.
- Reprendre véritable **Piper français UPMC Medium Sherpa-ONNX 1.13.8** déjà validé par GeckoDoku : Jessica sid=0 voix féminine par défaut, Pierre sid=1 option, warmup audio muet, synthèse locale via CPU et lecture AudioTrack. Voix Android TTS française hors ligne comme secours en cas de chargement/échec Piper.
- Ne jamais prétendre que Piper est intégré avant succès de la CI et vérification du modèle dans l'APK. Se conformer aux licences des modèles/ONNX, publier .apk directe de test, garder `main` intacte.
- Modes voix et sons indépendants et persistants, vitesse réglable, annonces d'évaluation uniquement sur demande sauf option automatique, éviter bavardage permanent.

## GD-008 — Livraison build #12 vérifiée, version 0.3.2 (19/10/2026)
- GitHub Actions https://github.com/greenpower2669/GambitDrame/actions/runs/39302856790 — **succès** sur commit `a3a6471de25fa1579e13318969b1aaac198a211d`.
- APK Android ARM64 directe https://github.com/greenpower2669/GambitDrame/releases/download/gd-test-12/GambitDrame-v0.3.2-debug-arm64.apk (176 621 445 octets ; SHA-256 `641ea821ecf57b696b5c3b1179a597745d4d8eb8543ea2c153dfd528cd306ff0`), publiée GitHub prerelease `gd-test-12`. Pas d'archive ZIP à décompresser pour Fab.
- Vérifiés par CI dans APK : Sherpa-ONNX 1.13.8, Piper UPMC VITS 76 682 529 octets, échantillons espeak-ng-data, sources/licences, binaire Stockfish 18 ARM64 113 750 704 octets. Tests 18+130+21+15 réussis.
- **Non acquis** jusqu'au test SM-A576B : lancement/latence/sid Jessica-Pierrre d'Android AudioTrack, coexistence TalkBack, volumes, chauffe et fonctionnement Stockfish réel. Pas de merge main.

## GD-009 : mission du 20/10/2026 — voix, Stockfish relatif, essais et flèches
- Voix : warmup Piper réellement joué muet par AudioTrack persistant, lecture intégrale avant prochain message, file bornée et délai après lecture de 100 à 2000 ms. Interruption uniquement sur arrêt explicite.
- Adversaire : conserver le profil humain Lichess expérimental comme option; nouveau vrai Stockfish calculant tous coups légaux par MultiPV=N et profondeur 7, puis sélectionner un coup selon score relatif minimum 0, maximum 100 avec cible réglable 0..100 et gaussienne sigma 0..30. Score relatif de POSITION, jamais prétendre précision officielle d'une partie ou Elo calibré. Si évaluation incomplète, signaler échec et ne jouer aucun coup.
- Essayer des coups : position copiée en pile fictive, annuler/quitter, aucune mutation de l'historique sauvegardé. Réanalyser via Stockfish lors des essais, et laisser bot arrêté.
- Flèches vectorielles tactiles par glissé d'une case à une autre, toggle du segment par répétition, effacement manuel, max 12, couleur orange.
- Pièces : style ivoire/ébène, minimal et contraste élevé, fonds lisibles, sélecteur persistant.
- Identité fr.gambitdrame, branche proposal/stockfish-multipv-human-training-v1 seulement, pas de merge main, APK directe non ZIP et CI obligatoirement vérifiée avant annonce.

## GD-009 — Livraison build v0.4.0 vérifiée 20/10/2026
- GitHub Actions run #13 : https://github.com/greenpower2669/GambitDrame/actions/runs/39385921496 => completed success, source 4069713b1d96aaaea77566650d88da8b8d22eebe.
- APK directe NON ZIP : https://github.com/greenpower2669/GambitDrame/releases/download/gd-test-13/GambitDrame-v0.4.0-debug-arm64.apk, taille 176 645 865 octets, SHA256 c9d35ce9d65a8004ed3c0224f44c5d55a20afaa3416bd472e2feeaa65932f838, release gd-test-13, asset uploaded.
- Tests logs : CHESS_TESTS_OK 18 ; HUMAN_POLICY_TESTS_OK 130 choices e4=61 d4=39 ; REVIEW_AND_GAUGE_TESTS_OK 21 ; CHESS_NARRATION_TESTS_OK 15 ; STOCKFISH_PRECISION_TESTS_OK 10 ; BOARD_ARROWS_TESTS_OK 4 ; BUILD SUCCESSFUL in 1m18s.
- Contenus natifs vérifiés ZIP APK : libstockfish.so ARM64 113 750 704 octets + GPL3, Piper fr_FR-upmc-medium.onnx 76 682 529 octets + Sherpa licences.
- ATTENTION : CI n'a pas testé l'exécution réelle sur Samsung, ni la sélection all-MultiPV à profondeur7 sur téléphone, ni audio Piper avec première phrase / enchaînement, ni glissés/couleurs en contexte réel. Ne pas prétendre « testé téléphone ».

## GD-010 — Validation Fab du 20/10/2026 : essai nouveau moteur, bois, flèches
- Fab autorise le développement et le test sur la branche de travail, sans merge main.
- Adversaire par défaut Stockfish Noir, cible 80 %, sigma 5 ; mode rapide par défaut: chaque coup légal appliqué sur copie, résultat analysé par Stockfish depth 1, conversion score depuis le trait de l'enfant vers le joueur ayant joué (négation), classement pire 0 / meilleur 100, sélection au plus proche d'une cible gaussienne. Refuser un choix si les évaluations sont incomplètes.
- Conserver en option (désactivée par défaut) l'exploration MultiPV à profondeur réglable.
- Deux styles bois: demi-pièces longitudinales à plat (défaut), perspective 3D commutable ; anciens thèmes préservés. Retirer les médaillons circulaires sur les deux modes bois.
- Flèches semi-transparentes avec aperçu pendant déplacement, empêcher ScrollView d'intercepter le glisser; plateau en vrai plein écran avec commandes flèches/effacer/retour.
- v0.4.1 code 8, tests JVM étendus conversion orientation score enfant, CI GitHub Actions. Test physique Samsung non automatisable ici.
- Attention: comparer score centipions des positions résultantes, pas des pourcentages affichés par la jauge ; profondeur 1 n'est pas une recherche exhaustive de toutes les suites.

## GD-010 — Validation CI finale, 20/10/2026
- GitHub Actions #22 (39394368345) sur d8aac2e3d21d47b3ac35340f34cf9d9c94b76b63 : completed success ; BUILD SUCCESSFUL in 58s, règles 18 tests, politique humaine 130, précision/orientation Stockfish 15, flèches 4.
- APK directe .apk (pas ZIP), v0.4.1 code 8, dans gd-test-22 : https://github.com/greenpower2669/GambitDrame/releases/download/gd-test-22/GambitDrame-v0.4.1-debug-arm64.apk ; taille 176659809 octets.
- Livrée pour test réel Samsung SM-A576B Android 16. CI ne vérifie pas la qualité de l'affichage 3D, les gestes physiques ni le temps de réponse de Stockfish sur ce téléphone. Pas de merge main.

## GD-011 — Mission demandée par Fab, 20 octobre 2026
- Fab juge incohérente la force de Stockfish malgré le curseur, veut `log` et `GET ERR` pour comprendre. Conserver comportement de sélection existant pour enregistrer des preuves, ne pas le modifier silencieusement.
- Journal local exportable depuis interface sans ADB/PC, dernier réglage (cible/variabilité/mode), FEN, rangs et CP de chaque coup légal, score cible tiré et score réellement choisi, raisons de sélection à 100 %, erreurs UCI avec stacktrace, durées et coups.
- Mise à jour tests, APK directe en prérelease depuis Actions, mémoires vivantes du projet ; pas de main merge.

## GD-011 — Livrable v0.4.2 vérifié en CI, 20/10/2026
- GitHub Actions #27 `39415650189` sur commit `4b5b68dc23f4c6c2938ec77c4db4509b8ea5906c`: completed success, BUILD SUCCESSFUL (1m20s). Tests précision 18, règles 18, revue/jauge 21, narrations 15, flèches 4.
- Prérelease `gd-test-27` : APK directe `GambitDrame-v0.4.2-debug-arm64.apk` (176 673 417 octets), lien https://github.com/greenpower2669/GambitDrame/releases/download/gd-test-27/GambitDrame-v0.4.2-debug-arm64.apk ; pas de ZIP à décompresser.
- GET ERR : journal Stockfish local copiable et partageable, scores CP et rangs de tous les candidats, curseurs/modes, score réellement sélectionné, cas `BEST_FORCED_BY_NEAREST_SCORE` et `ALL_SCORES_EQUAL`, traces de l'analyse gauche en profondeur 11 vs choix profondeur 1, erreurs moteur.
- Tests manuels Samsung Android 16 restent requis pour vérifier le moteur UCI et l'ergonomie réelle. Rien fusionné sur main.


## GD-012 — Fab : garde-fou superposé à la jauge (20/10/2026)
- Autorisation de coder, branche proposal uniquement. Continuer le score de jauge profondeur 11 par un seul demi-coup de recherche vers profondeur 12, dans le même processus Stockfish / sans vider sa table de transposition.
- Générer et scorer *tous* les coups légaux des Noirs (dame, roi, tour, fou, cavalier, pions), sans exclure menaces de roi ou sacrifices corrects.
- Checkbox garde-fou activée initialement en mode rapide, désactivable pour comparer profondeur1. Algorithme filtrant les candidats selon pertes centipions réelles, pas seulement pourcentage linéaire pire/meilleur. Préserver mode approfondi manuel en option distincte.
- Jauge prédictive secondaire mince superposée dans la colonne gauche (résultat profondeur12 du coup choisi et repère meilleur possible), jauge principale à profondeur11 inchangée.
- GET ERR inclut classements MultiPV12, coup initial, coup retenu, plafond centipions, annulations/erreurs; pas de publication main. Livraison APK .apk directe depuis GitHub CI et validation Samsung.

## GD-012 — Livraison CI confirmée
- GitHub Actions #37, https://github.com/greenpower2669/GambitDrame/actions/runs/39426144750 : success, commit `faa696ba9e86c52808087e8f3f04a640b4a36c59`.
- Tests confirmés dans le log : `TACTICAL_GUARD_TESTS_OK 8`, `STOCKFISH_PRECISION_TESTS_OK 18`, `CHESS_TESTS_OK 18`, `BOARD_ARROWS_TESTS_OK 4`; `BUILD SUCCESSFUL in 1m 19s`.
- Prérelease `gd-test-37`, APK **directe non ZIP** `GambitDrame-v0.4.3-debug-arm64.apk`, 176684097 octets : https://github.com/greenpower2669/GambitDrame/releases/download/gd-test-37/GambitDrame-v0.4.3-debug-arm64.apk.
- ⚠️ Validation Android 16 physique à faire : UCI pause/reprise, latence MultiPV12, score et bande prédictive, voix, journal GET ERR. CI ≠ preuve de performance réelle sur Samsung. Pas de fusion main.


## GD-013 — Mission validée par Fab, 20/10/2026
- Priorité n°1 : déployer au plus vite une analyse réutilisable des parties personnelles (y compris victoires médiocres et défaites utiles). Précision moyenne et variabilité, erreurs et rattrapages, étude de coups.
- Garde-fou tactique déjà coché par défaut : conserver son comportement, ne pas retarder l'analyse par sa refonte.
- Donner un indice de concordance aux ouvertures théoriques et un bilan séparé de réussite par ouverture ; les coups rares peuvent être corrects, pas de condamnation d'une sortie du livre.
- Ajouter journal persistant, migration par export/import, graphiques de statistiques par parties analysées.
- Travail exclusivement sur la branche proposal, sans merge main, APK Android ARM64 .apk directe après CI réussie, tests Samsung ensuite. Code 0.4.4 en cours, ne pas prétendre livraison avant vérification.

- GD-013 livraison test vérifiée : run #48 (39431587270) success, tag gd-test-48, APK ARM64 v0.4.4 176715029 octets ; prochaine étape tester Android16 et export JSON avant installation pouvant exiger désinstallation (signature debug éphémère).


## GD-015 — Ordre explicite de Fab (20/10/2026)
Référence v0.4.5 ; conserver toutes les fonctionnalités, réglages et sauvegardes, signatures et branche proposal. N'intervenir sur main qu'avec approbation.
- Repenser l'adversaire Stockfish : viser un niveau moyen (par défaut 80 % sigma 5), sans erreur imposée à chaque coup. Jeu stratégique continu, adaptation progressive aux évaluations numériques de la jauge, effort défensif et contre-jeu accru en difficulté, consolidation en avantage. Ne pas forcer la jauge à 50 %, Elo non calibré.
- Mémoire légère : plan courant, structures/ouverture, menaces et principales variantes, réévaluation après chaque coup adverse ; garder ancien algorithme activable pour comparaison, paramètres de sensibilité/récupération/stabilité/profondeur.
- Voix : annoncer uniquement les coups effectivement joués par défaut, ne pas parler des variantes et jauges automatiquement. Ne jouer le coup IA qu'après la fin réelle AudioTrack/Android TTS de l'annonce du coup humain ; gérer interruptions et voix OFF. Préserver Piper warm-up et files.
- Visuel : repères contraste départ/arrivée dernier coup y compris relecture ; ne pas altérer les flèches individuelles colorées.
- Aide explicite : boutons « Quel coup jouer ? » et « Quels coups sont possibles et pourquoi ? », réponse courte et développable, détails d'ouverture et gambit de dame, attribution claire petit livre local/Stockfish. Aucun conseil ne joue automatiquement.
- GET ERR : évaluations/début-fin/profondeur/mode, choix, alternatives, plan, temps et attente vocale ; tests scénarios équilibré/déséquilibré/avantage/sacrifices/voix/relecture, parties complètes, anciennes vs nouvelles méthodes.
- Livrer APK ARM64 directe après CI (sans ZIP), mémoires synchronisées, aucune release définitive ni merge main avant aval. Mission considérée « Livré, à valider » seulement après preuve CI+APK, essais humains ensuite.

## GD-015 — Résultat final de CI 20/10/2026
- GitHub Actions run #70 : https://github.com/greenpower2669/GambitDrame/actions/runs/39497491157 ; `success`, `BUILD SUCCESSFUL in 1m 17s`, code testé 294c4e0f60e6374cc12db7ca7c8c8b6f3557f0a4.
- Tests confirmés : ADAPTIVE_OPPONENT_TESTS_OK 504, OPENING_COACH_TESTS_OK 10, BOARD_ARROWS_TESTS_OK 46, CHESS_TESTS_OK 18, HUMAN_POLICY_TESTS_OK 130, STOCKFISH_PRECISION_TESTS_OK 18, TACTICAL_GUARD_TESTS_OK 8, STUDY_METRICS_TESTS_OK 9.
- APK ARM64 directe, sans ZIP : https://github.com/greenpower2669/GambitDrame/releases/download/gd-test-70/GambitDrame-v0.4.6-debug-arm64.apk ; taille 176749305 octets, MIME application/vnd.android.package-archive ; Release https://github.com/greenpower2669/GambitDrame/releases/tag/gd-test-70.
- Statut : livré à valider sur Samsung SM-A576B Android16. Pas de test physique, pas de mesure sur parties complètes, pas de calibration Elo ni de certification AudioTrack sur téléphone. Ancien mode conservé, main inchangé.


## GD-016 — Séparer difficulté et objectif de récupération (21/10/2026)
**Commande explicite de Fab :** « Il ne faut pas confondre le coup qui est visé juste pour la récupération et atteindre une barre », suivie de « Ok corrige ^^ ». Garder la force habituelle voulue (ex. niveau 30%) sans la convertir à 90–100% quand Stockfish perd ; la récupération consiste à essayer de rejoindre un seuil de la jauge positionnelle (score en centipions du côté de l'IA), puis revenir au jeu habituel lorsqu'il est atteint. Le but positionnel ne fixe pas le niveau et n'impose pas magiquement l'équilibre. Conserver la variabilité, la mémoire stratégique, le garde-fou, l'ancienne méthode et toutes les données. Branch proposal uniquement, pas de merge main sans validation ; livrer APK directe après CI. Validation matériel et calibration de parties complètes à faire.

## GD-016 — Vérification CI finale et APK 0.4.7 (21/10/2026)
- GitHub Actions run #79 https://github.com/greenpower2669/GambitDrame/actions/runs/39669050938 : **completed success**, BUILD SUCCESSFUL (1m17s) ; commit code `525f333139f957be6b3e8c18b9bb9defd977f856`. Couverture : ADAPTIVE_OPPONENT_TESTS_OK **1113**, CHESS_TESTS_OK 18, STOCKFISH_PRECISION_TESTS_OK 18, TACTICAL_GUARD_TESTS_OK 8, BOARD_ARROWS_TESTS_OK 46, STUDY_METRICS_TESTS_OK 9, OPENING_COACH_TESTS_OK 10.
- Prérelease gd-test-79 https://github.com/greenpower2669/GambitDrame/releases/tag/gd-test-79 ; APK directe non ZIP, MIME application/vnd.android.package-archive, **176754465 octets** : https://github.com/greenpower2669/GambitDrame/releases/download/gd-test-79/GambitDrame-v0.4.7-debug-arm64.apk.
- Jauge turquoise signale l'objectif de récupération (score du côté Noir dans le mode actuel), sans modifier la valeur nominale 30/40/90. Test CI de logique oui ; **test de jeu réel Samsung non réalisé**. Conserver ancien mode et toutes les données ; main non fusionnée.


## GD-017 — Jauge tactile à trois curseurs colorés — ordre Fab du 21/10/2026
- Fab constate que les réglages sont trop complexes et ordonne de les régler délicatement **directement sur la jauge**, en temps réel, avec **trois curseurs de couleurs** et légende lisible. Autorisation de coder reçue (« Ok tente ») après la consigne initiale « Code pas ».
- **Gris** : niveau souhaité ; 50 % vise le milieu de la liste classée des coups légaux évalués (rang, pas pourcentage centipion ni Elo). Variabilité conservée et possibilité de poursuivre un plan plusieurs coups.
- **Rouge** : limite d'écrasement ; au fur et à mesure que la jauge montre un avantage important de l'IA, un tenseur pousse progressivement le rang choisi vers des coups moins forts pour laisser de la lutte. **Vert** : limite de soumission ; quand l'IA perd, le tenseur pousse progressivement vers ses meilleurs coups. Les seuils rouge/vert sont **positionnels**, indépendants de la liste de coups, et réglables sur la jauge.
- Journal GET ERR doit expliquer rang visé/tiré/choisi, activation de chaque tenseur, scores CP, plans conservés/abandonnés et motifs. Conserver anciens algorithmes, sauvegardes, anciens réglages dans un panneau avancé, couleur des flèches, son et aide. Ne pas merger main ni publier une release finale sans l'aval Fab. Livraison APK directe non ZIP GitHub Actions.

## GD-017 — Livraison vérifiée GitHub Actions (21/10/2026)
- CI **#88** https://github.com/greenpower2669/GambitDrame/actions/runs/39681424964 : completed success, BUILD SUCCESSFUL 1m22s. Commit code `aa1a6e403657aa88ed70f9bb367fcfea0a4526c2`.
- Tests CI explicitement confirmés : `GAUGE_TENSOR_TESTS_OK 17` (50% = milieu du classement, rouge/vert progressive, maintien de plan/filtre), `ADAPTIVE_OPPONENT_TESTS_OK 1113`, `CHESS_TESTS_OK 18`, `STOCKFISH_PRECISION_TESTS_OK 18`, `BOARD_ARROWS_TESTS_OK 46`.
- Pré-release `gd-test-88` https://github.com/greenpower2669/GambitDrame/releases/tag/gd-test-88 ; APK directe `GambitDrame-v0.4.8-debug-arm64.apk`, 176771129 octets, MIME application/vnd.android.package-archive (sans ZIP) https://github.com/greenpower2669/GambitDrame/releases/download/gd-test-88/GambitDrame-v0.4.8-debug-arm64.apk.
- Statut : **livré pour tests sur Samsung SM-A576B Android16**. Compilation et tests Java ne prouvent PAS qualité visuelle, tactile, variation d'Elo ou absence de retard MultiPV en usage réel. Branch proposal préservée, pas de merge main.

## GD-018 — Essai Échiquier clair (Fab, 19 décembre 2026)
- Fab a approuvé un essai à côté du jeu existant, réajustable : plateau vu de dessus, pièces soignées et lisibles, jauge à gauche avec plafond choisi par glisser, profondeur séparée, pas de prétention Elo.
- Sans limite, aucun frein caché. Écarter les sacrifices gratuits dus au plafond ; pour un sacrifice détecté, conserver le calcul vérifiable avant le coup et montrer après la partie comment la réponse réelle a changé la suite.
- Statut : essai implémenté sur une branche distincte, validation physique Samsung ouverte. Le suffixe d’installation `essai` ne change pas l’identité de l’application historique.

## GD-019 — Repères familiers et plein écran (Fab, 19 décembre 2026)
- Après installation de l’essai, Fab aime le curseur et les pions mais trouve le plateau encore difficile à lire. Il demande des repères graphiques proches de son échiquier de référence, un plein écran stable pendant le glisser-déposer et des réglages sous un engrenage.
- Statut : essai séparé du précédent. Pas de modification du moteur, du plafond ou de la profondeur dans ce lot ; aucun visuel tiers incorporé.

## GD-020 — Atelier PGN, marge et son (Fab, 19 décembre 2026)
- Importer un PGN, revoir les coups et rejouer depuis une position contre les coups d’origine aussi longtemps que celle-ci correspond.
- Régler une petite marge de part et d’autre du repère sans confondre avantage et Elo. Pouvoir couper aisément le son dans la vue principale et le plein écran.
- Essai Atelier sur la base de Repères, sans fusion dans la branche principale.

## GD-021 — Jouer les Noirs en bas (Fab, 19 décembre 2026)
Dans l’Atelier, Fab a constaté que rejouer avec les Noirs gardait les Blancs
en bas. Retourner automatiquement le plateau lorsque les Noirs sont choisis,
et permettre de le tourner à la main. Aucun changement dans les coups ou le moteur.

## GD-022 — Retourner aussi la jauge (Fab, 19 décembre 2026)
Afficher le blanc du côté des Blancs et le noir du côté des Noirs lorsque le plateau retourne, en conservant le sens, la valeur et l’usage des sélecteurs de plafond et de marge.
