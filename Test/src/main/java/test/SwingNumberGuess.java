package test;

import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.Random;

public class SwingNumberGuess extends Frame {
    Label number,guess,result,remind;
    TextField guessBox,resultBox;
    Button generate,exit;
    int randomNum=0;
    Dialog pop;

    SwingNumberGuess(){
        setTitle("Guess Number");
        setSize(300,100);
        setLayout(new GridLayout(2,3,5,10));
        setVisible(true);

        number=new Label("The Number is ");
        guess=new Label("Enter your guess");
        guessBox=new TextField();
        guessBox.setEditable(false);
        guessBox.setEchoChar('*');
        resultBox=new TextField();
        generate=new Button("Generate");
        result=new Label("");

        add(number);
        add(guessBox);
        add(generate);
        add(guess);
        add(resultBox);
        add(result);

        generate.addActionListener(e->{
            Random random=new Random();
            randomNum=random.nextInt(100)+1;
            guessBox.setText(String.valueOf(randomNum));
        });

        resultBox.addActionListener(e->{
            try{
                int guess=Integer.parseInt(resultBox.getText());
                if (guess==randomNum){
                    result.setText("Bingo!");
                }else if (guess>randomNum){
                    result.setText("Try Lower");
                }else{
                    result.setText("Try Higher");
                }
            }catch (NumberFormatException evt){
                pop=new Dialog(this);
                remind=new Label("Invalid input data");
                exit=new Button("Ok");
                pop.setLayout(new GridLayout(2,1,20,20));
                pop.setSize(100,100);

                pop.add(remind);
                pop.add(exit);
                pop.setVisible(true);
                exit.addActionListener(ex->{
                    pop.setVisible(false);
                });
            };
        });

        this.addWindowListener(new WindowAdapter(){
            public void windowClosing(WindowEvent e){
                dispose();
            }
        });
    }
    public static void main(String[] args) {
        new SwingNumberGuess();
    }
}