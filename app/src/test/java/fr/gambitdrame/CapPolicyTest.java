package fr.gambitdrame;
import java.util.List;
import java.util.Map;
public final class CapPolicyTest {
    private static void eq(Object expected,Object actual){
        if(!expected.equals(actual))throw new AssertionError(expected+" != "+actual);
    }
    private static StockfishPrecision.Candidate c(String move,int cp){
        return new StockfishPrecision.Candidate(move,cp,0);
    }
    public static void main(String[] args){
        var start=ChessGame.fromFen(ChessGame.START);
        var ordinary=Map.of("d2d4","d2d4 d7d5","e2e4","e2e4 e7e5","c2c4","c2c4 e7e5","g2g4","g2g4 d7d5");
        var moves=List.of(c("d2d4",280),c("e2e4",240),c("c2c4",210),c("g2g4",-250));
        eq("d2d4",CapPolicy.choose(start,moves,null,ordinary).move.uci);
        eq("e2e4",CapPolicy.choose(start,moves,250,ordinary).move.uci);
        eq("d2d4",CapPolicy.choose(start,moves,250,30,ordinary).move.uci);
        eq("e2e4",CapPolicy.choose(start,moves,250,20,ordinary).move.uci);
        eq("d2d4",CapPolicy.choose(start,moves,null,20,ordinary).move.uci);
        eq("e2e4",CapPolicy.choose(start,moves,220,500,ordinary).move.uci);
        var over=CapPolicy.choose(start,moves,100,ordinary);
        eq("c2c4",over.move.uci);eq(true,over.over);
        var root=ChessGame.fromFen("q3k3/8/8/8/3Q4/8/8/4K3 w - - 0 1");
        var queen=List.of(c("d4d3",245),c("d4a4",210));
        var lines=Map.of("d4a4","d4a4 a8a4 e1d2 a4d4");
        var excluded=CapPolicy.choose(root,queen,220,lines);
        eq("d4d3",excluded.move.uci);eq(true,excluded.over);
        var tactical=ChessGame.fromFen("q3k3/8/8/8/3Q4/8/R7/4K3 w - - 0 1");
        var supported=CapPolicy.choose(tactical,List.of(c("d4d3",245),c("d4a4",233)),240,
            Map.of("d4a4","d4a4 a8a4 a2a1 e8d7 a1a4"));
        eq("d4a4",supported.move.uci);eq(true,supported.sacrifice);
        eq("a8a4",supported.expectedReply);
        var missing=CapPolicy.choose(root,List.of(c("d4d3",245),c("d4a4",233)),240,Map.of());
        eq("d4d3",missing.move.uci);
        var recapture=CapPolicy.choose(ChessGame.fromFen("q3k3/8/8/8/3Q4/8/R7/4K3 w - - 0 1"),
          List.of(c("d4d3",245),c("d4a4",233)),240,Map.of("d4a4","d4a4 a8a4 a2a4 e8d7"));
        eq(false,recapture.sacrifice);eq("d4a4",recapture.move.uci);
        System.out.println("CAP_POLICY_TESTS_OK");
    }
}
