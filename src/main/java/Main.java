import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Main {

    static long[] listTimer(List<Integer> list, int N) {
        long[] res = new long[3];
        long endTime;
        long startTime = System.nanoTime();
        for (int i = 0; i < N; i++) {
            list.add(1);
        }
        endTime = System.nanoTime();
        res[0] = endTime - startTime;
        startTime = System.nanoTime();
        for (int i = 0; i < N; i++) {
            res[1] = list.get(i);
        }
        endTime = System.nanoTime();
        res[1] = endTime - startTime;
        startTime = System.nanoTime();
        for (int i = 0; i < N; i++) {
            list.remove(0);
        }
        endTime = System.nanoTime();
        res[2] = endTime - startTime;
        return res;
    }
    static void printRes(long[] listRes, String list) {
        System.out.println(list);
        System.out.print("add - ");
        System.out.println(listRes[0]);
        System.out.print("get - ");
        System.out.println(listRes[1]);
        System.out.print("delete - ");
        System.out.println(listRes[2]);
    }

    public static void main(String[] args) {
        LinkedList<Integer> lList = new LinkedList<Integer>();
        ArrayList<Integer> aList = new ArrayList<Integer>();
        int N1 = 2000;
        long[] listRes = listTimer(lList, N1);
        printRes(listRes, "ArrayList results:");
        listRes = listTimer(aList, N1);
        printRes(listRes, "LinkedList results:");
    }
}
