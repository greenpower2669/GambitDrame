package fr.gambitdrame;
public final class BoardOrientationTest {
    private static void eq(int want,int got){if(want!=got)throw new AssertionError(want+" != "+got);}
    public static void main(String[] args){
        eq(0,BoardOrientation.map(0,false));
        eq(63,BoardOrientation.map(0,true));
        eq(4,BoardOrientation.map(59,true)); // black king e8 reaches the bottom
        eq(52,BoardOrientation.map(11,true)); // e2 is the matching touch target
        for(int i=0;i<64;i++)eq(i,BoardOrientation.map(BoardOrientation.map(i,true),true));
        eq('h',BoardOrientation.file(0,true));eq('a',BoardOrientation.file(7,true));
        eq('1',BoardOrientation.rank(0,true));eq('8',BoardOrientation.rank(7,true));
        System.out.println("BOARD_ORIENTATION_TESTS_OK");
    }
}
