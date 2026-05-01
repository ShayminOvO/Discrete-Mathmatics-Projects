import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Integer> setA = new ArrayList<Integer>();
        ArrayList<Integer> setB = new ArrayList<Integer>();
        setA.add(1);
        setA.add(2);
        setA.add(3);
        setB.add(4);
        setB.add(5);
        setB.add(6);
        CartesianProducer.cartesianProducer(setA, setB);
    }
}