package electricity.billing.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;

public class Signup extends JFrame implements ActionListener {

    Choice loginAsno;
    TextField meterText, EmployerText, userNameText, nameText, UserPassword;
    JButton create, back;


    Signup() {
        super("Signup");
        getContentPane().setBackground(Color.MAGENTA);


        JLabel createAs = new JLabel("Create Account As");
        createAs.setBounds(30, 50, 125, 20);
        add(createAs);

        loginAsno = new Choice();
        loginAsno.setBounds(160, 50, 130, 20);
        loginAsno.add("Admin");
        loginAsno.add("Customer");
        add(loginAsno);

        JLabel meterno = new JLabel("MeterNo");
        meterno.setBounds(30, 100, 125, 20);
        meterno.setVisible(false);
        add(meterno);

        meterText = new TextField();
        meterText.setBounds(160, 100, 125, 20);
        meterText.setVisible(false);
        add(meterText);

        JLabel Employer = new JLabel("Employer ID");
        Employer.setBounds(30, 100, 125, 20);
        add(Employer);

        EmployerText = new TextField();
        EmployerText.setBounds(160, 100, 132, 20);
        add(EmployerText);

        JLabel username = new JLabel("User Name");
        username.setBounds(30, 140, 100, 20);
        add(username);

        userNameText = new TextField();
        userNameText.setBounds(160, 140, 132, 20);
        add(userNameText);

        JLabel Name = new JLabel("Name");
        Name.setBounds(30, 180, 100, 20);
        add(Name);

        nameText = new TextField();
        nameText.setBounds(160, 180, 132, 20);
        add(nameText);

        meterText.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {

            }

            @Override
            public void focusLost(FocusEvent e) {
                try{

                    database c=new database();
                    ResultSet resultSet=c.statement.executeQuery("select *from Signup where meter_no='"+meterText.getText()+"'");
                    if(resultSet.next()){
                        nameText.setText(resultSet.getString("name"));

                    }
                }catch(Exception E){
                    E.printStackTrace();
                }

            }
        });




        JLabel password = new JLabel("Password");
        password.setBounds(30, 180, 100, 100);
        add(password);

        UserPassword = new TextField();
        UserPassword.setBounds(160, 220, 132, 20);
        add(UserPassword);

        loginAsno.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                String user = loginAsno.getSelectedItem();
                if (user.equals("Customer")) {
                    Employer.setVisible(false);
                    nameText.setEditable(false);
                    EmployerText.setVisible(false);
                    meterno.setVisible(true);
                    meterText.setVisible(true);
                } else {
                    Employer.setVisible(true);
                    EmployerText.setVisible(true);
                    meterno.setVisible(false);
                    meterText.setVisible(false);
                }

            }
        });

        create = new JButton("Create");
        create.setBounds(40, 270, 100, 30);
        create.setBackground(Color.BLUE);
        create.setForeground(Color.white);
        create.addActionListener(this);
        add(create);

        back = new JButton("Back");
        back.setBounds(190, 270, 100, 30);
        back.setBackground(Color.GREEN);
        back.setForeground(Color.yellow);
        back.addActionListener(this);
        add(back);

        ImageIcon boyIcon = new ImageIcon(ClassLoader.getSystemResource("Icon/boy.png"));
        Image boyImg = boyIcon.getImage().getScaledInstance(250, 250, Image.SCALE_DEFAULT);
        ImageIcon boyIcon2 = new ImageIcon(boyImg);
        JLabel boyLabel = new JLabel(boyIcon2);
        boyLabel.setBounds(330, 50, 250, 250);
        add(boyLabel);


        setSize(600, 400);
        setLocation(500, 200);
        setLayout(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == create) {
            String sloginAs=loginAsno.getSelectedItem();
            String susername=userNameText.getText();
            String sname=nameText.getText();
            String spassword=UserPassword.getText();
            String smeter=meterText.getText();
            try{
                database c=new database();
                String query=null;
                if(loginAsno.equals("Admin")) {
                    query = "insert into Signup values('" + smeter + "','" + susername + "','" + sname + "','" + spassword + "','" + sloginAs + "')";
                }else{
                    query="update Signup set username='"+susername+"',password='"+spassword+"',usertype='"+sloginAs+"' where meter_no='"+smeter+"'";
                }
                c.statement.executeUpdate(query);

                JOptionPane.showMessageDialog(null,"Account Created");
                setVisible(false);
                new Login();
            }catch(Exception E){
                E.printStackTrace();
            }

        } else if (e.getSource() == back) {
            setVisible(false);
            new Login();

        }


    }


    public static void main(String[] args) {
        new Signup();

    }
}
