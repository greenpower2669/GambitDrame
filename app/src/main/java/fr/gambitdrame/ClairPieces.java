package fr.gambitdrame;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;

/** Six original silhouettes with matching internal details in both colors. */
final class ClairPieces {
    private static final String TYPES="PNBRQK";
    private static final Path[] SHAPES=new Path[6], DETAILS=new Path[6];
    static {
        for(int i=0;i<6;i++){SHAPES[i]=new Path();DETAILS[i]=new Path();}
        Path p=SHAPES[0];
        p.moveTo(20,80);p.lineTo(27,69);p.lineTo(37,66);p.quadTo(44,55,43,43);
        p.cubicTo(24,34,32,14,50,14);p.cubicTo(68,14,76,34,57,43);
        p.quadTo(57,56,63,66);p.lineTo(73,69);p.lineTo(80,80);p.close();
        p=SHAPES[1];
        p.moveTo(16,80);p.lineTo(25,65);p.quadTo(36,55,37,48);p.lineTo(22,51);
        p.lineTo(16,44);p.lineTo(38,23);p.lineTo(43,10);p.lineTo(55,20);
        p.cubicTo(79,24,82,43,75,68);p.lineTo(84,80);p.close();
        DETAILS[1].moveTo(41,32);DETAILS[1].lineTo(47,30);
        DETAILS[1].moveTo(56,29);DETAILS[1].quadTo(69,43,63,59);
        p=SHAPES[2];
        p.moveTo(20,80);p.lineTo(28,66);p.lineTo(43,62);p.lineTo(44,53);
        p.cubicTo(16,40,44,19,50,10);p.cubicTo(56,19,84,40,56,53);
        p.lineTo(57,62);p.lineTo(72,66);p.lineTo(80,80);p.close();
        DETAILS[2].moveTo(55,22);DETAILS[2].lineTo(45,40);
        p=SHAPES[3];
        p.moveTo(18,80);p.lineTo(26,67);p.lineTo(35,63);p.lineTo(39,44);p.lineTo(25,38);
        p.lineTo(25,18);p.lineTo(36,18);p.lineTo(36,27);p.lineTo(44,27);p.lineTo(44,18);
        p.lineTo(56,18);p.lineTo(56,27);p.lineTo(64,27);p.lineTo(64,18);p.lineTo(75,18);
        p.lineTo(75,38);p.lineTo(61,44);p.lineTo(65,63);p.lineTo(74,67);p.lineTo(82,80);p.close();
        DETAILS[3].moveTo(34,37);DETAILS[3].lineTo(66,37);
        p=SHAPES[4];
        p.moveTo(16,80);p.lineTo(23,66);p.lineTo(34,61);p.lineTo(16,24);p.lineTo(36,35);
        p.lineTo(39,16);p.lineTo(50,30);p.lineTo(61,16);p.lineTo(64,35);p.lineTo(84,24);
        p.lineTo(66,61);p.lineTo(77,66);p.lineTo(84,80);p.close();
        DETAILS[4].moveTo(36,55);DETAILS[4].lineTo(64,55);
        p=SHAPES[5];
        p.moveTo(17,80);p.lineTo(25,65);p.lineTo(35,61);p.lineTo(37,54);
        p.cubicTo(9,43,28,21,44,34);p.lineTo(44,24);p.lineTo(35,24);p.lineTo(35,17);
        p.lineTo(44,17);p.lineTo(44,8);p.lineTo(56,8);p.lineTo(56,17);p.lineTo(65,17);
        p.lineTo(65,24);p.lineTo(56,24);p.lineTo(56,34);p.cubicTo(72,21,91,43,63,54);
        p.lineTo(65,61);p.lineTo(75,65);p.lineTo(83,80);p.close();
        DETAILS[5].moveTo(50,35);DETAILS[5].lineTo(50,51);
        for(Path d:DETAILS){d.moveTo(31,72);d.lineTo(69,72);}
    }
    private ClairPieces(){}
    static void draw(Canvas c,char piece,float left,float top,float cell,Paint p){
        int index=TYPES.indexOf(Character.toUpperCase(piece));
        if(index<0)return;
        boolean light=Character.isUpperCase(piece);
        c.save();c.translate(left+cell*.025f,top+cell*.065f);
        c.scale(cell*.0095f,cell*.0095f);
        p.setStrokeJoin(Paint.Join.ROUND);
        p.setStrokeCap(Paint.Cap.ROUND);
        p.setStyle(Paint.Style.FILL);p.setColor(0x44302014);
        c.save();c.translate(2,4);c.drawPath(SHAPES[index],p);c.restore();
        p.setColor(BoardPalette.pieceFill(light));
        c.drawPath(SHAPES[index],p);
        p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(3.2f);
        p.setColor(BoardPalette.pieceOutline(light));
        c.drawPath(SHAPES[index],p);
        p.setStrokeWidth(3.1f);
        p.setColor(BoardPalette.pieceDetail(light));
        c.drawPath(DETAILS[index],p);
        c.restore();p.setStyle(Paint.Style.FILL);
    }
}
