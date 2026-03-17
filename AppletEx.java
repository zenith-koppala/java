import java.applet.*;
import java.awt.*;
import java.awt.event.*;
class AppletEx extends Applet implements ActionListener{
    Label l1,l2;
    TextField t1,t2;
    Button b;
    public void init(){
        l1=new Label("Enter num");
        t1=new TextField(10);
        l2=new Label("Factorial is:");
        t2=new TextField(10);
        t2.setEditable(false);
        b=new Button("Compute");
        b.addActionListener(this);
        add(l1);
        add(t1);
        add(l2);
        add(t2);
        add(b);        

    }
    public void actionPerformed(ActionEvent ae){
        int n=Integer.parseInt(t1.getText());
        int fact=1;
        for(int i=1;i<=n;i++){
            fact=fact*i;
        }
        t2.setText(String.valueOf(fact));
    }
}