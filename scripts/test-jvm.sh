#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/.."
tmp=$(mktemp -d)
trap 'rm -rf "$tmp"' EXIT
base=app/src/main/java/fr/gambitdrame; testp=app/src/test/java/fr/gambitdrame
units=(ChessGame HumanPolicy ReviewCursor EvaluationScale ChessNarration StockfishPrecision
       TacticalGuard BoardArrows StudyMetrics OpeningTheory OpeningCoach AdaptiveOpponent GaugeTensorPolicy CapPolicy BoardPalette BoardGesture BoardOrientation PgnLine GaugeViewport)
sources=()
for u in "${units[@]}"; do sources+=("$base/$u.java"); done
javac --release 17 -d "$tmp" "${sources[@]}" "$testp"/*.java
for f in "$testp"/*Test.java; do
  java -cp "$tmp" "fr.gambitdrame.$(basename "$f" .java)"
done
