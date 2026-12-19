package fr.gambitdrame;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

/** Deterministic constraint on Stockfish's side-to-move score, not a purported Elo. */
public final class CapPolicy {
    private static final int CAP_LOSS=80, SACRIFICE_LOSS=30, MATERIAL_SWING=280, MATE=9000;
    private CapPolicy(){}
    public static final class Decision {
        public final StockfishPrecision.Candidate move;
        public final boolean over,sacrifice;
        public final String expectedReply,pv,evidence;
        public final int bestCp, materialOffered;
        Decision(StockfishPrecision.Candidate m,Integer cap,int best,Line l){
            move=m; over=cap!=null&&m.scoreCp>cap; bestCp=best; sacrifice=l.sacrificial();
            expectedReply=l.moves.size()>1?l.moves.get(1):"";
            pv=String.join(" ",l.moves); materialOffered=Math.max(0,-l.afterReply);
            evidence=!sacrifice?"":l.recovered()?"récupération du matériel dans la variante":
                m.scoreCp>=MATE?"mat annoncé par le moteur":"compensation non établie dans la variante";
        }
    }
    private static final class Line {
        final List<String> moves=new ArrayList<>();
        int afterReply,afterFirstAnswer,finalDelta;
        boolean sacrificial(){return moves.size()>=2&&afterReply<=-MATERIAL_SWING
            &&(moves.size()<3||afterFirstAnswer<=-MATERIAL_SWING);}
        boolean recovered(){return moves.size()>=3&&finalDelta>-MATERIAL_SWING;}
    }
    public static Decision choose(ChessGame.Position root,List<StockfishPrecision.Candidate> candidates,
                                  Integer cap,Map<String,String> pvs){
        return choose(root,candidates,cap,0,pvs);
    }
    public static Decision choose(ChessGame.Position root,List<StockfishPrecision.Candidate> candidates,
                                  Integer center,int margin,Map<String,String> pvs){
        Integer cap=center==null?null:Integer.valueOf(center+Math.max(0,Math.min(50,margin)));
        if(candidates.isEmpty())throw new IllegalArgumentException("Aucun coup évalué");
        List<StockfishPrecision.Candidate> sorted=new ArrayList<>(candidates);
        sorted.sort(Comparator.comparingInt((StockfishPrecision.Candidate m)->m.scoreCp)
            .reversed().thenComparing(m->m.uci));
        StockfishPrecision.Candidate best=sorted.get(0);
        Decision witness=new Decision(best,cap,best.scoreCp,line(root,best.uci,pvs.get(best.uci)));
        if(cap==null||!witness.over)return witness;
        Decision closestAbove=witness;
        for(int i=1;i<sorted.size();i++){
            StockfishPrecision.Candidate m=sorted.get(i);
            int loss=best.scoreCp-m.scoreCp;
            if(loss>CAP_LOSS)break;
            Line proof=line(root,m.uci,pvs.get(m.uci));
            // No gratuitous material loss solely to satisfy the ceiling.
            if(proof.moves.size()<2)continue;
            if(proof.sacrificial()&&(loss>SACRIFICE_LOSS
                ||(!proof.recovered()&&m.scoreCp<MATE)))continue;
            Decision d=new Decision(m,cap,best.scoreCp,proof);
            if(!d.over)return d;
            if(m.scoreCp<closestAbove.move.scoreCp)closestAbove=d;
        }
        // Keep a defensible move when no safe move reaches the ceiling.
        return closestAbove;
    }
    private static Line line(ChessGame.Position root,String selected,String pv){
        Line result=new Line();
        if(pv==null||pv.isBlank())return result;
        String[] moves=pv.trim().split("\\s+");
        if(!selected.equals(moves[0]))return result;
        int original=balance(root,root.white);
        ChessGame.Position p=root;
        for(int i=0;i<Math.min(8,moves.length);i++){
            try{p=ChessGame.play(p,moves[i]);}
            catch(IllegalArgumentException ex){return new Line();}
            int delta=balance(p,root.white)-original;
            result.moves.add(moves[i]);
            if(i==1)result.afterReply=delta;
            if(i==2)result.afterFirstAnswer=delta;
            result.finalDelta=delta;
        }
        return result;
    }
    private static int balance(ChessGame.Position p,boolean white){
        int sum=0;
        for(char piece:p.board){
            int weight=switch(Character.toUpperCase(piece)){
                case 'P'->100; case 'N','B'->300; case 'R'->500; case 'Q'->900; default->0;
            };
            sum+=(Character.isUpperCase(piece)==white?weight:-weight);
        }
        return sum;
    }
}
