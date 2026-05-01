import java.util.*;
import java.util.Scanner;
import java.util.ArrayList;
public class ArrayContainer
{
  
    static ArrayList<Integer> intersection(int[] a, int[] b) {
        ArrayList<Integer> res = new ArrayList<>();
        int i = 0;
        int j = 0;
        while (i < a.length && j < b.length) {
            if (a[i] < b[j]) {
                i++;
            } 
            else if (a[i] > b[j]) {
                j++;
            } 
            else {
                res.add(a[i]);
                i++; 
                j++;
            }
        }
        return res;
    }
    static ArrayList<Integer> union(int[] a, int[] b) {
        ArrayList<Integer> uni = new ArrayList<>();
        int x=0, y=0;
        while(x<a.length && y <b.length)
        {
            if (a[x]<b[y])
            {
                System.out.print(a[x]+ "");
                x++;
            }
            else if(b[y]<a[x])
            {
                System.out.print(b[y] + "");
                y++;
            }
            else
            {
                System.out.print(b[y]+"");
                x++;
                y++;
            }
        }
        return uni;
    }

    
    public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);
    
    ArrayList<Integer> set_a=new ArrayList<>();
    ArrayList<Integer> set_b=new ArrayList<>();
    
    System.out.print("Enter the size of set A: ");
    int size_a = scan.nextInt();
    int[] a = new int[size_a];

    System.out.println("Enter the values for set A: ");
        for (int i = 0; i < size_a; i++) {
            set_a.add(scan.nextInt());
            }
           
    
    System.out.print("\nEnter the size of set B: ");
    int size_b = scan.nextInt();
    int[] b = new int[size_b];

    System.out.println("Enter the values for set B: ");
        for (int i = 0; i < size_b; i++) {
            set_b.add(scan.nextInt());
            }
    
    ArrayList<Integer> uni = union(a, b);
        for (int i = 0; i < uni.size(); i++) 
        System.out.print(uni.get(i) + " ");
        
      System.out.print("\n");   
      
    ArrayList<Integer> res = intersection(a, b);
        for (int i = 0; i < res.size(); i++) 
        System.out.print(res.get(i) + " ");
    
    }
}
     

