import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

import javax.swing.*;
import net.proteanit.sql.DbUtils;

public class Room extends JFrame implements ActionListener{
    JTable t1;
    JButton back;

    Room(){
        
        getContentPane().setBackground(Color.white);
    

        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/eight.jpg"));
        Image i2=i1.getImage().getScaledInstance(600, 600,Image.SCALE_DEFAULT);
        ImageIcon i3= new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(500,0,600,600);
        add(image);

        t1 =new JTable();
        t1.setBounds(0,40,500,400);
        add(t1);

        JLabel lb1 =new JLabel("Room Number");
        lb1.setBounds(10,10,100,20);
        add(lb1);
        
        JLabel lb2 =new JLabel("Availability");
        lb2.setBounds(120,10,100,20);
        add(lb2);

        
        JLabel lb3=new JLabel("Status");
        lb3.setBounds(220,10,100,20);
        add(lb3);


        
        JLabel lb4=new JLabel("Price");
        lb4.setBounds(320,10,100,20);
        add(lb4);

        
        JLabel lb5 =new JLabel("Bed Type");
        lb5.setBounds(410,10,100,20);
        add(lb5);

        back = new JButton("Back");
        back.setBounds(200,500,120,30);
        back.addActionListener(this);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.white);
        add(back);


        try{
            conn cn =new conn();
            ResultSet rs =cn.s.executeQuery("select * from room");
            t1.setModel(DbUtils.resultSetToTableModel(rs));

        }catch(Exception e){
            e.printStackTrace();
        }

        setBounds(300,200,1050,600);
        setLayout(null);
        setVisible(true);

    }
    public void actionPerformed(ActionEvent ae){
        setVisible(false);
        new Reception();
    }
    public static void main(String[] args) {
        new Room();
    }
}

