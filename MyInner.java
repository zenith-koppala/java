import java.awt.*;

class MyInner extends Frame {
    MyInner() {
        Menu m1 = new Menu("File");
        Menu m2 = new Menu("Edit");
        MenuItem mi1 = new MenuItem("Open");
        MenuItem mi2 = new MenuItem("Close");
        MenuItem mi3 = new MenuItem("Copy");
        MenuItem mi4 = new MenuItem("Paste");
        m1.add(mi1);
        m1.add(mi2);
        m2.add(mi3);
        m2.add(mi4);
        MenuBar mb = new MenuBar();
        mb.add(m1);
        mb.add(m2);
        setMenuBar(mb);
        setSize(300, 300);
        setVisible(true);
    }

    public static void main(String[] args) {
        new MyInner();
    }
}
