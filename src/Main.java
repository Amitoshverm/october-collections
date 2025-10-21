
import java.util.*;

public class Main {
    public static void main(String[] args) {

        List<String> list = new ArrayList<String>();
        list.add("A");
        list.add("B");
        list.add("C");
        list.add("D");

        for (int i = 0; i < list.size(); i++) {
//            System.out.println(list.get(i));
//            list.remove(i);
        }
        System.out.println(list.size());

        Iterator<String> it = list.iterator();

        while(it.hasNext()) {
            it.next();
            it.remove();
        }
        System.out.println(list.size());
    }
}