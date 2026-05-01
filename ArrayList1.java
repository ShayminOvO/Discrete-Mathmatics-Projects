
import java.util.ArrayList;
import java.util.Scanner;
import java.util.Set; 
import java.util.*;

class ArrayList1 {
    public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);

    System.out.print("Enter the size of set A: ");
    int set_a = scan.nextInt();
    
    System.out.println("Enter the values for set A: ");
    int[] a = new int[set_a];
 
        for (int i = 0; i < set_a; i++) {
            a[i]= scan.nextInt();
            }
            
    System.out.print("Enter the size of set B: ");
    int set_b = scan.nextInt();
    
    System.out.println("Enter the values for set B: ");
    int[] b = new int[set_b];
        for (int i = 0; i < set_b; i++) {
            b[i]= scan.nextInt();
            }
        
        System.out.print("Set A:");
        for (int i = 0; i < set_a; i++)
        System.out.print(a[i]);
        
        System.out.print("\nUnion:");
    ArrayList<Integer> uni = union(a, b);
        for (int i = 0; i < uni.size(); i++) 
        System.out.print(uni.get(i));
        
      System.out.print("\nIntersection:");   
      
    ArrayList<Integer> res = intersection(a, b);
        for (int i = 0; i < res.size(); i++) 
        System.out.print(res.get(i));
        
    ArrayList<Integer> symD = symDiff(a, b, a.length, b.length);
        for (int i = 0; i < symD.size(); i++) 
        System.out.print(symD.get(i));
        
    }
    
    static ArrayList<Integer> intersection(int[] a, int[] b) {
        ArrayList<Integer> res = new ArrayList<>();
        int i = 0, j = 0;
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
    
    static ArrayList<Integer> difference(int[] a, int[] b) {
        ArrayList<Integer> dif = new ArrayList<>();
        int i = 0, j = 0;
        while (i < a.length && j < b.length) {
            if (a[i] < b[j]) {
                i++;
            } 
            else if (a[i] > b[j]) {
                j++;
            } 
            else {
                dif.add(a[i]);
                i++; 
                j++;
            }
        }
        return dif;
    }
    
    static ArrayList<Integer> symDiff(int[] arr1, int[] arr2, int n,
                         int m)
    {
        ArrayList<Integer> symD = new ArrayList<>();
        int g = 0, h = 0;
        while (g < n && h < m) {
            if (arr1[g] < arr2[h]) { 
            System.out.print(arr1[g] + " ");
            g++;
            }
             else if (arr2[h] < arr1[g]) {
                System.out.print(arr1[h] + " ");
                h++;
            }
            else {
                g++;
                h++;
            }
        }
        while (g < n) {
            System.out.print(arr1[g] + " ");
            g++;
        }
        while (h < m) {
            System.out.print(arr2[h] + " ");
            h++;
        }
        return symD;
    }    
    
    
    
    
    }   
    
