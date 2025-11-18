import java.sql.SQLOutput;

public class Main {
    public static void main(String[] args) {
        int[] tMove = new int[] {1,0,1,1};
        int[] gMove = new int[] {1,0,1,2};
        int[] aMove = new int[] {1,1,1,1};
        int[] bMove = new int[] {2,1,2,3};
        int[] position = new int[] {0,0};
        int k = 0;
        Area area = new Area(1000,1000,400,600,400,600);

        Character turtle = new Character("turtle", tMove, position, area);
        Character bee = new Character("bee", bMove, position,area);
        Character grasshopper = new Character("grasshopper", gMove, position,area);
        Character ant = new Character("ant", aMove, position,area);



        while ( bee.win == false && grasshopper.win == false && ant.win == false
                    && turtle.win == false ) {
            bee.movement();
            grasshopper.movement();
            ant.movement();
            turtle.movement();
            k++;
        }

        if (bee.win) {
            System.out.println("bee win za " + k + "hodov");
        } else if (grasshopper.win) {
            System.out.println("grasshopper win za " + k + "hodov");
        } else if (ant.win) {
            System.out.println("ant win za " + k + "hodov");
        } else {
            System.out.println("turtle win za " + k + " hodov");
        }

    }


}
