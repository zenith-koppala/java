import java.util.*;
class MyList1 {
public static void main(String[] args) {
    LinkedHashSet<Student> b1 = new LinkedHashSet<>();
    b1.add(new Student(101, "Alice"));
    b1.add(new Student(102, "Bob"));
    b1.add(new Student(103, "Charlie"));
    b1.add(new Student(104, "David"));
    b1.add(new Student(105, "Eve"));
    Iterator<Student> it = b1.iterator();
    while(it.hasNext()) {
        System.out.println(it.next());
    }
 }
}

class Student {
    int id;
    String name;
    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

