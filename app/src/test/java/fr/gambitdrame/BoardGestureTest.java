package fr.gambitdrame;
public final class BoardGestureTest {
    private static void eq(int a,int b){if(a!=b)throw new AssertionError(a+" != "+b);}
    public static void main(String[] args){
        BoardGesture tap=new BoardGesture(52,0,0,8);
        tap.move(3,4);
        eq(BoardGesture.TAP,tap.release(52));
        BoardGesture drag=new BoardGesture(52,0,0,8);
        drag.move(4,9);
        eq(BoardGesture.DRAG,drag.release(36));
        eq(BoardGesture.CANCEL,drag.release(-1));
        eq(BoardGesture.CANCEL,drag.release(52));
        BoardGesture outside=new BoardGesture(-1,0,0,8);
        outside.move(25,0);
        eq(BoardGesture.CANCEL,outside.release(36));
        System.out.println("BOARD_GESTURE_TESTS_OK");
    }
}
