package fr.gambitdrame;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Validates the main line locally; no remote PGN parser or speculative moves. */
final class PgnLine {
    private static final Pattern HEADER=Pattern.compile("(?m)^\\s*\\[([A-Za-z0-9_]+)\\s+\"((?:\\\\.|[^\"\\\\])*)\"\\s*\\]\\s*$");
    private static final Pattern SAN=Pattern.compile("^([KQRBN]?)([a-h]?)([1-8]?)(x?)([a-h][1-8])(?:=?([QRBN]))?$");
    final List<ChessGame.Position> positions;
    final List<String> moves;
    final String result;
    private PgnLine(List<ChessGame.Position> p,List<String> m,String r){
        positions=List.copyOf(p);moves=List.copyOf(m);result=r;
    }
    static PgnLine parse(String pgn){
        if(pgn==null||pgn.isBlank()||pgn.length()>120_000)
            throw new IllegalArgumentException("Coller un PGN de 120 000 caractères maximum.");
        String source=pgn.replace("\ufeff","");
        Matcher tags=HEADER.matcher(source);
        String fen=ChessGame.START,result="*";
        int fenTags=0,resultTags=0;
        while(tags.find()){
            if(tags.group(1).equalsIgnoreCase("FEN")){
                if(++fenTags>1)throw new IllegalArgumentException("Importer une seule partie à la fois.");
                fen=tags.group(2);
            }
            if(tags.group(1).equalsIgnoreCase("Result")){
                if(++resultTags>1)throw new IllegalArgumentException("Importer une seule partie à la fois.");
                result=tags.group(2);
            }
        }
        String movetext=flatten(tags.replaceAll(" ")).replaceAll("\\$\\d+"," ")
            .replaceAll("(?<![A-Za-z0-9])\\d+\\.(?:\\.\\.)?"," ");
        List<ChessGame.Position> positions=new ArrayList<>();
        List<String> moves=new ArrayList<>();
        ChessGame.Position p=ChessGame.fromFen(fen);
        positions.add(p);
        boolean ended=false;
        for(String t:movetext.trim().split("\\s+")){
            if(t.isBlank()||t.equals("...")||t.equalsIgnoreCase("e.p."))continue;
            if(ended)throw new IllegalArgumentException("Coups présents après le résultat.");
            if(t.matches("1-0|0-1|1/2-1/2|\\*")){ended=true;result=t;continue;}
            if(moves.size()>=750)throw new IllegalArgumentException("Partie limitée à 750 demi-coups.");
            ChessGame.Move m=resolve(p,t,moves.size());
            p=ChessGame.apply(p,m);moves.add(m.uci());positions.add(p);
        }
        if(moves.isEmpty())throw new IllegalArgumentException("Aucun coup dans ce PGN.");
        return new PgnLine(positions,moves,result);
    }
    String recordedReply(ChessGame.Position p,int ply){
        if(ply<0||ply>=moves.size()||!positions.get(ply).repetitionKey().equals(p.repetitionKey()))
            return null;
        return moves.get(ply);
    }
    private static String flatten(String source){
        StringBuilder s=new StringBuilder();boolean comment=false,line=false;
        int nested=0;
        for(int i=0;i<source.length();i++){
            char c=source.charAt(i);
            if(line){if(c=='\n'){line=false;s.append(' ');}continue;}
            if(comment){if(c=='}'){comment=false;s.append(' ');}continue;}
            if(c==';'){line=true;continue;}
            if(c=='{'){comment=true;s.append(' ');continue;}
            if(c=='('){nested++;s.append(' ');continue;}
            if(c==')'){if(--nested<0)throw new IllegalArgumentException("Parenthèse inattendue.");s.append(' ');continue;}
            if(nested==0)s.append(c);
        }
        if(comment||nested!=0)throw new IllegalArgumentException("Commentaire ou variante non fermée.");
        return s.toString();
    }
    private static ChessGame.Move resolve(ChessGame.Position p,String token,int ply){
        String normalized=token.replace('0','O').replaceAll("[!?]+$","");
        boolean mate=normalized.endsWith("#"),check=mate||normalized.endsWith("+");
        String raw=normalized.replaceAll("[+#]+$","");
        List<ChessGame.Move> legal=ChessGame.legal(p), match=new ArrayList<>();
        if(raw.equals("O-O")||raw.equals("O-O-O")){
            int delta=raw.equals("O-O")?2:-2;
            for(var m:legal)if(Character.toUpperCase(p.board[m.from])=='K'&&m.to-m.from==delta)match.add(m);
        }else if(raw.matches("[a-h][1-8][a-h][1-8][qrbnQRBN]?")){
            for(var m:legal)if(m.uci().equalsIgnoreCase(raw))match.add(m);
        }else{
            Matcher q=SAN.matcher(raw);
            if(!q.matches())throw bad(token,ply);
            char kind=q.group(1).isEmpty()?'P':q.group(1).charAt(0);
            String file=q.group(2),rank=q.group(3);
            boolean capture=!q.group(4).isEmpty();
            int to=ChessGame.square(q.group(5));
            char promotion=q.group(6)==null?0:q.group(6).charAt(0);
            for(var m:legal){
                if(m.to!=to||Character.toUpperCase(p.board[m.from])!=kind||
                    Character.toUpperCase(m.promotion)!=promotion)continue;
                String from=ChessGame.squareName(m.from);
                if(!file.isEmpty()&&from.charAt(0)!=file.charAt(0))continue;
                if(!rank.isEmpty()&&from.charAt(1)!=rank.charAt(0))continue;
                boolean takes=p.board[m.to]!='.'||(kind=='P'&&m.to==p.ep&&m.from%8!=m.to%8);
                if(capture==takes)match.add(m);
            }
        }
        if(match.size()!=1)throw bad(token,ply);
        ChessGame.Move m=match.get(0);
        if(check){
            var after=ChessGame.apply(p,m);
            if(!ChessGame.inCheck(after,after.white)||(mate&&!ChessGame.legal(after).isEmpty()))
                throw bad(token,ply);
        }
        return m;
    }
    private static IllegalArgumentException bad(String token,int ply){
        return new IllegalArgumentException("Coup "+(ply/2+1)+" ("+token+") illégal, ambigu ou non reconnu.");
    }
}
