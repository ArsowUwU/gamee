import java.util.Random;

public class Character {
    Area area;
    int maxX;
    int maxY;
    int winx1;
    int winx2;
    int winy2;
    int winy1;
    public String name;
    //*     0 - left, 1 - up, 2 - right, 3 - down \ [x,y]
    public int[] move = new int[4];
    public boolean win = false;
    public int[] pos = new int[2];


    public Character(String name, int[] move, int[] pos, Area area) {
        this.name = name;
        this.move = move;
        this.pos = new int[] {pos[0], pos[1]};
        this.area = area;
        this.maxX = area.x;
        this.maxY = area.y;
        this.winx1 = area.win_x1;
        this.winx2 = area.win_x2;
        this.winy1 = area.win_y1;
        this.winy2 = area.win_y2;
    }

    public int[] movement() {
        int x = pos[0]; int y = pos[1];
        Random random = new Random();
        int type = random.nextInt(findZero(move));
        switch (type) {
            case 0:
                x = Math.max(x - move[0], 0); break;
            case 1:
                y = Math.max(y - move[1], 0); break;
            case 2:
                x = Math.min(x + move[0], maxX);break;
            case 3:
                y = Math.min(y + move[1], maxY); break;
        }

        pos[0] = x; pos[1] = y;

        if (x >= winx1 && x <= winx2 && winy1 <= y && y <= winy2) {
            win = true;
        }
        return new int[] {x,y};
    }

    private int findZero(int[] x) {
        int count = 3;
        for (int i = 0; i < x.length; i++) {
            if (x[i] == 0) {
                count--;
            }
        }
        return count;
    }
}
