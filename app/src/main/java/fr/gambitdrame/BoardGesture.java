package fr.gambitdrame;

/** Gesture classification; coordinates and move legality remain in the board. */
final class BoardGesture {
    static final int CANCEL=0,TAP=1,DRAG=2;
    final int from;
    private final float startX,startY,threshold;
    private boolean dragged;
    BoardGesture(int from,float startX,float startY,float threshold){
        this.from=from;this.startX=startX;this.startY=startY;this.threshold=threshold;
    }
    void move(float x,float y){
        float dx=x-startX,dy=y-startY;
        if(dx*dx+dy*dy>=threshold*threshold)dragged=true;
    }
    boolean dragging(){return dragged;}
    int release(int to){
        if(from<0||to<0)return CANCEL;
        if(!dragged)return from==to?TAP:CANCEL;
        return from==to?CANCEL:DRAG;
    }
}
