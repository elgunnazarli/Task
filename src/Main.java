import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.beans.PropertyChangeListener;

public class Main {
    public static void main(String[] args) {

//        JFrame jf = new JFrame();
//        jf.setTitle("Calculted");
//        jf.setSize(500,700);
//        jf.setLocation(100,200);
//        jf.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        jf.getContentPane().setLayout(new FlowLayout());
//        JButton button1 = new JButton("Send");
//        JTextField text = new JTextField(20);
//        JLabel label = new JLabel();
//        label.setText("Gmail:");
//        jf.getContentPane().add(label);
//
//        button1.addActionListener(new ActionListener() {
//            @Override
//            public void actionPerformed(ActionEvent e) {
//                label.setText("Hello " + text.getText() + " welcome");
//            }
//        });
//
//        jf.getContentPane().add(text);
//        jf.getContentPane().add(button1);
//        jf.setVisible(true);


        JFrame frame = new JFrame("Yelo Bank");
        frame.setSize(250,350);
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setLayout(new BoxLayout(frame.getContentPane(), BoxLayout.Y_AXIS));
        JLabel name = new JLabel("Adınızı daxil edin:");
        frame.add(name);
        JTextField text = new JTextField(20);
        frame.add(text);
        JLabel surname = new JLabel("Soyadınızı daxil edin:");
        frame.add(surname);
        JTextField text1 = new JTextField(20);
        frame.add(text1);
        JLabel number = new JLabel("Telefon nömrəsini daxil edin:");
        frame.add(number);
        JTextField text2 = new JTextField(20);
        frame.add(text2);
        JButton button = new JButton("Göndər");
        text.setMaximumSize(new Dimension(500, 20));
        text1.setMaximumSize(new Dimension(500,20));
        text2.setMaximumSize(new Dimension(500,20));
        frame.setResizable(false);

        //--CheckBox
        JCheckBox java = new JCheckBox("Java");
        JCheckBox python = new JCheckBox("Python");
        JCheckBox rust = new JCheckBox("Rust");
        frame.add(java);
        frame.add(python);
        frame.add(rust);

        if(java.isSelected()){
            System.out.println("Java is selected");
        } else if (python.isSelected()) {
            System.out.println("Python is selected");
        } else if (rust.isSelected()) {
            System.out.println("Rust is selected");
        }

        //--Radio
        JRadioButton java1 = new JRadioButton("Java");
        JRadioButton python1 = new JRadioButton("Python");
        JRadioButton JavaScript = new JRadioButton("JavaScript");
        frame.add(java1);
        frame.add(python1);
        frame.add(JavaScript);

        //--Button
        button.addActionListener(e -> {
            String names = text.getText();
            String surnames = text1.getText();
            String numbers = text2.getText();

            JOptionPane.showMessageDialog(frame,
                    "Adınız:" + names
                    + "\nSoyadınız:" + surnames
                    + "\nTelefon nömrəniz: +994 " + numbers
            );

        });
        frame.add(button);
        frame.setVisible(true);
    }
}