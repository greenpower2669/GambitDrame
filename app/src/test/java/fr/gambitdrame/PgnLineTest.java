package fr.gambitdrame;
import java.util.List;
public final class PgnLineTest {
    private static void eq(Object a,Object b){if(!java.util.Objects.equals(a,b))throw new AssertionError(a+" != "+b);}
    public static void main(String[] args){
        var line=PgnLine.parse("[Event \"Test\"]\n1.e4 {note} e5 (1... c5 (1... e6)) 2.Nf3 Nc6 $1 3.Bb5 a6 ; comment\n4.Ba4 Nf6 5.O-O Be7 *");
        eq(List.of("e2e4","e7e5","g1f3","b8c6","f1b5","a7a6","b5a4","g8f6","e1g1","f8e7"),line.moves);
        eq("e7e5",line.recordedReply(line.positions.get(1),1));
        eq(null,line.recordedReply(ChessGame.play(line.positions.get(0),"d2d4"),1));
        eq(null,line.recordedReply(line.positions.get(0),100));
        var promo=PgnLine.parse("[SetUp \"1\"]\n[FEN \"4k3/P7/8/8/8/8/8/4K3 w - - 0 1\"]\n1.a8=Q+ *");
        eq("a7a8q",promo.moves.get(0));
        var mate=PgnLine.parse("1. f3 e5 2. g4 Qh4# 0-1");
        eq("d8h4",mate.moves.get(3));
        var disambiguation=PgnLine.parse("[FEN \"k7/8/8/8/8/8/8/KN3N2 w - - 0 1\"]\n1.Nbd2 *");
        eq("b1d2",disambiguation.moves.get(0));
        for(String bad:List.of("1.e4 e5 2.Ke4","1.e4 (1.d4","1.f3 e5 2.g4 Qh4# 0-1 1.e4")){
            boolean rejected=false;try{PgnLine.parse(bad);}catch(IllegalArgumentException ex){rejected=true;}
            eq(true,rejected);
        }
        System.out.println("PGN_LINE_TESTS_OK");
    }
}
