import java.awt.*;
import javax.swing.*;

public class ServicesFrame extends JFrame {

    JButton exit = new JButton();

    public ServicesFrame() {
        this.setTitle("Services Window");
        this.setSize(500, 500);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.getContentPane().setBackground(new Color(0xfdffe6));
        this.setResizable(false);

        /*ImageIcon logo = new ImageIcon("images/logo_trans.png");
        Image sym = logo.getImage();
        Image scaledSym = sym.getScaledInstance(40, 40, Image.SCALE_SMOOTH);
        ImageIcon resizedImage = new ImageIcon(scaledSym);*/

        JLabel title = new JLabel("SERVICES", /*resizedImage,*/ JLabel.LEFT);
        title.setHorizontalAlignment(JLabel.CENTER);
        title.setVerticalAlignment(JLabel.TOP);
        title.setForeground(new Color(0x1842ed));
        title.setFont(new Font("Arial", Font.BOLD,35));
        title.setBounds(95,20,300,90);
       
        ImageIcon ckbord = new ImageIcon("images/chkbord.png");
        Image img = ckbord.getImage();
        Image scaledImg = img.getScaledInstance(45, 45, Image.SCALE_SMOOTH); 
        ImageIcon resize = new ImageIcon(scaledImg);

        this.setIconImage(ckbord.getImage());

        JLabel consult = new JLabel("Consultation", resize, JLabel.CENTER);
        consult.setHorizontalAlignment(JLabel.CENTER);
        consult.setVerticalAlignment(JLabel.TOP);
        consult.setForeground(new Color(0x1842ed));
        consult.setFont(new Font("Arial", Font.BOLD,20));
        consult.setBounds(-30,115,300,90);

        JLabel cPrice = new JLabel();
        cPrice.setText("₱500");
        cPrice.setHorizontalAlignment(JLabel.CENTER);
        cPrice.setVerticalAlignment(JLabel.TOP);
        cPrice.setForeground(new Color(0x000000));
        cPrice.setFont(new Font("Arial", Font.BOLD,20));
        cPrice.setBounds(-30,150,300,90);

        ImageIcon vacIcon = new ImageIcon("images/syring.png");
        Image image = vacIcon.getImage();
        Image scaledImage = image.getScaledInstance(45, 45, Image.SCALE_SMOOTH); 
        ImageIcon resizedIcon = new ImageIcon(scaledImage);

        this.setIconImage(vacIcon.getImage());

        JLabel vaccine = new JLabel("Vaccination", resizedIcon, JLabel.CENTER);
        vaccine.setHorizontalAlignment(JLabel.CENTER);
        vaccine.setVerticalAlignment(JLabel.TOP);
        vaccine.setForeground(new Color(0x1842ed));
        vaccine.setFont(new Font("Arial", Font.BOLD,20));
        vaccine.setBounds(220,115,300,90);

        JLabel vPrice = new JLabel();
        vPrice.setText("₱300");
        vPrice.setHorizontalAlignment(JLabel.CENTER);
        vPrice.setVerticalAlignment(JLabel.TOP);
        vPrice.setForeground(new Color(0x000000));
        vPrice.setFont(new Font("Arial", Font.BOLD,20));
        vPrice.setBounds(220,150,300,90);

        ImageIcon gromIcon = new ImageIcon("images/grom.png");
        Image image2 = gromIcon.getImage();
        Image scaledImage2 = image2.getScaledInstance(45, 45, Image.SCALE_SMOOTH); 
        ImageIcon resizedIcon2 = new ImageIcon(scaledImage2);

        JLabel groom = new JLabel("Full Grooming Package", resizedIcon2, JLabel.CENTER);
        groom.setHorizontalAlignment(JLabel.CENTER);
        groom.setVerticalAlignment(JLabel.TOP);
        groom.setForeground(new Color(0x1842ed));
        groom.setFont(new Font("Arial", Font.BOLD,20));
        groom.setBounds(95, 250, 300,90);

        JLabel catP = new JLabel();
        catP.setText("Cat: ₱1000");
        catP.setHorizontalAlignment(JLabel.CENTER);
        catP.setVerticalAlignment(JLabel.TOP);
        catP.setForeground(new Color(0x000000));
        catP.setFont(new Font("Arial", Font.BOLD,20));
        catP.setBounds(95, 290,300,90);

        JLabel dogP = new JLabel();
        dogP.setText("Dog: ₱900");
        dogP.setHorizontalAlignment(JLabel.CENTER);
        dogP.setVerticalAlignment(JLabel.TOP);
        dogP.setForeground(new Color(0x000000));
        dogP.setFont(new Font("Arial", Font.BOLD,20));
        dogP.setBounds(95, 320,300,90);

        this.add(exit);
        exit.setBounds(20, 425, 80, 20);
        exit.setText("EXIT");
        exit.setFocusable(false);
        exit.setFont(new Font("Times New Roman", Font.BOLD, 8));
        exit.addActionListener(e -> dispose());

        this.setLayout(null);
        this.add(title);
        this.add(consult);
        this.add(vaccine);
        this.add(cPrice);
        this.add(vPrice);
        this.add(groom);
        this.add(catP);
        this.add(dogP);
        this.add(exit);

        this.setVisible(true);
    }
}