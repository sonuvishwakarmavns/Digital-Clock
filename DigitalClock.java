import javax.swing.*;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.awt.*;

public class DigitalClock extends JFrame{

    DigitalClock(String s1){
        super(s1);
    }
    DigitalClock(){

    }

    JLabel l1,l2;
    SimpleDateFormat d1,d2;
    String time,day;
    

    void setComponets(){

        l1=new JLabel();
        l2=new JLabel();
        l1.setBounds(50,100,300,50);
        l1.setFont(new Font("Verdana",Font.BOLD,40));
        Color c1=Color.RED;
        Color c2=c1.brighter();
        l1.setForeground(c2);
        l1.setBackground(Color.BLACK);
        l1.setOpaque(true);

        l2.setFont(new Font("Verdana",Font.BOLD,40));
        l2.setForeground(c2);
        l2.setBackground(Color.BLACK);
        l2.setOpaque(true);

        add(l1);
        add(l2);

        l2.setBounds(50,200,300,50);

        d1=new SimpleDateFormat("hh:mm:ss a");
        d2=new SimpleDateFormat("dd:MM:yyyy");
        time=d1.format(Calendar.getInstance().getTime());
        l1.setText(time);

        day=d2.format(Calendar.getInstance().getTime());
        l2.setText(day);
        setTime();
        
        

    }

     void setTime(){
        while(true){
        time=d1.format(Calendar.getInstance().getTime());
        l1.setText(time);
        day=d2.format(Calendar.getInstance().getTime());
        l2.setText(day);
        
        try{
            
            Thread.sleep(1000);

        }
        catch(Exception e1){
            System.out.print(e1);
        }
        }
    }
    public static void main(String args[]){

        DigitalClock dc=new DigitalClock("Digital Clock");
        dc.setVisible(true);
        dc.setSize(400,400);
        dc.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        dc.setLayout(null);
        dc.setComponets();
        

    }

}