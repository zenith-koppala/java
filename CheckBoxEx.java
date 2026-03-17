import java.awt.*;  
import java.awt.event.*;

public class CheckBoxEx extends Frame {
    public CheckBoxEx() {
       
        super("Checkbox Example");

    setLayout(null);
        //setLayout(new FlowLayout());

        Button b1 = new Button("one1");
        Button b2 = new Button("two2");
        Button b3 = new Button("three3");
        Button b4 = new Button("four4");
        b1.setBackground(Color.red);
        b2.setForeground(Color.blue);
        b3.setBackground(Color.green);
        b4.setForeground(Color.orange);
        b1.setBounds(50, 50, 100, 25);
        b2.setBounds(150, 50, 100, 50);
        b3.setBounds(250, 250, 100, 25);
        b4.setBounds(350, 500, 100, 25);
        add(b1);
        add(b2);
        add(b3);
        add(b4);

        
        CheckboxGroup cg = new CheckboxGroup();
        Checkbox c1 = new Checkbox("CSM", false, cg);
        Checkbox c2 = new Checkbox("CSD", true, cg);
        Checkbox c3 = new Checkbox("CSE", false, cg);
        c1.setBounds(50, 100, 80, 20);
        c2.setBounds(50, 125, 80, 20);
        c3.setBounds(50, 150, 80, 20);
        add(c1);
        add(c2);
        add(c3);

       
        Choice colorChooser = new Choice();
        colorChooser.add("Red");
        colorChooser.add("Green");
        colorChooser.add("Blue");
        add(colorChooser);
        List L1= new List(2, true);
        L1.add("HHH");
        L1.add("JOHN CENA");
        L1.add("STONE COLD");
        L1.add("THE ROCK");
        L1.add("GOLDBERG");
         L1.setBounds(170, 135, 100, 60);
        add(L1);


       setSize(300, 200);
        setVisible(true);

       addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
    }

    public static void main(String[] args) {
        new CheckBoxEx();
    }
}
