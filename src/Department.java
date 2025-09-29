import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

import javax.swing.*;
import net.proteanit.sql.*;

public class Department extends JFrame implements ActionListener{
    JTable t1;
    JButton back;

    Department(){
        
        getContentPane().setBackground(Color.white);
    

        t1 =new JTable();
        t1.setBounds(0,50,700,350);
        add(t1);

        JLabel lb1 =new JLabel("Department");
        lb1.setBounds(180,10,100,20);
        add(lb1);
        
        JLabel lb2 =new JLabel("Budget");
        lb2.setBounds(420,10,100,20);
        add(lb2);

        

        back = new JButton("Back");
        back.setBounds(280,400,120,30);
        back.addActionListener(this);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.white);
        add(back);


        try{
            conn cn =new conn();
            ResultSet rs =cn.s.executeQuery("select * from Department");
            t1.setModel(DbUtils.resultSetToTableModel(rs));

        }catch(Exception e){
            e.printStackTrace();
        }

        setBounds(400,200,700,480);
        setLayout(null);
        setVisible(true);

    }
    public void actionPerformed(ActionEvent ae){
        setVisible(false);
        new Reception();
    }
    public static void main(String[] args) {
        new Department();
    }
}

