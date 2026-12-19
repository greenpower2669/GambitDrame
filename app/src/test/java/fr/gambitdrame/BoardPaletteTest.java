package fr.gambitdrame;

public final class BoardPaletteTest {
    private static double lum(int c){
        double[] rgb={(c>>16&255)/255.0,(c>>8&255)/255.0,(c&255)/255.0};
        for(int i=0;i<rgb.length;i++)rgb[i]=rgb[i]<=.04045?rgb[i]/12.92:Math.pow((rgb[i]+.055)/1.055,2.4);
        return .2126*rgb[0]+.7152*rgb[1]+.0722*rgb[2];
    }
    private static void contrast(int a,int b,double min){
        double x=lum(a),y=lum(b);
        double value=(Math.max(x,y)+.05)/(Math.min(x,y)+.05);
        if(value<min)throw new AssertionError("contraste "+value+" < "+min);
    }
    public static void main(String[] args){
        for(boolean light:new boolean[]{false,true}){
            for(int marker=0;marker<4;marker++){
                boolean source=marker==1,dest=marker==2,selected=marker==3;
                int bg=BoardPalette.square(light,source,dest,selected);
                contrast(bg,BoardPalette.coordinate(light,source||dest||selected),4.5);
            }
            contrast(BoardPalette.pieceFill(light),BoardPalette.pieceOutline(light),10);
        }
        contrast(BoardPalette.square(true,false,false,false),
                 BoardPalette.square(false,false,false,false),4);
        if(BoardPalette.square(true,true,true,true)!=BoardPalette.square(false,false,false,true))
            throw new AssertionError("sélection prioritaire");
        if(BoardPalette.square(true,true,false,false)==BoardPalette.square(true,false,true,false))
            throw new AssertionError("distinguer origine et arrivée");
        System.out.println("BOARD_PALETTE_TESTS_OK");
    }
}
