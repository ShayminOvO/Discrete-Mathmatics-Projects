import java.util.HashSet; 

import java.util.Scanner;

public class Project1
{
    public static void main (String[] args)
    {
        Scanner scan = new Scanner(System.in);
    
    System.out.print("Enter the size of set A: ");
    int set_a = scan.nextInt();
    
    System.out.println("Enter the values for set A: ");
    int[] a = new int[set_a];
 
        for (int i = 0; i < set_a; i++) {
            a[i]= scan.nextInt();
            }
            
        
    System.out.print("\nEnter the size of set B: ");
    int set_b = scan.nextInt();
    
    System.out.println("Enter the values for set B: ");
    int[] b = new int[set_b];
        for (int i = 0; i < set_b; i++) {
            b[i]= scan.nextInt();
            }
    
    
    System.out.println("\nThe the values for set A are: ");
        for (int i = 0; i < set_a; i++) {
           
            System.out.print(a[i]+ " ");
        }
        
        System.out.println("\nThe the values for set B are: ");
        for (int i = 0; i < set_b; i++) {
           
            System.out.print(b[i]+ " ");
        }
    }
}   