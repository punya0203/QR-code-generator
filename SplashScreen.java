import java.awt.Color;
import java.awt.Font;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JProgressBar;

public class SplashScreen {

    public SplashScreen() {

        JFrame splash =
                new JFrame();

        splash.setSize(500, 300);

        splash.setLayout(null);

        splash.setLocationRelativeTo(null);

        splash.getContentPane().setBackground(
                new Color(20, 20, 30)
        );

        
        JLabel title =
                new JLabel("QR CODE GENERATOR");

        title.setBounds(90, 70, 350, 40);

        
        title.setFont(
                new Font("Arial", Font.BOLD, 28)
        );

        title.setForeground(Color.WHITE);

        splash.add(title);

        
        JLabel sub =
                new JLabel("Loading Please Wait...");

        sub.setBounds(150, 120, 250, 30);

        sub.setFont(
                new Font("Arial", Font.PLAIN, 18)
        );

        sub.setForeground(Color.LIGHT_GRAY);

        splash.add(sub);

       
        JProgressBar bar =
                new JProgressBar();

        bar.setBounds(80, 190, 320, 25);

        bar.setStringPainted(true);

        splash.add(bar);

        splash.setUndecorated(true);

        splash.setVisible(true);

        
        try {

            for (int i = 0; i <= 100; i++) {

                Thread.sleep(25);

                bar.setValue(i);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        splash.dispose();

        new LoginPage();
    }

    public static void main(String[] args) {

        new SplashScreen();
    }
}