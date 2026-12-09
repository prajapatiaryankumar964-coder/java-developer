import javax.swing.*;
import java.awt.event.*;

public class discountcal extends JFrame implements ActionListener {

    JLabel l1, l2, l3, l4;
    JTextField t1, t2, t3, t4;
    JButton b1, b2;

    discountcal() {
        l1 = new JLabel("Price");
        l2 = new JLabel("Discount %");
        l3 = new JLabel("Discount Amount");
        l4 = new JLabel("Net Price");

        t1 = new JTextField();
        t2 = new JTextField();
        t3 = new JTextField();
        t4 = new JTextField();

        b1 = new JButton("Submit");
        b2 = new JButton("Clear");

        l1.setBounds(50, 50, 120, 30);
        t1.setBounds(180, 50, 120, 30);

        l2.setBounds(50, 100, 120, 30);
        t2.setBounds(180, 100, 120, 30);

        l3.setBounds(50, 150, 120, 30);
        t3.setBounds(180, 150, 120, 30);

        l4.setBounds(50, 200, 120, 30);
        t4.setBounds(180, 200, 120, 30);

        b1.setBounds(50, 260, 100, 30);
        b2.setBounds(200, 260, 100, 30);

        add(l1); add(t1);
        add(l2); add(t2);
        add(l3); add(t3);
        add(l4); add(t4);
        add(b1); add(b2);

        b1.addActionListener(this);
        b2.addActionListener(this);

        setSize(400, 400);
        setLayout(null);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == b1) {
            double price = Double.parseDouble(t1.getText());
            double discount = Double.parseDouble(t2.getText());

            double disAmt = (price * discount) / 100;
            double netPrice = price - disAmt;

            t3.setText(String.valueOf(disAmt));
            t4.setText(String.valueOf(netPrice));
        }

        if (e.getSource() == b2) {
            t1.setText("");
            t2.setText("");
            t3.setText("");
            t4.setText("");
        }
    }

    public static void main(String[] args) {
        new discountcal();
    }
}