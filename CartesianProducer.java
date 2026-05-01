import java.util.ArrayList;

public class CartesianProducer {
    public static ArrayList<ArrayList<Integer>> cartesianProducer(ArrayList<Integer> firstSet, ArrayList<Integer> secondSet){
        ArrayList<ArrayList<Integer>> cartesianProduct = new ArrayList<ArrayList<Integer>>();
        for (int i = 0; i < firstSet.size(); i++){
            for (int j = 0; j < secondSet.size(); j++){
                ArrayList<Integer> tmp = new ArrayList<Integer>();
                tmp.add(firstSet.get(i));
                tmp.add(secondSet.get(j));
                cartesianProduct.add(tmp);

            }
        }
        for (int k = 0; k<cartesianProduct.size();k++){
            System.out.println(cartesianProduct.get(k));
        }
        return cartesianProduct;
    }
}
