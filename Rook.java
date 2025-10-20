public class Rook {
    private String name;
    private Color color;
    private char column;
    private int row;

    public Rook() { 

    }

    public Rook(Color color, char column, int row) {
        this.name = "ROOK";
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
    public void rookValid(char targetX, int targetY){
        if ((column == targetX) || (row == targetY)){
            System.out.println("Rook at "+column+","+row+" can move to "+targetX+","+targetY);
        }else{
            System.out.println("Rook at "+column+","+row+" can NOT move to "+targetX+","+targetY);
        }
    }

    // toString method to print state
    @Override 
    public String toString() {
        return String.format("%s %s at %c%d", color, name, column, row);
    }
}
