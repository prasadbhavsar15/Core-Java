package arrayList;

import java.util.ArrayList;
import java.util.Vector;

public class DemoArrayList
{
    public static void main(String[] args) throws InterruptedException {
        Vector<Integer> v1 = new Vector<Integer>();
        long vstartime = System.currentTimeMillis();
        for (int i =0 ; i <= 500000 ; i++)
        {
            v1.addElement(i);
        }
        long vendtime = System.currentTimeMillis();
        System.out.println("time taken by vector "+(vendtime-vstartime)+"ms");

//        Thread.sleep(1000);

        ArrayList<Integer> a1 = new ArrayList<Integer>();
        long astartime = System.currentTimeMillis();
        for (int i =0 ; i <= 500000 ; i++)
        {
            a1.add(i);
        }
        long aendtime = System.currentTimeMillis();
        System.out.println("time taken by Arraylist "+(aendtime-astartime)+"ms");



    }
}
