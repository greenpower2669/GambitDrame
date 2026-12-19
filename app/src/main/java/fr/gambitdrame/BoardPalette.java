package fr.gambitdrame;

/** Original, familiar green/cream palette. No web assets required. */
final class BoardPalette {
    private BoardPalette(){}
    static int square(boolean light,boolean source,boolean dest,boolean selected){
        if(selected)return 0xfff8cc56;
        if(dest)return 0xffd9d36b;
        if(source)return 0xfff4e09e;
        return light?0xffebecd2:0xff597442;
    }
    static int coordinate(boolean light,boolean highlighted){
        return highlighted?0xff28351d:light?0xff304623:0xfffff9e7;
    }
    static int pieceFill(boolean white){return white?0xfffff9ec:0xff232720;}
    static int pieceOutline(boolean white){return white?0xff20251b:0xfffff5dd;}
    static int pieceDetail(boolean white){return white?0xff4b4d3e:0xffd9ccb0;}
}
