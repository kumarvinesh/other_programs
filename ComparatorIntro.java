import java.util.*;

public class ComparatorIntro implements Comparator<Integer>{
 static ArrayList<Integer> myList = new ArrayList<>();
    public static void main(String[] args) {
    myList.add(78);
    myList.add(76);
    myList.add(62);
    myList.add(57);
    myList.add(89);

    Collections.sort(myList, new ComparatorIntro());

    for(Integer i : myList){
      System.out.println(i);
    }

    }
    @Override
    public int compare(Integer o1, Integer o2) {
    if (o1 % 10 > o2 % 10) {
      return 1;
    }
    else if(o1 % 10 < o2 % 10){
      return -1;
    }
    else{
      return 0;
    }
    }
    
    
}


