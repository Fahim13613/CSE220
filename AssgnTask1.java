    //Assignment Task 01: Row Rotation Policy
    class AssgnTask1{

    public static Integer rowRotation(Integer examWeek, String[][] matrix) {

        int rows = matrix.length;
        int cols = matrix[0].length;
        int rotation = (examWeek-1) %rows; 

        if (rotation>0) {
            String[][] rotated= new String[rows][cols];
            for (int i = 0; i < rows; i++) {
                int newIndex= (i + rotation) % rows;
                rotated[newIndex] = matrix[i];
            }
            matrix = rotated;
        }
        for (String[] row : matrix) {
            for (String seat : row) {
            
                if (seat.length() == 1)
                    System.out.print("| " + seat + "  "); 
                else
                    System.out.print("| " + seat + " ");  
            }
            System.out.println("| ");
        }
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (matrix[i][j].equals("AA")) {
                    return i + 1; 
                }
            }
        }

        return -1; 
    }



        //DO NOT CHANGE ANY DRIVER CODE BELOW THIS LINE
        public static void main(String[] args){
            String[][] seatStatus = {
                    {"A" , "B"  , "C"  , "D"  , "E"},
                    {"F" , "G"  , "H"  , "I"  , "J"},
                    {"K" , "L"  , "M"  , "N"  , "O"},
                    {"P" , "Q"  , "R"  , "S"  , "T"},
                    {"U" , "V"  , "W"  , "X"  , "Y"},
                    {"Z" , "AA" , "BB" , "CC" , "DD"}
            };
            System.out.println("Given Seat Status: ");
            Arr.print2D(seatStatus);
            
            System.out.println("\nExpected Output:");
            System.out.println("| U  | V  | W  | X  | Y  | ");
            System.out.println("| Z  | AA | BB | CC | DD | ");
            System.out.println("| A  | B  | C  | D  | E  | ");
            System.out.println("| F  | G  | H  | I  | J  | ");
            System.out.println("| K  | L  | M  | N  | O  | ");
            System.out.println("| P  | Q  | R  | S  | T  | ");
            System.out.println("Your friend AA will be on row 2");
            
            System.out.print("\nYour Output:\n");
            Integer examWeek = 3;
            //This following should print modified seat status after rotation and return the current exam week
            Integer rowNumber = rowRotation( examWeek, seatStatus );
            //The following should print Your friend AA will be on row 2
            System.out.println("Your friend AA will be on row "+rowNumber);
        }
    }
