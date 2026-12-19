package fr.gambitdrame;

/** 180° viewport transform, shared by drawing, hit-testing and annotations. */
final class BoardOrientation {
    private BoardOrientation(){}
    static int map(int square,boolean flipped){
        return square<0||square>=64?-1:flipped?63-square:square;
    }
    static char file(int column,boolean flipped){return (char)(flipped?'h'-column:'a'+column);}
    static char rank(int row,boolean flipped){return (char)(flipped?'1'+row:'8'-row);}
}
