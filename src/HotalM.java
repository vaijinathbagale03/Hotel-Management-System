import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

public  class HotalM extends JFrame implements ActionListener {
    HotalM(){
        setSize(1366, 565);
        setLocation(100, 100);
        setLayout(null);
        ImageIcon I1= new ImageIcon(ClassLoader.getSystemResource("icons/first.jpg"));
        JLabel jl =new JLabel(I1);
        jl.setBounds(0,0,1366,565 );
        add(jl);
        JLabel text=new JLabel("HOTAL MANAGEMENT SYSTEM");
        text.setBounds(20,430,1000,90 );
        text.setForeground(Color.white);
        text.setFont(new Font("serif",Font.PLAIN,50));
        jl.add(text);
    
        JButton next =new JButton("Next");
        next.setBounds(1150,450,150,50);
        next.setBackground(Color.white);
        next.setForeground(Color.black);
        next.addActionListener(this);
        next.setFont(new Font("serif",Font.PLAIN,24));
        jl.add(next);
        setVisible(true);

    }
    public void actionPerformed(ActionEvent e){
         setVisible(false);
         new Login();
     }
    public static void main(String[] args) {
        new HotalM();
    }

     
}