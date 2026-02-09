package Bank.Management.System;

import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.PlainDocument;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class Singup extends JFrame implements ActionListener {

    JRadioButton r1, r2, m1, m2, m3;
    JButton next;
    JTextField textName, textFname, textEmail, textAdd, textcity, textState, textPin, textAadhar;
    JDateChooser dateChooser;
    Random ran = new Random();
    long first4 = (ran.nextLong() % 9000L) + 1000L;
    String first = " " + Math.abs(first4);

    Singup() {

        super("APPLICATION FORM");
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/bank.png"));
        Image i2 = i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(25, 10, 100, 100);
        add(image);

        JLabel label1 = new JLabel("APPLICATION FORM NO." + first);
        label1.setBounds(160, 20, 600, 40);
        label1.setFont(new Font("Raleway", Font.BOLD, 38));
        add(label1);

        JLabel label2 = new JLabel("Page 1");
        label2.setFont(new Font("Ralway", Font.BOLD, 22));
        label2.setBounds(330, 70, 600, 30);
        add(label2);

        JLabel label3 = new JLabel("Personal Details");
        label3.setFont(new Font("Raleway", Font.BOLD, 22));
        label3.setBounds(290, 90, 600, 30);
        add(label3);

        JLabel labelName = new JLabel("Name :");
        labelName.setFont(new Font("Raleway", Font.BOLD, 20));
        labelName.setBounds(100, 190, 100, 30);
        add(labelName);

        textName = new JTextField();
        textName.setFont(new Font("Raleway", Font.BOLD, 14));
        textName.setBounds(300, 190, 400, 30);
        add(textName);

        JLabel labelfName = new JLabel("Surname :");
        labelfName.setFont(new Font("Raleway", Font.BOLD, 20));
        labelfName.setBounds(100, 240, 200, 30);
        add(labelfName);

        textFname = new JTextField();
        textFname.setFont(new Font("Raleway", Font.BOLD, 14));
        textFname.setBounds(300, 240, 400, 30);
        add(textFname);

        JLabel labelG = new JLabel("Gender");
        labelG.setFont(new Font("Raleway", Font.BOLD, 20));
        labelG.setBounds(100, 290, 200, 30);
        add(labelG);

        r1 = new JRadioButton("Male");
        r1.setFont(new Font("Raleway", Font.BOLD, 14));
        r1.setBackground(new Color(252, 208, 76));
        r1.setBounds(300, 290, 60, 30);
        add(r1);

        r2 = new JRadioButton("Female");
        r2.setBackground(new Color(252, 208, 76));
        r2.setFont(new Font("Raleway", Font.BOLD, 14));
        r2.setBounds(450, 290, 90, 30);
        add(r2);

        ButtonGroup buttonGroup = new ButtonGroup();
        buttonGroup.add(r1);
        buttonGroup.add(r2);

        JLabel DOB = new JLabel("Date of Birth");
        DOB.setFont(new Font("Raleway", Font.BOLD, 20));
        DOB.setBounds(100, 340, 200, 30);
        add(DOB);

        dateChooser = new JDateChooser();
        dateChooser.setForeground(new Color(105, 105, 105));
        dateChooser.setBounds(300, 340, 400, 30);

        // Set maximum date to 18 years ago
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.YEAR, -18);
        dateChooser.setMaxSelectableDate(cal.getTime());

        add(dateChooser);

        JLabel labelEmail = new JLabel("Email address :");
        labelEmail.setFont(new Font("Raleway", Font.BOLD, 20));
        labelEmail.setBounds(100, 390, 200, 30);
        add(labelEmail);

        textEmail = new JTextField();
        textEmail.setFont(new Font("Raleway", Font.BOLD, 14));
        textEmail.setBounds(300, 390, 400, 30);
        add(textEmail);

        JLabel labelAadhar = new JLabel("Aadhar Number :");
        labelAadhar.setFont(new Font("Raleway", Font.BOLD, 20));
        labelAadhar.setBounds(100, 440, 200, 30);
        add(labelAadhar);

        textAadhar = new JTextField();
        textAadhar.setFont(new Font("Raleway", Font.BOLD, 14));
        textAadhar.setBounds(300, 440, 400, 30);

        // Set document filter to restrict input to 12 digits only
        textAadhar.setDocument(new PlainDocument() {
            @Override
            public void insertString(int offs, String str, AttributeSet a) throws BadLocationException {
                if (str == null) return;

                // Only allow digits
                String digitsOnly = str.replaceAll("\\D", "");

                // Check if total length would exceed 12
                if ((getLength() + digitsOnly.length()) <= 12) {
                    super.insertString(offs, digitsOnly, a);
                }
            }
        });

        add(textAadhar);

        JLabel labelMs = new JLabel("Marital Status :");
        labelMs.setFont(new Font("Raleway", Font.BOLD, 20));
        labelMs.setBounds(100, 490, 200, 30);
        add(labelMs);

        m1 = new JRadioButton("Married");
        m1.setBounds(300, 490, 100, 30);
        m1.setBackground(new Color(252, 208, 76));
        m1.setFont(new Font("Raleway", Font.BOLD, 14));
        add(m1);

        m2 = new JRadioButton("Unmarried");
        m2.setBackground(new Color(252, 208, 76));
        m2.setBounds(450, 490, 100, 30);
        m2.setFont(new Font("Raleway", Font.BOLD, 14));
        add(m2);

        m3 = new JRadioButton("Other");
        m3.setBackground(new Color(252, 208, 76));
        m3.setBounds(635, 490, 100, 30);
        m3.setFont(new Font("Raleway", Font.BOLD, 14));
        add(m3);

        ButtonGroup buttonGroup1 = new ButtonGroup();
        buttonGroup1.add(m1);
        buttonGroup1.add(m2);
        buttonGroup1.add(m3);

        JLabel labelAdd = new JLabel("Address :");
        labelAdd.setFont(new Font("Raleway", Font.BOLD, 20));
        labelAdd.setBounds(100, 540, 200, 30);
        add(labelAdd);

        textAdd = new JTextField();
        textAdd.setFont(new Font("Raleway", Font.BOLD, 14));
        textAdd.setBounds(300, 540, 400, 30);
        add(textAdd);

        JLabel labelCity = new JLabel("State :");
        labelCity.setFont(new Font("Raleway", Font.BOLD, 20));
        labelCity.setBounds(100, 590, 200, 30);
        add(labelCity);

        textcity = new JTextField();
        textcity.setFont(new Font("Raleway", Font.BOLD, 14));
        textcity.setBounds(300, 590, 400, 30);
        add(textcity);

        JLabel labelPin = new JLabel("City :");
        labelPin.setFont(new Font("Raleway", Font.BOLD, 20));
        labelPin.setBounds(100, 640, 200, 30);
        add(labelPin);

        textPin = new JTextField();
        textPin.setFont(new Font("Raleway", Font.BOLD, 14));
        textPin.setBounds(300, 640, 400, 30);
        add(textPin);

        JLabel labelstate = new JLabel("Pin Code :");
        labelstate.setFont(new Font("Raleway", Font.BOLD, 20));
        labelstate.setBounds(100, 690, 200, 30);
        add(labelstate);

        textState = new JTextField();
        textState.setFont(new Font("Raleway", Font.BOLD, 14));
        textState.setBounds(300, 690, 400, 30);
        add(textState);

        // Next button position changed - moved up to be visible in image
        next = new JButton("Next");
        next.setFont(new Font("Raleway", Font.BOLD, 14));
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.setBounds(620, 730, 80, 30); // Changed from 760 to 730 (moved up by 30 pixels)
        next.addActionListener(this);
        add(next);

        getContentPane().setBackground(new Color(252, 208, 76));

        setLayout(null);
        setSize(850, 800); // Reduced height from 850 to 800
        setLocation(360, 40);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        try {

            // Validate all required fields
            if (textName.getText().equals("") || textFname.getText().equals("") ||
                    textEmail.getText().equals("") || textAadhar.getText().equals("") ||
                    textAdd.getText().equals("") || textcity.getText().equals("") ||
                    textPin.getText().equals("") || textState.getText().equals("") ||
                    dateChooser.getDate() == null) {
                JOptionPane.showMessageDialog(null, "Fill all the fields");
                return;
            }

            // Validate Aadhar number (exactly 12 digits)
            String aadhar = textAadhar.getText().trim();
            if (!aadhar.matches("\\d{12}")) {
                JOptionPane.showMessageDialog(null, "Aadhar number must be exactly 12 digits");
                return;
            }

            // Validate age (18+ years)
            Date selectedDate = dateChooser.getDate();
            Calendar cal = Calendar.getInstance();
            cal.add(Calendar.YEAR, -18);
            Date maxDate = cal.getTime();

            if (selectedDate.after(maxDate)) {
                JOptionPane.showMessageDialog(null, "You must be 18 years or older");
                return;
            }

            // Validate gender selection
            if (!r1.isSelected() && !r2.isSelected()) {
                JOptionPane.showMessageDialog(null, "Please select gender");
                return;
            }

            // Validate marital status selection
            if (!m1.isSelected() && !m2.isSelected() && !m3.isSelected()) {
                JOptionPane.showMessageDialog(null, "Please select marital status");
                return;
            }

            // All validations passed, proceed with database insertion
            Connn c = new Connn();
            String q = "insert into singup values('" + first + "', '" + textName.getText() + "','" + textFname.getText() + "',"
                    + "'" + ((JTextField) dateChooser.getDateEditor().getUiComponent()).getText() + "',"
                    + "'" + (r1.isSelected() ? "Male" : "Female") + "',"
                    + "'" + textEmail.getText() + "',"
                    + "'" + textAadhar.getText() + "',"
                    + "'" + (m1.isSelected() ? "Married" : m2.isSelected() ? "Unmarried" : "Other") + "',"
                    + "'" + textAdd.getText() + "','" + textcity.getText() + "',"
                    + "'" + textPin.getText() + "','" + textState.getText() + "')";
            

            new Signup2(first);
            setVisible(false);

        } catch (Exception E) {
            E.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error: " + E.getMessage());
        }

    }

    public static void main(String[] args) {
        new Singup();
    }
}