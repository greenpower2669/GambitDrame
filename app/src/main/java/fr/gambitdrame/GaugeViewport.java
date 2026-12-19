package fr.gambitdrame;

/** Display-only transform: evaluation and ceiling retain their original meaning. */
final class GaugeViewport {
    private GaugeViewport(){}
    static double cut(double whiteFraction,boolean flipped){
        return flipped?whiteFraction:1-whiteFraction;
    }
    static double position(int whiteCp,boolean flipped){
        return cut(EvaluationScale.whiteFraction(whiteCp,null),flipped);
    }
    static int whiteCpAt(double position,boolean flipped){
        double f=Math.min(.979999,Math.max(.020001,flipped?position:1-position));
        return (int)Math.round(-240.0*Math.log(.96/(f-.02)-1));
    }
    static double unlimitedPosition(boolean flipped,boolean botWhite){
        return botWhite!=flipped?0:1;
    }
    static Integer ceilingAt(double position,boolean flipped,boolean botWhite){
        if(Math.abs(position-unlimitedPosition(flipped,botWhite))<.047)return null;
        int botCp=(botWhite?1:-1)*whiteCpAt(position,flipped);
        return 25*Math.max(0,Math.min(32,Math.round(botCp/25f)));
    }
}
