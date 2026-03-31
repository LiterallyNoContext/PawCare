import java.awt.*;
import javax.swing.*;

public class MembersFrame extends JFrame {

    JButton exit = new JButton();

    public MembersFrame() {
        this.setTitle("Project Details");
        this.setSize(500, 500);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.getContentPane().setBackground(new Color(0xfdffe6));
        this.setResizable(false);

        JLabel title = new JLabel();
        title.setText("OOP FINALS PROJECT");
        title.setHorizontalAlignment(JLabel.CENTER);
        title.setVerticalAlignment(JLabel.TOP);
        title.setForeground(new Color(0x1842ed));
        title.setFont(new Font("Arial", Font.BOLD, 25));
        title.setBounds(95, 20, 300, 90);

        JLabel subTitle = new JLabel();
        subTitle.setText("Veterinary Transaction System");
        subTitle.setHorizontalAlignment(JLabel.CENTER);
        subTitle.setVerticalAlignment(JLabel.TOP);
        subTitle.setForeground(new Color(0x000000));
        subTitle.setFont(new Font("Arial", Font.PLAIN, 20));
        subTitle.setBounds(95, 70, 300, 90);

        JLabel groupMembersLabel = new JLabel();
        groupMembersLabel.setText("GROUP MEMBERS:\n");
        groupMembersLabel.setHorizontalAlignment(JLabel.CENTER);
        groupMembersLabel.setVerticalAlignment(JLabel.TOP);
        groupMembersLabel.setForeground(new Color(0x1842ed));
        groupMembersLabel.setFont(new Font("Arial", Font.BOLD, 20));
        groupMembersLabel.setBounds(95, 150, 300, 90);

        JTextArea membersList = new JTextArea();
        membersList.setText( "Rachel Azures\n" + "Miguel Alcazar\n" + "Josef Baboza\n" + "Luis Penabella");
        membersList.setFont(new Font("Arial", Font.PLAIN, 18));
        membersList.setForeground(new Color(0x000000));
        membersList.setBackground(new Color(0xfdffe6));
        membersList.setEditable(false);
        membersList.setOpaque(false); 
        membersList.setBounds(178, 185, 300, 100);

        JLabel submittedToLabel = new JLabel();
        submittedToLabel.setText("SUBMITTED TO:");
        submittedToLabel.setHorizontalAlignment(JLabel.CENTER);
        submittedToLabel.setVerticalAlignment(JLabel.TOP);
        submittedToLabel.setForeground(new Color(0x1842ed));
        submittedToLabel.setFont(new Font("Arial", Font.BOLD, 20));
        submittedToLabel.setBounds(95, 320, 300, 90);

        JLabel submittedToName = new JLabel();
        submittedToName.setText("Sheila J. Saac-Nape");
        submittedToName.setHorizontalAlignment(JLabel.CENTER); 
        submittedToName.setVerticalAlignment(JLabel.TOP);
        submittedToName.setForeground(new Color(0x000000));
        submittedToName.setFont(new Font("Arial", Font.PLAIN, 18));
        submittedToName.setBounds(95, 355, 300, 90);

        this.add(exit);
        exit.setBounds(20, 425, 80, 20);
        exit.setText("EXIT");
        exit.setFocusable(false);
        exit.setFont(new Font("Times New Roman", Font.BOLD, 8));
        exit.addActionListener(e -> dispose());

        this.setLayout(null);
        this.add(title);
        this.add(subTitle);
        this.add(groupMembersLabel);
        this.add(membersList);
        this.add(submittedToLabel);
        this.add(submittedToName);
        this.add(exit);

        this.setVisible(true);
    }
}