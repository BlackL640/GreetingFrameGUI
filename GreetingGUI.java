/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ac.za.tut.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.BevelBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;

/**
 *
 * @author POL-1-G1B-17
 */
public class GreetingGUI extends JFrame{
// panels
private JPanel namePnl;
private JPanel surnamePnl;
private JPanel nameAndSurnamePnl;
private JPanel greetingsAreaPnl;
private JPanel btnsPnl;
private JPanel mainPnl;
private JPanel headingPnl;
 //labels
private JLabel headingLbl;
private JLabel nameLbl;
private JLabel surnameLbl;
//textfield
private JTextField nameTxtFld;
private JTextField surnameTxtFld;
// textarea
private JTextArea greetingsTxtArea;
 //buttons
private JButton greetBtn; 
private JButton clearBtn;
private JButton exitBtn;   
    public GreetingGUI() {
 //configure GUI      
       setLayout(new FlowLayout());
       setTitle("Greetings UI");
       setSize(500,550);
       setBackground(Color.YELLOW);
 //creat GUI
       namePnl = new JPanel(new FlowLayout());
       surnamePnl= new JPanel (new FlowLayout());
       nameAndSurnamePnl = new JPanel (new GridLayout(2,1));
       greetingsAreaPnl= new JPanel (new BorderLayout());
       btnsPnl= new JPanel (new FlowLayout());
       mainPnl = new JPanel (new BorderLayout());
       headingPnl = new JPanel (new FlowLayout(FlowLayout.CENTER));
       headingPnl.setBorder(new BevelBorder(BevelBorder.RAISED));
// create text fields
nameTxtFld = new JTextField(20);
surnameTxtFld = new JTextField(20);
//create text area 
greetingsTxtArea = new JTextArea(25,40);
greetingsTxtArea.setEditable(false);
greetingsTxtArea.setText("Hello [name] [surname]");
//create button
greetBtn= new JButton("Greet");
clearBtn = new JButton("Clear");
exitBtn = new JButton("Eixt");
// add name label textfield to the name panel
namePnl.add(nameLbl);
namePnl.add(nameTxtFld);
// add surname label textfield to the surname panel
surnamePnl.add(surnameLbl);
surnamePnl.add(surnameTxtFld);
// add the name and surname pnl to the collective pnl
nameAndSurnamePnl.add(namePnl);
nameAndSurnamePnl.add(surnamePnl);
// add the greetings Area
greetingsAreaPnl.add(greetingsTxtArea);
greetingsAreaPnl.setBorder(new TitledBorder(new LineBorder(Color.BLACK,1),"Greetings Text"));
// add buttons to thier panle
btnsPnl.add(greetBtn);
btnsPnl.add(clearBtn);
btnsPnl.add(exitBtn);
headingPnl.add(headingLbl);
//add the main panels to the main pnl
mainPnl.add(nameAndSurnamePnl,BorderLayout.NORTH);
mainPnl.add(greetingsAreaPnl,BorderLayout.CENTER);
mainPnl.add(btnsPnl,BorderLayout.SOUTH);
//add the main pnl to the frames pnl
add(headingPnl,BorderLayout.NORTH);
add(mainPnl,BorderLayout.NORTH);
//make the frame visible
setVisible(true);


    }
    
}
