import java.util.*;
class MyList {
public static void main(String args[]){
    ArrayList a=new ArrayList();
    a.add("a");
    a.add(29);
    a.add(25);
    System.out.println(a);
    a.add(1,"two");
    System.out.println(a);
    a.set(1,2);
    System.out.println(a.size());
    System.out.println(a.get(2));
    for(int i=0;i<a.size();i++){
        System.out.println(a.get(i));
    }  
  }
}
