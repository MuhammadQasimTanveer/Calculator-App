package scientificcalculator;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class ScientificCalculator 
{
    public static double firstVal, secondVal, resultVal;
    public static char op;
    
    
    public static void main(String[] args) 
    {
        JFrame MainFrame = new JFrame("Calculator");
        MainFrame.setVisible(true);
        MainFrame.setSize(300, 400);
        MainFrame.setLocation(500, 200);
        MainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        Font myFont = new Font("Baloo Bhaijaan",Font.BOLD,24);
        JLabel calLB = new JLabel("* CALCULATOR *");
        calLB.setFont(myFont);
        calLB.setForeground(Color.red);
        
        JTextField calTF = new JTextField("",300);
        //calTF.setEditable(false);
        
        JButton equalBTN = new JButton("=");
        equalBTN.setPreferredSize(new Dimension(300,50));
        JButton clearBTN = new JButton("C");

        JPanel FPanel = new JPanel(new FlowLayout());
        JPanel GPanel2x1 = new JPanel(new GridLayout(2,1));
        JPanel GPanel4x4 = new JPanel(new GridLayout(4,4));
        JPanel BPanel = new JPanel(new BorderLayout());
        
        MainFrame.add(BPanel);
        BPanel.add(GPanel2x1,BorderLayout.NORTH);
        GPanel2x1.add(FPanel);
        FPanel.add(calLB);
        GPanel2x1.add(calTF);
        
        BPanel.add(clearBTN,BorderLayout.EAST);
        BPanel.add(equalBTN,BorderLayout.SOUTH);
        
        BPanel.add(GPanel4x4,BorderLayout.CENTER);
        
        String[] ButtonLabel = {"7","8","9","/","4","5","6","x","1","2","3","-","0",".","+/-","+"};
        
        for(int i = 0; i < ButtonLabel.length; i++){
            JButton GridBTN = new JButton(ButtonLabel[i]);
            GPanel4x4.add(GridBTN);
            
            GridBTN.addActionListener(new ActionListener(){
                @Override
                public void actionPerformed(ActionEvent e) {
                    String Current = calTF.getText();
                    String Clicked = GridBTN.getText();
                    
                    if(Clicked.matches("[0-9]") || Clicked.equals(".")){
                        calTF.setText(Current +""+Clicked);
                    }
                    else if(Clicked.equals("+") || Clicked.equals("-") || Clicked.equals("x") || Clicked.equals("/")){
                        firstVal = Double.parseDouble(calTF.getText());
                        System.out.println(firstVal);
                        op = Clicked.charAt(0);
                        
                        calTF.setText("");
                    }
                }
            });
        }
        
        equalBTN.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                secondVal = Double.parseDouble(calTF.getText());
                
                switch(op){
                    case '+':
                        resultVal = firstVal + secondVal;
                        calTF.setText(Double.toString(resultVal));
                        break;
                    case '-':
                        resultVal = firstVal - secondVal;
                        calTF.setText(Double.toString(resultVal));
                        break;
                    case 'x':
                        resultVal = firstVal * secondVal;
                        calTF.setText(Double.toString(resultVal));
                        break;
                    case '/':
                        resultVal = firstVal / secondVal;
                        calTF.setText(Double.toString(resultVal));
                        break;
                    default:
                        calTF.setText("Invalid Operator");
                }
            }
        });
        clearBTN.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                calTF.setText("");
                firstVal = 0.0;
                secondVal = 0.0;
                op = ' ';
            }
        });  
    }
}