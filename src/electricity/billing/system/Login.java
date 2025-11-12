package electricity.billing.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Login extends JFrame implements ActionListener{

    JTextField usertext,userpassword;
    JButton loginButton,cancelButton,signupButton;
    Choice loginchoice;


    Login(){



        super("Login");
        getContentPane().setBackground(Color.white);
        JLabel username=new JLabel("User Name");
        username.setBounds(350,60,100,20);
        add(username);

        usertext=new JTextField();
        usertext.setBounds(460,60,200,30);
        add(usertext);

        JLabel password=new JLabel("Password");
        password.setBounds(350,120,100,20);
        add(password);

         userpassword=new JTextField();
        userpassword.setBounds(460,120,200,30);
        add(userpassword);

        JLabel login=new JLabel("Login in AS");
        login.setBounds(350,180,100,20);
        add(login);

        loginchoice=new Choice();
        loginchoice.add("Admin");
        loginchoice.add("Customer");
        loginchoice.setBounds(460,180,200,30);
        add(loginchoice);

        loginButton=new JButton("LOGIN");
        loginButton.setBounds(350,220,100,30);
        loginButton.addActionListener(this);
        add(loginButton);

        cancelButton=new JButton("CANCEL");
        cancelButton.setBounds(490,220,100,30);
        cancelButton.addActionListener(this);
        add(cancelButton);

        signupButton=new JButton("SIGNUP");
        signupButton.setBounds(430,290,100,30);
        signupButton.addActionListener(this);
        add(signupButton);






        ImageIcon profileOne=new ImageIcon(ClassLoader.getSystemResource("Icon/profile.png"));
        Image profileTwo=profileOne.getImage().getScaledInstance(250,250,Image.SCALE_DEFAULT);
        ImageIcon profileone =new ImageIcon(profileTwo);
        JLabel profileLabel=new JLabel(profileone);
        profileLabel.setBounds(50,50,250,250);
        add(profileLabel);


        setSize(800,400);
        setLocation(400,200);
        setLayout(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==loginButton){
            String susername=usertext.getText();
            String suserpassword=userpassword.getText();
            String suser=loginchoice.getSelectedItem();

            try{
                database c=new database();
                String query="select * from Signup where username='"+susername+"' and password='"+suserpassword+"' and usertype ='"+suser+"'";
                ResultSet resultSet=c.statement.executeQuery(query);

                if(resultSet.next()){
                    String meter=resultSet.getString("meter_no");
                    setVisible(false);
                    new main_Class(suser,meter);
                }else{
                    JOptionPane.showMessageDialog(null,"Invalid Login");
                }
            }catch(Exception E){
                E.printStackTrace();

            }
        }else if(e.getSource()==cancelButton){
            setVisible(false);
        }else if(e.getSource()==signupButton){
            setVisible(false);
            new Signup();

        }

    }

    public static void main(String[] args) {
        new Login();
    }
}
