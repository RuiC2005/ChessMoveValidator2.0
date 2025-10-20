/* Authors
 * - Luis Mendez
 * - Rui Camou
 * - Ever Martinez
 * 
 * Description
 * - user is allowed to select a piece and set its initial position, then user sets target position.
 *   The system lets the user know if target position is valid or invalid. User is prompted to verify another 
 *   target position using the same original position. User will also be prompted to select a different piece (start again).
 */

 import java.util.Scanner;

 public class Team10_Lab2 {
     public static void main(String[] args) {
 
         Scanner scanner = new Scanner(System.in); // one scanner for all input
         boolean chooseAnotherPiece = true;
 
         while (chooseAnotherPiece) {
 
             Pawn pawn = new Pawn();
             Rook rook = new Rook();
             Knight knight = new Knight();
             Bishop bishop = new Bishop();
             Queen queen = new Queen();
             King king = new King();
 
             // ===== piece name =====
             Name name = null;
             while (name == null) {
                 System.out.println("Enter a piece name (Pawn, Rook, Knight, Bishop, Queen, King): ");
                 String pieceName = scanner.nextLine().trim().toUpperCase();
                 try {
                     name = Name.valueOf(pieceName);
                 } catch (IllegalArgumentException e) {
                     System.out.println("Invalid piece. Please type one of: Pawn, Rook, Knight, Bishop, Queen, King.");
                 }
             }
 
             // ===== color =====
             Color color = null;
             while (color == null) {
                 System.out.println("Enter the color (White or Black): ");
                 String colorIn = scanner.nextLine().trim().toUpperCase();
                 try {
                     color = Color.valueOf(colorIn);
                 } catch (IllegalArgumentException e) {
                     System.out.println("Invalid color. Please enter White or Black.");
                 }
             }
 
             // ===== starting position =====
             char posX = 'z';
             int posY = -1;
             boolean inputNotValid = true;
 
             while (inputNotValid) {
                 System.out.println("Enter the piece's position (e.g., a,1): ");
                 String positionString = scanner.nextLine().trim();
 
                 try {
                     String[] parameters = positionString.split(",");
                     if (parameters.length != 2) throw new IllegalArgumentException();
 
                     char col = Character.toLowerCase(parameters[0].trim().charAt(0));
                     int row = Integer.parseInt(parameters[1].trim());
 
                     if (!ChessBoard.withinChessboard(col, row)) {
                         System.out.println("Invalid position. Use a–h for column and 1–8 for row (example: a,1).");
                     } else {
                         posX = col;
                         posY = row;
                         inputNotValid = false;
                     }
                 } catch (Exception e) {
                     System.out.println("Invalid input format. Please enter like a,1 with a–h and 1–8 (example: d,4).");
                 }
             }
 
             // ===== create selected piece =====
             switch (name) {
                 case PAWN:
                     pawn = new Pawn(color, posX, posY);
                     System.out.println(pawn.toString());
                     break;
                 case ROOK:
                     rook = new Rook(color, posX, posY);
                     System.out.println(rook.toString());
                     break;
                 case KNIGHT:
                     knight = new Knight(color, posX, posY);
                     System.out.println(knight.toString());
                     break;
                 case BISHOP:
                     bishop = new Bishop(color, posX, posY);
                     System.out.println(bishop.toString());
                     break;
                 case QUEEN:
                     queen = new Queen(color, posX, posY);
                     System.out.println(queen.toString());
                     break;
                 case KING:
                     king = new King(color, posX, posY);
                     System.out.println(king.toString());
                     break;
             }
 
             // ===== targets loop =====
             boolean verifyAnotherTarget = true;
 
             while (verifyAnotherTarget) {
 
                 boolean invalidInput = true;
                 char targetX = 'z';
                 int targetY = -1;
 
                 while (invalidInput) {
                     System.out.println("Enter the target position (e.g., d,4): ");
                     String targetString = scanner.nextLine().trim();
 
                     try {
                         String[] parametersTarget = targetString.split(",");
                         if (parametersTarget.length != 2) throw new IllegalArgumentException();
 
                         char col = Character.toLowerCase(parametersTarget[0].trim().charAt(0));
                         int row = Integer.parseInt(parametersTarget[1].trim());
 
                         boolean sameAsInitial = (posX == col) && (posY == row);
 
                         if (!ChessBoard.withinChessboard(col, row) || sameAsInitial) {
                             System.out.println("Invalid target. Use a–h and 1–8, and it must differ from the start (example: e,5).");
                         } else {
                             targetX = col;
                             targetY = row;
                             invalidInput = false;
                         }
                     } catch (Exception e) {
                         System.out.println("Invalid input format. Please enter like a,1 with a–h and 1–8 (example: d,4).");
                     }
                 }
 
                 // validate the move
                 switch (name) {
                     case PAWN:
                         pawn.pawnValid(targetX, targetY);
                         break;
                     case ROOK:
                         rook.rookValid(targetX, targetY);
                         break;
                     case KNIGHT:
                         knight.knightValid(targetX, targetY);
                         break;
                     case BISHOP:
                         bishop.bishopValid(targetX, targetY);
                         break;
                     case QUEEN:
                         queen.queenValid(targetX, targetY);
                         break;
                     case KING:
                         king.kingValid(targetX, targetY);
                         break;
                 }
 
                 // ask for another target
                 System.out.println("Would you like to choose a new target? (yes/no)");
                 String response = scanner.nextLine().trim().toUpperCase();
                 verifyAnotherTarget = response.equals("YES");
             }
 
             // ask for another piece
             System.out.println("Would you like to choose a new piece? (yes/no)");
             String response = scanner.nextLine().trim().toUpperCase();
             chooseAnotherPiece = response.equals("YES");
         }
 
         // scanner.close(); // optional: omit if your environment reuses System.in
     }
 }
 