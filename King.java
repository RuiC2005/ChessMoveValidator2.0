public class King {
    private String name;
    private Color color;
    private char column;
    private int row;

    public King() { 

    }

    public King(Color color, char column, int row) {
        this.name = "KING";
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

    // Check ifValid move method (use logic from lab 1)


    public void kingValid(char targetX, int targetY){
        int changeInX = Math.abs(column - targetX);
        int changeInY = Math.abs(row - targetY);
        // is change in x/y is equal to or less than 1, move is valid
        if (changeInX <= 1 && changeInY <= 1){
            System.out.println("King at "+column+","+row+" can move to "+targetX+","+targetY);
        }else{
            System.out.println("King at "+column+","+row+" can NOT move to "+targetX+","+targetY);
        }
    }

    // toString method to print state
    @Override 
    public String toString() {
        return String.format("%s %s at %c%d", color, name, column, row);
    }
}
