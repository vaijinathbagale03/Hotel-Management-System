import javax.swing.*;

import net.proteanit.sql.DbUtils;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Customerinfo extends JFrame implements ActionListener{
    JTable t1;
    JButton back;
    Customerinfo(){

        JLabel lb1 =new JLabel("Document");
        lb1.setBounds(20,10,100,20);
        add(lb1);
        
        JLabel lb2 =new JLabel("Number");
        lb2.setBounds(150,10,100,20);
        add(lb2);

        
        JLabel lb3=new JLabel("Name");
        lb3.setBounds(280,10,100,20);
        add(lb3);


        
        JLabel lb4=new JLabel("Gender");
        lb4.setBounds(400,10,100,20);
        add(lb4);

        
        JLabel lb5 =new JLabel("Country");
        lb5.setBounds(520,10,100,20);
        add(lb5);

        JLabel lb6 =new JLabel("Room Number");
        lb6.setBounds(640,10,100,20);
        add(lb6);

        JLabel lb7 =new JLabel("Checkin time");
        lb7.setBounds(760,10,100,20);
        add(lb7);

        JLabel lb8 =new JLabel("Deposite");
        lb8.setBounds(890,10,100,20);
        add(lb8);

        t1 =new JTable();
        t1.setBounds(0,40,1000,400);
        add(t1);

        back = new JButton("Back");
        back.setBounds(450,500,120,30);
        back.addActionListener(this);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.white);
        add(back);

        
        try{
            conn cn =new conn();
            ResultSet rs =cn.s.executeQuery("select * from customer");
            t1.setModel(DbUtils.resultSetToTableModel(rs));

        }catch(Exception e){
            e.printStackTrace();
        }


        getContentPane().setBackground(Color.white);
        setBounds(300,200,1000,600);
        setLayout(null);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent ae){
        setVisible(false);
        new Reception();
    }
    public static void main(String[] args) {
        new Customerinfo();
    }
}
