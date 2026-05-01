import java.util.ArrayList;
import java.util.Scanner;

public class CartesianMain {
    public static void main(String[] args) {
        ArrayList<String> setA = new ArrayList<String>();
        ArrayList<String> setB = new ArrayList<String>();
        
        System.out.println("Hello, this program makes the power set of the set you enter."+
                "To begin, first say how many elements will be in the set, then the elements of the set.");
        System.out.println("How many elements are in your first set?");
        Scanner keyInput = new Scanner(System.in);
        int setLength = keyInput.nextInt();
        String eatInput = keyInput.nextLine();
        
        ArrayList<String> elements1 = new ArrayList<>();
        ArrayList<String> elements2 = new ArrayList<>();
        for (int i = 0; i < setLength; i++) {
            System.out.println("Please enter the value of set member " +(i+1));
            String tmpMember = keyInput.nextLine();
            elements1.add(tmpMember);
        }
        
        System.out.println("How many elements are in your second set?");
        int setLength2 = keyInput.nextInt();
        String eat2Input = keyInput.nextLine();

        for (int j = 0; j < setLength2; j++) {
        System.out.println("Please enter the value of set member " +(j+1));
        String tmpMember = keyInput.nextLine();
        elements2.add(tmpMember);
        }

        CartesianController.cartesianProduct(elements1, elements2);
    }
    
}

