 
import java.util.HashSet;
import java.util.TreeSet;
 class SetDemo {
public static void main(String args[]){
    HashSet<String> hs=new HashSet<>();
    hs.add("Apple");
    hs.add("Banana");
    hs.add("Apple");   
    System.out.println(hs);
    TreeSet<String> ts=new TreeSet<>();
    ts.add("Apple");
    ts.add("Banana");
    ts.add("Apple");
    System.out.println(ts);            
   }

}