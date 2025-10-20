public class Bishop {
    private String name;
    private Color color;
    private char column;
    private int row;

    public Bishop() { 

    }

    public Bishop(Color color, char column, int row) {
        this.name = "BISHOP";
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

    public void bishopValid(char targetX, int targetY){

        int changeInX = Math.abs(column - targetX);
        int changeInY = Math.abs(row - targetY);
        
        if (changeInX == changeInY){
            System.out.println("Bishop at "+column+","+row+" can move to "+targetX+","+targetY);
        }else{
            System.out.println("Bishop at "+column+","+row+" can NOT move to "+targetX+","+targetY);
        }
    } 

    // toString method to print state
    @Override 
    public String toString() {
        return String.format("%s %s at %c%d", color, name, column, row);
    }
}
