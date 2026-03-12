import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        char[][] polja = new char[3][3];
        Scanner sc = new Scanner(System.in);
        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++){
                System.out.print(polja[i][j] + " ");
            }
            System.out.println();
        }
        do{
            System.out.println("Na redu je križić!");
            int red = redak(sc);
            int stup = stupac(sc);
            if (polja[red][stup] == ' '){
                polja[red][stup] = 'X';
            }
            else{
                continue;
            }
            System.out.println("Na redu je kružić!");
            red = redak(sc);
            stup = stupac(sc);
            if (polja[red][stup] == ' '){
                polja[red][stup] = 'O';
            }
            else{
                continue;
            }
            if ((polja[0][0]=='X' && polja[1][0]=='X' && polja[2][0]=='X') || (polja[0][1]=='X' && polja[0][2]=='X' && polja[0][0]=='X') || (polja[0][0]=='X' && polja[1][1]=='X' && polja[2][2]=='X') || (polja[0][2]=='X' && polja[1][1]=='X' && polja[2][0]=='X') || (polja[1][0]=='X' && polja[1][1]=='X' && polja[1][2]=='X') || (polja[2][0]=='X' && polja[2][1]=='X' && polja[2][2]=='X')){
                System.out.println("Pobijednik je križić!");
                break;
            }
            else if ((polja[0][0]=='O' && polja[1][0]=='O' && polja[2][0]=='O') || (polja[0][1]=='O' && polja[0][2]=='O' && polja[0][0]=='O') || (polja[0][0]=='O' && polja[1][1]=='O' && polja[2][2]=='O') || (polja[0][2]=='O' && polja[1][1]=='O' && polja[2][0]=='O') || (polja[1][0]=='O' && polja[1][1]=='O' && polja[1][2]=='O') || (polja[2][0]=='O' && polja[2][1]=='O' && polja[2][2]=='O')){
                System.out.println("Pobijednik je kružić!");
                break;
            }
            else System.out.println("Neriješeno!");
        }while(true);
    }

    private static int redak(Scanner sc){
        System.out.print("Izaberi redak (1, 2, 3): ");
        int broj = sc.nextInt();
        if ((broj-1) < 0 || (broj-1) > 2){
            return -1;
        }
        else if(!sc.hasNextInt()){
            return -1;
        }
        else {
            return broj;
        }
    }
    private static int stupac(Scanner sc){
        System.out.print("Izaberi stupac (1, 2, 3): ");
        int broj = sc.nextInt();
        if ((broj-1) < 0 || (broj-1) > 2){
            return -1;
        }
        else if(!sc.hasNextInt()){
            return -1;
        }
        else {
            return broj;
        }
    }
}
