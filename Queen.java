public class Queen {
    private String name;
    private Color color;
    private char column;
    private int row;

    public Queen() { }

    public Queen(Color color, char column, int row) {
        this.name = "QUEEN";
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
    public void queenValid(char targetX, int targetY){
        int changeInX = Math.abs(column - targetX);
        int changeInY = Math.abs(row - targetY);

        if ((column == targetX) || (row == targetY) || (changeInX == changeInY)){
            System.out.println("Queen at "+column+","+row+" can move to "+targetX+","+targetY);
        }else{
            System.out.println("Queen at "+column+","+row+" can NOT move to "+targetX+","+targetY);
        }
    }
    

    // toString method to print state
    @Override 
    public String toString() {
        return String.format("%s %s at %c%d", color, name, column, row);
    }
}
