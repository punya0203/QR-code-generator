import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

import javax.swing.*;
import javax.swing.border.LineBorder;
import javax.swing.filechooser.FileNameExtensionFilter;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;

public class Main {

    static ArrayList<String> history = new ArrayList<>();

    public static void addHoverEffect(
            JButton button,
            Color normalColor,
            Color hoverColor
    ) {

        button.setBackground(normalColor);

        button.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {

                button.setBackground(hoverColor);

                button.setCursor(
                        new Cursor(Cursor.HAND_CURSOR)
                );
            }

            @Override
            public void mouseExited(MouseEvent e) {

                button.setBackground(normalColor);
            }
        });
    }

    public static void main(String[] args) {

        JFrame frame =
                new JFrame("QR Code Generator");

        frame.setSize(700, 830);

        frame.setLayout(null);

        frame.setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        frame.getContentPane().setBackground(
                new Color(245, 247, 250)
        );

        JLabel title =
                new JLabel("QR CODE GENERATOR");

        title.setFont(
                new Font("Arial", Font.BOLD, 30)
        );

        title.setForeground(
                new Color(0, 102, 204)
        );

        title.setBounds(180, 20, 400, 40);

        frame.add(title);

        JLabel subtitle =
                new JLabel(
                        "Generate Stylish QR Codes Easily"
                );

        subtitle.setFont(
                new Font("Arial", Font.PLAIN, 15)
        );

        subtitle.setForeground(
                new Color(100, 100, 100)
        );

        subtitle.setBounds(220, 60, 280, 20);

        frame.add(subtitle);

        JTextField textField =
                new JTextField();

        textField.setBounds(
                120,
                105,
                450,
                42
        );

        textField.setFont(
                new Font("Arial", Font.PLAIN, 16)
        );

        textField.setBorder(
                new LineBorder(
                        new Color(180, 180, 180),
                        2
                )
        );

        frame.add(textField);

        JLabel sizeLabel =
                new JLabel("QR Size");

        sizeLabel.setBounds(
                120,
                170,
                100,
                20
        );

        sizeLabel.setFont(
                new Font("Arial", Font.BOLD, 16)
        );

        frame.add(sizeLabel);

        JSlider sizeSlider =
                new JSlider(100, 500, 300);

        sizeSlider.setBounds(
                240,
                155,
                250,
                50
        );

        sizeSlider.setMajorTickSpacing(100);

        sizeSlider.setPaintTicks(true);

        sizeSlider.setPaintLabels(true);

        sizeSlider.setBackground(
                new Color(245, 247, 250)
        );

        frame.add(sizeSlider);

        JButton generateBtn =
                new JButton("Generate QR");

        generateBtn.setBounds(
                255,
                230,
                180,
                45
        );

        generateBtn.setForeground(Color.WHITE);

        generateBtn.setFocusPainted(false);

        generateBtn.setBorderPainted(false);

        generateBtn.setFont(
                new Font("Arial", Font.BOLD, 16)
        );

        frame.add(generateBtn);

        JButton googleBtn =
                new JButton("Google");

        googleBtn.setBounds(
                50,
                315,
                130,
                42
        );

        googleBtn.setForeground(Color.WHITE);

        googleBtn.setFocusPainted(false);

        googleBtn.setBorderPainted(false);

        frame.add(googleBtn);

        JButton youtubeBtn =
                new JButton("YouTube");

        youtubeBtn.setBounds(
                205,
                315,
                130,
                42
        );

        youtubeBtn.setForeground(Color.WHITE);

        youtubeBtn.setFocusPainted(false);

        youtubeBtn.setBorderPainted(false);

        frame.add(youtubeBtn);

        JButton instaBtn =
                new JButton("Instagram");

        instaBtn.setBounds(
                360,
                315,
                130,
                42
        );

        instaBtn.setForeground(Color.WHITE);

        instaBtn.setFocusPainted(false);

        instaBtn.setBorderPainted(false);

        frame.add(instaBtn);

        JButton whatsappBtn =
                new JButton("WhatsApp");

        whatsappBtn.setBounds(
                515,
                315,
                130,
                42
        );

        whatsappBtn.setForeground(Color.WHITE);

        whatsappBtn.setFocusPainted(false);

        whatsappBtn.setBorderPainted(false);

        frame.add(whatsappBtn);

        JButton chatgptBtn =
                new JButton("ChatGPT");

        chatgptBtn.setBounds(
                255,
                385,
                180,
                42
        );

        chatgptBtn.setForeground(Color.WHITE);

        chatgptBtn.setFocusPainted(false);

        chatgptBtn.setBorderPainted(false);

        frame.add(chatgptBtn);

        JLabel qrText =
                new JLabel("Generated QR");

        qrText.setFont(
                new Font("Arial", Font.BOLD, 22)
        );

        qrText.setBounds(
                255,
                425,
                220,
                30
        );

        frame.add(qrText);

        JLabel qrLabel =
                new JLabel();

        qrLabel.setBounds(
                240,
                470,
                220,
                220
        );

        qrLabel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(180, 180, 180),
                                2
                        ),

                        BorderFactory.createEmptyBorder(
                                10,
                                10,
                                10,
                                10
                        )
                )
        );

        frame.add(qrLabel);

        JLabel dateTimeLabel =
                new JLabel("Generated Time: ");

        dateTimeLabel.setBounds(
                240,
                705,
                300,
                20
        );

        dateTimeLabel.setFont(
                new Font("Arial", Font.BOLD, 14)
        );

        frame.add(dateTimeLabel);

        JButton historyBtn =
                new JButton("History");

        historyBtn.setBounds(
                40,
                735,
                130,
                42
        );

        historyBtn.setForeground(Color.WHITE);

        historyBtn.setFocusPainted(false);

        historyBtn.setBorderPainted(false);

        frame.add(historyBtn);

        JButton clearBtn =
                new JButton("Clear");

        clearBtn.setBounds(
                200,
                735,
                130,
                42
        );

        clearBtn.setForeground(Color.WHITE);

        clearBtn.setFocusPainted(false);

        clearBtn.setBorderPainted(false);

        frame.add(clearBtn);

        JButton downloadBtn =
                new JButton("Download");

        downloadBtn.setBounds(
                360,
                735,
                130,
                42
        );

        downloadBtn.setForeground(Color.WHITE);

        downloadBtn.setFocusPainted(false);

        downloadBtn.setBorderPainted(false);

        frame.add(downloadBtn);

        JButton exitBtn =
                new JButton("Exit");

        exitBtn.setBounds(
                520,
                735,
                130,
                42
        );

        exitBtn.setForeground(Color.WHITE);

        exitBtn.setFocusPainted(false);

        exitBtn.setBorderPainted(false);

        frame.add(exitBtn);

        addHoverEffect(
                generateBtn,
                new Color(0, 153, 76),
                new Color(0, 204, 102)
        );

        addHoverEffect(
                googleBtn,
                new Color(66, 133, 244),
                new Color(100, 160, 255)
        );

        addHoverEffect(
                youtubeBtn,
                Color.RED,
                new Color(255, 80, 80)
        );

        addHoverEffect(
                instaBtn,
                new Color(193, 53, 132),
                new Color(220, 80, 160)
        );

        addHoverEffect(
                whatsappBtn,
                new Color(37, 211, 102),
                new Color(70, 240, 130)
        );

        addHoverEffect(
                chatgptBtn,
                new Color(16, 163, 127),
                new Color(40, 190, 150)
        );

        addHoverEffect(
                historyBtn,
                new Color(80, 80, 80),
                new Color(120, 120, 120)
        );

        addHoverEffect(
                clearBtn,
                new Color(255, 153, 0),
                new Color(255, 190, 50)
        );

        addHoverEffect(
                downloadBtn,
                new Color(0, 102, 204),
                new Color(51, 153, 255)
        );

        addHoverEffect(
                exitBtn,
                new Color(204, 0, 0),
                new Color(255, 50, 50)
        );

        Runnable generateQR = () -> {

            try {

                String data =
                        textField.getText();

                if (data.isEmpty()) {

                    JOptionPane.showMessageDialog(
                            frame,
                            "Enter text or URL!"
                    );

                    return;
                }

                history.add(data);

                int size =
                        sizeSlider.getValue();

                String path =
                        "QRCode.png";

                QRCodeWriter writer =
                        new QRCodeWriter();

                BitMatrix matrix =
                        writer.encode(
                                data,
                                BarcodeFormat.QR_CODE,
                                size,
                                size
                        );

                MatrixToImageWriter.writeToPath(
                        matrix,
                        "PNG",
                        new File(path).toPath()
                );

                ImageIcon icon =
                        new ImageIcon(path);

                Image img =
                        icon.getImage()
                                .getScaledInstance(
                                        220,
                                        220,
                                        Image.SCALE_SMOOTH
                                );

                qrLabel.setIcon(
                        new ImageIcon(img)
                );

                LocalDateTime now =
                        LocalDateTime.now();

                DateTimeFormatter format =
                        DateTimeFormatter.ofPattern(
                                "dd-MM-yyyy hh:mm:ss a"
                        );

                dateTimeLabel.setText(
                        "Generated Time: "
                                + now.format(format)
                );

            } catch (Exception e) {

                e.printStackTrace();
            }
        };

        generateBtn.addActionListener(
                e -> generateQR.run()
        );

        googleBtn.addActionListener(
                e -> textField.setText(
                        "https://www.google.com"
                )
        );

        youtubeBtn.addActionListener(
                e -> textField.setText(
                        "https://www.youtube.com"
                )
        );

        instaBtn.addActionListener(
                e -> textField.setText(
                        "https://www.instagram.com"
                )
        );

        whatsappBtn.addActionListener(
                e -> textField.setText(
                        "https://www.whatsapp.com"
                )
        );

        chatgptBtn.addActionListener(
                e -> textField.setText(
                        "https://chatgpt.com"
                )
        );

        
        historyBtn.addActionListener(e -> {

            if (history.isEmpty()) {

                JOptionPane.showMessageDialog(
                        frame,
                        "No History Found!"
                );

            } else {

                String allHistory = "";

                for (int i = 0;
                     i < history.size();
                     i++) {

                    allHistory +=
                            (i + 1)
                                    + ". "
                                    + history.get(i)
                                    + "\n";
                }

                JOptionPane.showMessageDialog(
                        frame,
                        allHistory
                );
            }
        });

       
        clearBtn.addActionListener(e -> {

            textField.setText("");

            qrLabel.setIcon(null);

            dateTimeLabel.setText(
                    "Generated Time: "
            );
        });

        
        downloadBtn.addActionListener(e -> {

            try {

                JFileChooser fileChooser =
                        new JFileChooser();

                fileChooser.setDialogTitle(
                        "Save QR Code"
                );

                fileChooser.setSelectedFile(
                        new File("MyQRCode.png")
                );

                FileNameExtensionFilter filter =
                        new FileNameExtensionFilter(
                                "PNG Image",
                                "png"
                        );

                fileChooser.setFileFilter(filter);

                int userSelection =
                        fileChooser.showSaveDialog(frame);

                if (userSelection ==
                        JFileChooser.APPROVE_OPTION) {

                    File fileToSave =
                            fileChooser.getSelectedFile();

                    String path =
                            fileToSave.getAbsolutePath();

                    if (!path.endsWith(".png")) {

                        path += ".png";
                    }

                    String data =
                            textField.getText();

                    int size =
                            sizeSlider.getValue();

                    QRCodeWriter writer =
                            new QRCodeWriter();

                    BitMatrix matrix =
                            writer.encode(
                                    data,
                                    BarcodeFormat.QR_CODE,
                                    size,
                                    size
                            );

                    MatrixToImageWriter.writeToPath(
                            matrix,
                            "PNG",
                            new File(path).toPath()
                    );

                    JOptionPane.showMessageDialog(
                            frame,
                            "QR Downloaded Successfully!"
                    );
                }

            } catch (Exception ex) {

                ex.printStackTrace();
            }
        });

       
        exitBtn.addActionListener(e -> {

            System.exit(0);
        });

        frame.setVisible(true);	
    }
}