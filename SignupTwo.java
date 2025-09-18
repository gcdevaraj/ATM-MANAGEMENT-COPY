package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SignupTwo extends JFrame implements ActionListener {
    JTextField panTextField, aadharTextField;
    JButton next, back;
    JRadioButton seniorYes, seniorNo, existingAccountYes, existingAccountNo;
    JComboBox<String> religion, category, income, education, occupation;
    String formno;

    SignupTwo(String formno) {
        this.formno = formno;
        setLayout(null);
        setTitle("NEW ACCOUNT APPLICATION FORM - PAGE 2");

        JLabel l1 = new JLabel("Page 2: Additional Details");
        l1.setFont(new Font("Raleway", Font.BOLD, 22));
        l1.setBounds(280, 20, 400, 30);
        add(l1);

        JLabel religionLabel = new JLabel("Religion:");
        religionLabel.setFont(new Font("Raleway", Font.BOLD, 18));
        religionLabel.setBounds(100, 80, 100, 30);
        add(religionLabel);

        String[] religions = {"Hindu", "Muslim", "Christian", "Sikh", "Other"};
        religion = new JComboBox<>(religions);
        religion.setBounds(300, 80, 400, 30);
        add(religion);

        JLabel categoryLabel = new JLabel("Category:");
        categoryLabel.setFont(new Font("Raleway", Font.BOLD, 18));
        categoryLabel.setBounds(100, 130, 100, 30);
        add(categoryLabel);

        String[] categories = {"General", "OBC", "SC", "ST", "Other"};
        category = new JComboBox<>(categories);
        category.setBounds(300, 130, 400, 30);
        add(category);

        JLabel incomeLabel = new JLabel("Income:");
        incomeLabel.setFont(new Font("Raleway", Font.BOLD, 18));
        incomeLabel.setBounds(100, 180, 100, 30);
        add(incomeLabel);

        String[] incomes = {"Null", "<1,50,000", "<2,50,000", "<5,00,000", "Upto 10,00,000"};
        income = new JComboBox<>(incomes);
        income.setBounds(300, 180, 400, 30);
        add(income);

        JLabel educationLabel = new JLabel("Educational:");
        educationLabel.setFont(new Font("Raleway", Font.BOLD, 18));
        educationLabel.setBounds(100, 230, 200, 30);
        add(educationLabel);

        String[] educationLevels = {"Non-Graduate", "Graduate", "Post-Graduate", "Doctorate", "Others"};
        education = new JComboBox<>(educationLevels);
        education.setBounds(300, 230, 400, 30);
        add(education);

        JLabel occupationLabel = new JLabel("Occupation:");
        occupationLabel.setFont(new Font("Raleway", Font.BOLD, 18));
        occupationLabel.setBounds(100, 280, 120, 30);
        add(occupationLabel);

        String[] occupations = {"Salaried", "Self-Employed", "Business", "Student", "Retired", "Others"};
        occupation = new JComboBox<>(occupations);
        occupation.setBounds(300, 280, 400, 30);
        add(occupation);

        JLabel panLabel = new JLabel("PAN Number:");
        panLabel.setFont(new Font("Raleway", Font.BOLD, 18));
        panLabel.setBounds(100, 330, 150, 30);
        add(panLabel);

        panTextField = new JTextField();
        panTextField.setBounds(300, 330, 400, 30);
        add(panTextField);

        JLabel aadharLabel = new JLabel("Aadhar Number:");
        aadharLabel.setFont(new Font("Raleway", Font.BOLD, 18));
        aadharLabel.setBounds(100, 380, 150, 30);
        add(aadharLabel);

        aadharTextField = new JTextField();
        aadharTextField.setBounds(300, 380, 400, 30);
        add(aadharTextField);

        JLabel seniorLabel = new JLabel("Senior Citizen:");
        seniorLabel.setFont(new Font("Raleway", Font.BOLD, 18));
        seniorLabel.setBounds(100, 430, 150, 30);
        add(seniorLabel);

        seniorYes = new JRadioButton("Yes");
        seniorYes.setBackground(Color.WHITE);
        seniorYes.setBounds(300, 430, 100, 30);
        add(seniorYes);

        seniorNo = new JRadioButton("No");
        seniorNo.setBackground(Color.WHITE);
        seniorNo.setBounds(450, 430, 100, 30);
        add(seniorNo);

        ButtonGroup seniorGroup = new ButtonGroup();
        seniorGroup.add(seniorYes);
        seniorGroup.add(seniorNo);

        JLabel existingLabel = new JLabel("Existing Account:");
        existingLabel.setFont(new Font("Raleway", Font.BOLD, 18));
        existingLabel.setBounds(100, 480, 160, 30);
        add(existingLabel);

        existingAccountYes = new JRadioButton("Yes");
        existingAccountYes.setBackground(Color.WHITE);
        existingAccountYes.setBounds(300, 480, 100, 30);
        add(existingAccountYes);

        existingAccountNo = new JRadioButton("No");
        existingAccountNo.setBackground(Color.WHITE);
        existingAccountNo.setBounds(450, 480, 100, 30);
        add(existingAccountNo);

        ButtonGroup existingAccountGroup = new ButtonGroup();
        existingAccountGroup.add(existingAccountYes);
        existingAccountGroup.add(existingAccountNo);

        next = new JButton("Next");
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.setBounds(620, 550, 80, 30);
        next.addActionListener(this);
        add(next);

        back = new JButton("Back");
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setBounds(500, 550, 80, 30);
        back.addActionListener(this);
        add(back);

        getContentPane().setBackground(Color.WHITE);

        setSize(850, 700);
        setLocation(350, 10);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == next) {
            String religionVal = (String) religion.getSelectedItem();
            String categoryVal = (String) category.getSelectedItem();
            String incomeVal = (String) income.getSelectedItem();
            String educationVal = (String) education.getSelectedItem();
            String occupationVal = (String) occupation.getSelectedItem();
            String pan = panTextField.getText();
            String aadhar = aadharTextField.getText();

            String seniorCitizen = null;
            if (seniorYes.isSelected()) seniorCitizen = "Yes";
            else if (seniorNo.isSelected()) seniorCitizen = "No";

            String existingAccount = null;
            if (existingAccountYes.isSelected()) existingAccount = "Yes";
            else if (existingAccountNo.isSelected()) existingAccount = "No";

            try {
                Conn c = new Conn();
                String query = "insert into signuptwo values('" + formno + "','" + religionVal + "','" + categoryVal + "','" + incomeVal + "','" + educationVal + "','" + occupationVal + "','" + pan + "','" + aadhar + "','" + seniorCitizen + "','" + existingAccount + "')";
                c.s.executeUpdate(query);

                setVisible(false);
                new SignupThree(formno).setVisible(true);
            } catch (Exception e) {
                System.out.println(e);
            }

        } else if (ae.getSource() == back) {
            setVisible(false);
            new SignupOne().setVisible(true);
        }
    }

    public static void main(String[] args) {
        new SignupTwo("");
    }
}
