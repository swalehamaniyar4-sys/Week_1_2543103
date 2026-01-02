import java.awt.*;
import java.awt.event.*;

public class MyCalculator extends Frame implements ActionListener {

    Label l1, l2, l3, lOp;
    TextField t1, t2, t3, tOp;

    Button b0,b1,b2,b3,b4,b5,b6,b7,b8,b9;
    Button add, sub, mul, div, eq, clr;

    char op;
    TextField focusedField;

    MyCalculator() {

        setLayout(null);
        setTitle("Integer Calculator");
        setSize(400,500);

        
        l1 = new Label("First Number:"); 
        l1.setBounds(50, 40, 100, 25);
         add(l1);
        t1 = new TextField();
         t1.setBounds(160, 40, 150, 25); 
         add(t1);

        l2 = new Label("Second Number:"); 
        l2.setBounds(50, 80, 100, 25);
         add(l2);
        t2 = new TextField(); 
        t2.setBounds(160, 80, 150, 25); 
        add(t2);

        lOp = new Label("Operator:");
         lOp.setBounds(50, 120, 100, 25);
          add(lOp);
        tOp = new TextField(); 
        tOp.setBounds(160, 120, 150, 25);
         tOp.setEditable(false); add(tOp);

        l3 = new Label("Result:"); 
        l3.setBounds(50, 160, 100, 25); 
        add(l3);
        t3 = new TextField();
         t3.setBounds(160, 160, 150, 25);
          t3.setEditable(false); 
          
          add(t3);

       
        b0 = new Button("0"); b1 = new Button("1"); b2 = new Button("2");
        b3 = new Button("3"); b4 = new Button("4"); b5 = new Button("5");
        b6 = new Button("6"); b7 = new Button("7"); b8 = new Button("8");
        b9 = new Button("9");

        add = new Button("+"); sub = new Button("-"); mul = new Button("*");
        div = new Button("/"); eq = new Button("="); clr = new Button("C");

       
        placeButton(b7, 50, 200); placeButton(b8, 110, 200); placeButton(b9, 170, 200); placeButton(add, 230, 200);
        placeButton(b4, 50, 250); placeButton(b5, 110, 250); placeButton(b6, 170, 250); placeButton(sub, 230, 250);
        placeButton(b1, 50, 300); placeButton(b2, 110, 300); placeButton(b3, 170, 300); placeButton(mul, 230, 300);
        placeButton(b0, 50, 350); placeButton(clr, 110, 350); placeButton(eq, 170, 350); placeButton(div, 230, 350);

      
        b0.addActionListener(this); b1.addActionListener(this); b2.addActionListener(this);
        b3.addActionListener(this); b4.addActionListener(this); b5.addActionListener(this);
        b6.addActionListener(this); b7.addActionListener(this); b8.addActionListener(this);
        b9.addActionListener(this);

        add.addActionListener(this); sub.addActionListener(this);
        mul.addActionListener(this); div.addActionListener(this);
        eq.addActionListener(this); clr.addActionListener(this);

      
        t1.addFocusListener(new FocusAdapter(){ public void focusGained(FocusEvent fe){ focusedField = t1; } });
        t2.addFocusListener(new FocusAdapter(){ public void focusGained(FocusEvent fe){ focusedField = t2; } });
        focusedField = t1;

        setVisible(true);
    }

   
    void placeButton(Button b, int x, int y) {
        b.setBounds(x, y, 50, 40);
        add(b);
    }

    public void actionPerformed(ActionEvent e) {
    
        if(e.getSource() == b0 && focusedField != null) focusedField.setText(focusedField.getText()+"0");
        if(e.getSource() == b1 && focusedField != null) focusedField.setText(focusedField.getText()+"1");
        if(e.getSource() == b2 && focusedField != null) focusedField.setText(focusedField.getText()+"2");
        if(e.getSource() == b3 && focusedField != null) focusedField.setText(focusedField.getText()+"3");
        if(e.getSource() == b4 && focusedField != null) focusedField.setText(focusedField.getText()+"4");
        if(e.getSource() == b5 && focusedField != null) focusedField.setText(focusedField.getText()+"5");
        if(e.getSource() == b6 && focusedField != null) focusedField.setText(focusedField.getText()+"6");
        if(e.getSource() == b7 && focusedField != null) focusedField.setText(focusedField.getText()+"7");
        if(e.getSource() == b8 && focusedField != null) focusedField.setText(focusedField.getText()+"8");
        if(e.getSource() == b9 && focusedField != null) focusedField.setText(focusedField.getText()+"9");

  
        if(e.getSource() == add) { op='+'; tOp.setText("+"); }
        if(e.getSource() == sub) { op='-'; tOp.setText("-"); }
        if(e.getSource() == mul) { op='*'; tOp.setText("*"); }
        if(e.getSource() == div) { op='/'; tOp.setText("/"); }

       
        if(e.getSource() == eq){
            try {
                int n1 = Integer.parseInt(t1.getText());
                int n2 = Integer.parseInt(t2.getText());
                int res = 0;
                switch(op){
                    case '+': res = n1+n2; break;
                    case '-': res = n1-n2; break;
                    case '*': res = n1*n2; break;
                    case '/': 
                        if(n2==0) throw new ArithmeticException("Divide by 0");
                        res = n1/n2; break;
                }
                t3.setText(""+res);
            } catch(ArithmeticException ex){ t3.setText("Cannot divide by 0"); }
            catch(NumberFormatException ex){ t3.setText("Enter integers"); }
        }

        if(e.getSource() == clr){
            t1.setText(""); t2.setText(""); t3.setText(""); tOp.setText("");
        }
    }

    public static void main(String[] cp){
         new MyCalculator(); }
}