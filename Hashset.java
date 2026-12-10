
import java.util.HashSet;
import java.util.Iterator;
class Hashset{
    public static void main(String[] args){
      HashSet<Integer> set = new HashSet<>();
      Iterator it = set.iterator();
      set.add(1);
      set.add(2);
      set.add(3);
      set.add(4);
      System.out.println(set);
      if(set.contains(3)){
        System.out.println("true");
      }
      set.remove(1);
      System.out.println(set.size());
     while(it.hasNext()){
        it.next();
     }

    }
}