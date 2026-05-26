import java.awt.Color;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.border.LineBorder;

public class LoginPage {

    public LoginPage() {

        JFrame frame =
                new JFrame("Advanced QR Generator System Using Java Swing");

        frame.setSize(700, 500);

        frame.setLayout(null);

        frame.setLocationRelativeTo(null);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        
        frame.getContentPane().setBackground(
                new Color(245, 247, 250)
        );

        
        JLabel title =
                new JLabel("USER LOGIN");

        title.setBounds(230, 30, 300, 50);

        title.setFont(
                new Font("Arial", Font.BOLD, 34)
        );

        title.setForeground(
                new Color(0, 102, 204)
        );

        frame.add(title);

        
        JLabel projectTitle =
                new JLabel(
                        "Advanced QR Generator System Using Java Swing"
                );

        projectTitle.setBounds(
                20,
                90,
                650,
                50
        );
        projectTitle.setFont(
                new Font("Arial", Font.BOLD, 24)
        );

        projectTitle.setForeground(Color.WHITE);

        projectTitle.setOpaque(true);

        projectTitle.setBackground(
                new Color(0, 102, 204)
        );

        projectTitle.setHorizontalAlignment(
                JLabel.CENTER
        );

        projectTitle.setBorder(
                BorderFactory.createLineBorder(
                        new Color(0, 70, 150),
                        3
                )
        );

        frame.add(projectTitle);
        
        JLabel userLabel =
                new JLabel("Username");

        userLabel.setBounds(
                140,
                160,
                120,
                30
        );

        userLabel.setFont(
                new Font("Arial", Font.BOLD, 18)
        );

        frame.add(userLabel);

        
        JTextField userField =
                new JTextField();

        userField.setBounds(
                270,
                160,
                250,
                40
        );

        userField.setFont(
                new Font("Arial", Font.PLAIN, 16)
        );

        userField.setBorder(
                BorderFactory.createCompoundBorder(
                        new LineBorder(
                                new Color(180, 180, 180),
                                2
                        ),

                        BorderFactory.createEmptyBorder(
                                5,
                                10,
                                5,
                                10
                        )
                )
        );

        frame.add(userField);

      
        JLabel passLabel =
                new JLabel("Password");

        passLabel.setBounds(
                140,
                230,
                120,
                30
        );

        passLabel.setFont(
                new Font("Arial", Font.BOLD, 18)
        );

        frame.add(passLabel);

       
        JPasswordField passField =
                new JPasswordField();

        passField.setBounds(
                270,
                230,
                250,
                40
        );

        passField.setFont(
                new Font("Arial", Font.PLAIN, 16)
        );

        passField.setBorder(
                BorderFactory.createCompoundBorder(
                        new LineBorder(
                                new Color(180, 180, 180),
                                2
                        ),

                        BorderFactory.createEmptyBorder(
                                5,
                                10,
                                5,
                                10
                        )
                )
        );

        frame.add(passField);

      
        JButton loginBtn =
                new JButton("LOGIN");

        loginBtn.setBounds(
                260,
                330,
                160,
                45
        );

        loginBtn.setBackground(
                new Color(0, 153, 76)
        );

        loginBtn.setForeground(Color.WHITE);

        loginBtn.setFont(
                new Font("Arial", Font.BOLD, 18)
        );

        loginBtn.setFocusPainted(false);

        loginBtn.setBorderPainted(false);

        frame.add(loginBtn);

        
       
        loginBtn.addActionListener(e -> {

            String username =
                    userField.getText();

            String password =
                    new String(
                            passField.getPassword()
                    );

            
            if (username.equals("admin")
                    && password.equals("1234")) {

                JOptionPane.showMessageDialog(
                        frame,
                        "Login Successful!"
                );

                frame.dispose();

               
                Main.main(null);

            } else {

                JOptionPane.showMessageDialog(
                        frame,
                        "Invalid Username or Password!"
                );
            }
        });

        frame.setVisible(true);
    }

    public static void main(String[] args) {

        new LoginPage();
    }
}