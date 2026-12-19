package fr.gambitdrame;
public final class GaugeViewportTest {
    private static void near(double a,double b){
        if(Math.abs(a-b)>0.000001)throw new AssertionError(a+" != "+b);
    }
    private static void eq(Object a,Object b){
        if(!java.util.Objects.equals(a,b))throw new AssertionError(a+" != "+b);
    }
    public static void main(String[] args){
        near(.25,GaugeViewport.cut(.75,false));near(.75,GaugeViewport.cut(.75,true));
        for(boolean flip:new boolean[]{false,true}){
            for(int cp:new int[]{-850,-400,-25,0,25,400,850})
                eq(cp,GaugeViewport.whiteCpAt(GaugeViewport.position(cp,flip),flip));
            for(boolean botWhite:new boolean[]{false,true}){
                for(int cap=0;cap<=800;cap+=25){
                    int whiteCp=botWhite?cap:-cap;
                    eq(cap,GaugeViewport.ceilingAt(GaugeViewport.position(whiteCp,flip),flip,botWhite));
                }
                boolean top=botWhite!=flip;
                near(top?0:1,GaugeViewport.unlimitedPosition(flip,botWhite));
                eq(null,GaugeViewport.ceilingAt(top?.01:.99,flip,botWhite));
                eq(0,GaugeViewport.ceilingAt(top?.99:.01,flip,botWhite));
            }
        }
        near(.06,GaugeViewport.cut(.94,false));near(.94,GaugeViewport.cut(.94,true));
        System.out.println("GAUGE_VIEWPORT_TESTS_OK");
    }
}
