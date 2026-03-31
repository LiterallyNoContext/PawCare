import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class MainFrame extends JFrame implements ActionListener {

    JButton appoint = new JButton();
    JButton services = new JButton();
    JButton log = new JButton();
    JButton members = new JButton();

    public MainFrame() {

        /*ImageIcon logo = new ImageIcon("images/logo_trans.png");
        Image image = logo.getImage();
        Image scaledImage = image.getScaledInstance(40, 40, Image.SCALE_SMOOTH);
        ImageIcon resizedIcon = new ImageIcon(scaledImage);

        this.setIconImage(logo.getImage());*/

        JLabel title = new JLabel("Paw Care™", /*resizedIcon,*/ JLabel.LEFT);
        title.setHorizontalTextPosition(JLabel.RIGHT);
        title.setVerticalTextPosition(JLabel.CENTER);
        title.setIconTextGap(10);
        title.setFont(new Font("Arial", Font.BOLD, 25));
        title.setForeground(new Color(0x1842ed));
        title.setBounds(150, 20, 400, 50);

        this.add(appoint);
        appoint.setBounds(122,150,250,40);
        appoint.setText("APPOINTMENT");
        appoint.setFocusable(false);
        appoint.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        appoint.addActionListener(e -> addAppoint());

        this.add(services);
        services.setBounds(122,220,250,40);
        services.setText("SERVICES");
        services.setFocusable(false);
        services.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        services.addActionListener(e -> addServices());

        this.add(log);
        log.setBounds(20, 425, 80, 20);
        log.setText("ADMIN");
        log.setFocusable(false);
        log.setFont(new Font("Times New Roman", Font.BOLD, 8));
        log.addActionListener(e -> adminLogin());

        this.add(members);
        members.setBounds(390, 425, 80, 20);
        members.setText("MEMBERS");
        members.setFocusable(false);
        members.setFont(new Font("Times New Roman", Font.BOLD, 8));
        members.addActionListener(e -> showMembers());

        this.setLayout(null);
        this.add(title);
        this.add(appoint);
        this.add(services);
        this.add(log);
        this.add(members);

        this.setVisible(true);
        this.setSize(500,500);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("Paw Care Menu");
        this.setLocationRelativeTo(null);
        this.getContentPane().setBackground(new Color(0xfdffe6));
        this.setResizable(false);
    }

    public void addAppoint() {
        new AppointmentFrame();
    }

    public void addServices() {
        new ServicesFrame();
    }

    public void adminLogin() {
        String pass = JOptionPane.showInputDialog(this, "Enter Admin Password:", "Admin Login", JOptionPane.PLAIN_MESSAGE);

        if (pass == null) {
            return;
        }

        if (pass.equals("VetAdmin")) {
            new AdminFrame();
        } else {
            JOptionPane.showMessageDialog(this, "Wrong Password!", "Access Denied", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void showMembers() {
        new MembersFrame();
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
    }

    public static void main(String[] args) {
        new MainFrame();
    }
}
