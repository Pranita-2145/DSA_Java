import java.util.ArrayList;
import java.util.Collections;


public class ArrayListCode {
   public static void main(String args[]){
      ArrayList<Integer> list = new ArrayList<>();
      //Add
      list.add(1);
      list.add(2);
      list.add(3);

      //Remove
      list.remove(2);

      //Set
      list.set(0,0);

      //Get 
      System.out.println(list.get(0));

      //Loops and Size
      Collections.sort(list);
      for(int i=0; i<list.size(); i++){
        System.out.println(list.get(i));
      }


   } 
}
