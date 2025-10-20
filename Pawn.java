public class Pawn {
    private String name;
    private Color color;
    private char column;
    private int row;

    public Pawn() { 

    }

    public Pawn(Color color, char column, int row) {
        this.name = "PAWN";
        this.color = color;
        this.column = column;
        this.row = row;
    }

    public Color getColor() { 
        return color; 
    }
    public char getColumn() { 
        return column; 
    }
    public int getRow() { 
        return row; 
    }

    public void setColumn(char column) { 
        this.column = column; 
    }
    public void setRow(int row) { 
        this.row = row;
     }

    // Put check ifValid move method here (use the logic from lab 1)
    public void pawnValid(char targetX, int targetY) {
        int changeInX = column - targetX;
        int changeInY = row - targetY;

        if (changeInX != 0){
            System.out.println("Pawn at "+column+","+row+" can NOT move to "+targetX+","+targetY);
        }
        else if ((color == Color.BLACK && changeInY == 1) || (color == Color.WHITE && changeInY == -1)){
            System.out.println("Pawn at "+column+","+row+" can move to "+targetX+","+targetY);
        }
        else{
            System.out.println("Pawn at "+column+","+row+" can NOT move to "+targetX+","+targetY);
        }

    }

    // toString method to print state
    @Override 
    public String toString() {
        return String.format("%s %s at %c%d", color, name, column, row);
    }
}
