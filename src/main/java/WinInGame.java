public class WinInGame {

    private int x,y;
    private int win_x1;
    private int win_x2;
    private int win_y1;
    private int win_y2;

    public boolean isWin() {
        if ( x <= win_x2 && x >= win_x1 && y >= win_y1 && y <= win_y2 )   {
            return true;
        }
        return false;
    }
}
