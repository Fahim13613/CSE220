//Assignment Task 03: Game Arena
class AssgnTask3 {

    public static void playGame( Integer[][] arena ){

                    Integer rows = arena.length;
                    Integer cols = arena[0].length;
                    Integer totalPoints=0;
                    Integer [][] directions={-1,0},{1,0},{0, -1}, {0, 1};
                    for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
        if(arena[i][j]%50==0&&arena[i][j]!=0){
        int playerPoints=0;
        for(int[] dir: directions){
            int newRow=i+dir[0];
            int newCol=j+dir[1];
            if (newRow >= 0 && newRow < rows && newCol >= 0 && newCol < cols) {
                                if (arena[newRow][newCol] == 2) {
                                    playerPoints += 2;
                                }
                            }                                  

        }
        totalPoints+=playerPoints;

        }
                
            }

                    }
                    System.out.println("Points gained : " +totalPoints );
                    if(totalPoints>=10){
System.out.println("Your team has survived the game");

                    }
                    else{
                        System.out.println("Your team is out .");
                    }
                }

    // DO NOT CHANGE ANY DRIVER CODE BELOW THIS LINE
    public static void main(String[] args) {
        Integer[][] arena = {
                { 0, 2, 2, 0 },
                { 50, 1, 2, 0 },
                { 2, 2, 2, 0 },
                { 1, 100, 2, 0 }
        };
        System.out.println("Given Arena: ");
        Arr.print2D(arena);

        System.out.println("\nExpected Output:");
        System.out.print("Points Gained: 6. Your team is out.\n");

        System.out.print("\nYour Output:\n");
        playGame(arena);

        System.out.print("\n======================\n");

        Integer[][] arena1 = {
                { 0, 2, 2, 0, 2 },
                { 1, 50, 2, 1, 100 },
                { 2, 2, 2, 0, 2 },
                { 0, 200, 2, 0, 0 }
        };
        System.out.println("\nGiven Arena: ");
        Arr.print2D(arena1);

        System.out.println("\nExpected Output:");
        System.out.print("Points Gained: 14. Your team has survived the game.\n");

        System.out.print("\nYour Output:\n");
        playGame(arena1);
    }
}
