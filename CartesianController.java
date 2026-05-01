import java.util.ArrayList;

/**
 * Write a description of class CartesianController here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class CartesianController
{
    public static ArrayList<ArrayList<String>> cartesianProduct(ArrayList<String> set1, ArrayList<String> set2){
        ArrayList<ArrayList<String>> cartesianProduct = new ArrayList<ArrayList<String>>();

            for (int i = 0; i < set1.size(); i++){
                for (int j = 0; j < set2.size(); j++){
                ArrayList<String> tmp = new ArrayList<String>();
                tmp.add(set1.get(i));
                tmp.add(set2.get(j));
                cartesianProduct.add(tmp);

            }
        }
        
        for (int k = 0; k<cartesianProduct.size();k++){
            System.out.println(cartesianProduct.get(k));
        }
        return cartesianProduct;
    }
}