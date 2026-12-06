import javax.swing.*;
import java.awt.*;

public class Main extends Toplama {
    public static void main(String[] args) {

//        JFrame frame = new JFrame("Yelo Bank");
//        frame.setSize(300,450);
//        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        frame.setLayout(new BoxLayout(frame.getContentPane(), BoxLayout.Y_AXIS));
//        JLabel name = new JLabel("Adınızı daxil edin:");
//        frame.add(name);
//        JTextField text = new JTextField(20);
//        frame.add(text);
//        JLabel surname = new JLabel("Soyadınızı daxil edin:");
//        frame.add(surname);
//        JTextField text1 = new JTextField(20);
//        frame.add(text1);
//
//        JButton button = new JButton("Göndər");
//        text.setMaximumSize(new Dimension(500, 20));
//        text1.setMaximumSize(new Dimension(500,20));
//        frame.setResizable(true);
//
//        //--CheckBox
//        JCheckBox java = new JCheckBox("Java");
//        JCheckBox python = new JCheckBox("Python");
//        JCheckBox rust = new JCheckBox("Rust");
//
//        ButtonGroup group = new ButtonGroup();
//        group.add(java);
//        group.add(python);
//        group.add(rust);
//        frame.add(java);
//        frame.add(python);
//        frame.add(rust);
//
//        if(java.isSelected()){
//            System.out.println("Java is selected");
//        } else if (python.isSelected()) {
//            System.out.println("Python is selected");
//        } else if (rust.isSelected()) {
//            System.out.println("Rust is selected");
//        }
//
//        //--ComboBoxEditor
//
//        String [] field = {"Java","Elektrik mühəndisliyi","Kompüter mühəndisliyi"};
//        JComboBox<String> f = new JComboBox<>(field);
//        frame.add(f);
//
//        f.setMaximumSize(new Dimension(500,20));
//        String seher = (String) f.getSelectedItem();
//        System.out.println(f);
//        //--Button
//
//        frame.add(button);
//        frame.setVisible(true);


                //----------------

//        JFrame frame = new JFrame("Student reception");
//        frame.setSize(400,500);
//
//        JLabel name = new JLabel("Tələbənin adı");
//        frame.add(name);
//        JTextField nameField = new JTextField(20);
//
//        frame.add(name);
//        frame.add(nameField);
//        JLabel surname = new JLabel("Tələbənin soyadı");
//        frame.add(surname);
//        JTextField surnameField = new JTextField(20);
//        frame.add(surnameField);
//        nameField.setMaximumSize(new Dimension(500,20));
//        surnameField.setMaximumSize(new Dimension(500,20));
//
//        frame.add(surnameField);
//        frame.setLayout(new BoxLayout(frame.getContentPane(), BoxLayout.Y_AXIS));
//
//
//        JLabel ixtisas = new JLabel("Tələbənin ixtisası");
//        frame.add(ixtisas);
//        String [] field = {"Java","Elektrik mühəndisliyi","Kompüter mühəndisliyi"};
//        JComboBox<String> f = new JComboBox<>(field);
//        f.setMaximumSize(new Dimension(500,20));
//        frame.add(f);
//
//        JLabel language = new JLabel("Öyrənməy istədiyin proqramlaşdırma dili");
//        frame.add(language);
//
//        JCheckBox java = new JCheckBox("Java");
//        JCheckBox python = new JCheckBox("Python");
//        JCheckBox c = new JCheckBox("C++");
//
//        ButtonGroup groups = new ButtonGroup();
//
//        groups.add(java);
//        groups.add(python);
//        groups.add(c);
//        frame.add(java);
//        frame.add(python);
//        frame.add(c);
//
//
//        JLabel edu = new JLabel("Təhsil pilləsi");
//        frame.add(edu);
//        JRadioButton bak = new JRadioButton("Bakalavr");
//        JRadioButton mas = new JRadioButton("Magistr");
//
//        ButtonGroup group = new ButtonGroup();
//        group.add(bak);
//        group.add(mas);
//        frame.add(bak);
//        frame.add(mas);
//
//        JButton send = new JButton("Send");
//        frame.add(send);
//
//        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//
//        send.addActionListener(e -> {
//
//            String ad = nameField.getText();
//            String soyad = surnameField.getText();
//
//            JOptionPane.showMessageDialog(frame,"Uğurla göndərildi " + "Ad:" + ad + "Soyad:" + soyad);
//        });
//
//        frame.setVisible(true);



        JFrame frame = new JFrame("Calculator");
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setSize(400,600);
        frame.setLayout(new BoxLayout(frame.getContentPane(), BoxLayout.Y_AXIS));

        JLabel number1 = new JLabel("Number");
        JTextField num1 = new JTextField(10);
        num1.setMaximumSize(new Dimension(300,25));
        frame.add(number1);
        frame.add(num1);

        JLabel number2 = new JLabel("Number");
        JTextField num2 = new JTextField(10);
        num2.setMaximumSize(new Dimension(300,25));
        frame.add(number2);
        frame.add(num2);

        JLabel result = new JLabel("Result");
        JTextField res = new JTextField(10);
        res.setMaximumSize(new Dimension(300,25));
        frame.add(result);
        frame.add(res);

        JButton topla = new JButton("+");
        frame.add(topla);



        topla.addActionListener(e -> {

            try {
                int a = Integer.parseInt(num1.getText().trim());
                int b = Integer.parseInt(num2.getText().trim());
                int cem = Toplama.top(a, b);

                res.setText(String.valueOf(cem));
                JOptionPane.showMessageDialog(frame, "Netice: " + cem);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                        frame,
                        "Zehmet olmasa duzgun tam eded daxil edin!",
                        "Xeta",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });

        frame.setVisible(true);
    }
}