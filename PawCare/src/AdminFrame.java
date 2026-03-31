import java.awt.*;
import java.io.*;
import java.util.*;
import javax.swing.*;

public class AdminFrame extends JFrame {
    JButton dateB = new JButton();
    JButton dateD = new JButton();
    JButton exit = new JButton();

    private String selectedDate = null;

    private DefaultListModel<String> transactionListModel = new DefaultListModel<>();
    private JList<String> transactionList = new JList<>(transactionListModel);
    private java.util.List<String> fullTransactions = new ArrayList<>();

    public AdminFrame() {

        ImageIcon logo = new ImageIcon("images/logo_trans.png");
        this.setIconImage(logo.getImage());

        this.setTitle("Admin Window");
        this.setSize(500, 500);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.getContentPane().setBackground(new Color(0xfdffe6));
        this.setResizable(false);

        JLabel title = new JLabel();
        title.setText("Veterinary Transaction System");
        title.setHorizontalAlignment(JLabel.CENTER);
        title.setVerticalAlignment(JLabel.TOP);
        title.setForeground(new Color(0x1842ed));
        title.setFont(new Font("Arial", Font.BOLD,25));
        title.setBounds(40,20,400,50);

        JLabel dateL = new JLabel();
        dateL.setText("Set Available Dates:");
        dateL.setHorizontalAlignment(JLabel.CENTER);
        dateL.setVerticalAlignment(JLabel.CENTER);
        dateL.setForeground(new Color(0x1842ed));
        dateL.setFont(new Font("Arial", Font.BOLD,15));
        dateL.setBounds(-1, 160, 200, 20);

        this.add(dateB);
        dateB.setBounds(50, 190, 100, 20);
        dateB.setText("Set Dates");
        dateB.setFocusable(false);
        dateB.setFont(new Font("Times New Roman", Font.BOLD, 10));
        dateB.addActionListener(e -> addDate());

        this.add(dateD);
        dateD.setBounds(50, 220, 100, 20);
        dateD.setText("Remove Date");
        dateD.setFocusable(false);
        dateD.setFont(new Font("Times New Roman", Font.BOLD, 10));
        dateD.addActionListener(e -> {
            try {
                removeDate();
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Error removing date: " + ex.getMessage());
            }
        });

        JLabel recordLabel = new JLabel("Clients' Records:");
        recordLabel.setBounds(255, 140, 200, 20);
        recordLabel.setForeground(new Color(0x1842ed));
        recordLabel.setFont(new Font("Arial", Font.BOLD,20));

        JScrollPane recordList = new JScrollPane(transactionList);
        recordList.setBounds(220, 170, 240, 160);

        JButton paidButton = new JButton("Mark as Paid");
        paidButton.setBounds(263, 340, 150, 30);
        paidButton.setFont(new Font("Times New Roman", Font.BOLD, 10));
        paidButton.setFocusable(false);
        paidButton.setForeground(new Color(0xffffff));
        paidButton.setBackground(new Color(0x02a322));
        paidButton.addActionListener(e -> markAsPaid());

        JButton receiptB = new JButton();
        receiptB.setBounds(27, 280, 150, 50);
        receiptB.setText("Generate Receipt");
        receiptB.setFocusable(false);
        receiptB.setFont(new Font("Times New Roman", Font.BOLD, 13));
        receiptB.setVisible(true);
        receiptB.addActionListener(e -> generateReceipt());

        this.add(exit);
        exit.setBounds(20, 425, 80, 20);
        exit.setText("EXIT");
        exit.setFocusable(false);
        exit.setFont(new Font("Times New Roman", Font.BOLD, 8));
        exit.addActionListener(e -> dispose());

        this.setLayout(null);
        this.add(title);
        this.add(dateL);
        this.add(dateB);
        this.add(dateD);
        this.add(receiptB);
        this.add(recordLabel);
        this.add(recordList);
        this.add(paidButton);
        this.add(exit);

        loadTransactions();
        this.setVisible(true);
    }

    private void addDate() { // INSERT TRANSACTION (FILE HANDLING)
        File file = new File("date.txt");
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, true))) {
            boolean adding = true;
            while (adding) {
                String date = JOptionPane.showInputDialog(this, "Enter an available date (DD/MM/YYYY):");
                if (date != null && !date.trim().isEmpty()) {
                    writer.write(date);
                    writer.newLine();
                    int choice = JOptionPane.showConfirmDialog(this, "Do you want to add another date?", "Continue?", JOptionPane.YES_NO_OPTION);
                    adding = (choice == JOptionPane.YES_OPTION);
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid or empty date input. Stopping.");
                    break;
                }
            }
            JOptionPane.showMessageDialog(this, "Dates saved successfully!");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error writing to file: " + ex.getMessage());
        }
    }

    public void removeDate() throws IOException { // DELETE TRANSACTION (FILE HANDLING)
        File dateFile = new File("date.txt");
        if (!dateFile.exists()) {
            JOptionPane.showMessageDialog(this, "No available dates yet.");
            return;
        }
        ArrayList<String> dates = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(dateFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    dates.add(line);
                }
            }
        }
        if (dates.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No available dates found.");
            return;
        }
        selectedDate = (String) JOptionPane.showInputDialog(
            this,"Select a date to remove:", "Remove Date", JOptionPane.PLAIN_MESSAGE, null, dates.toArray(), dates.get(0));
        if (selectedDate != null) {
            File tempFile = new File("temp.txt");
            boolean removed = false;
            try (
                BufferedReader reader = new BufferedReader(new FileReader(dateFile));
                BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))
            ) {
                String line;
                while ((line = reader.readLine()) != null) {
                    if (!line.trim().equals(selectedDate)) {
                        writer.write(line);
                        writer.newLine();
                    } else {
                        removed = true;
                    }
                }
            }
            if (removed) {
                if (dateFile.delete() && tempFile.renameTo(dateFile)) {
                    JOptionPane.showMessageDialog(this, "Date \"" + selectedDate + "\" removed successfully.");
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to update the date file.");
                }
            } else {
                tempFile.delete();
                JOptionPane.showMessageDialog(this, "Selected date was not found.");
            }
        }
    }

    private void loadTransactions() {
        transactionListModel.clear();
        fullTransactions.clear();

        File file = new File("transaction.txt");
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    fullTransactions.add(line);
                    String[] parts = line.split(",");
                    if (parts.length >= 5) {
                        transactionListModel.addElement(parts[0].trim() + " - " + parts[3].trim());
                    }
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error reading transaction.txt");
        }
    }

    private void markAsPaid() { // UPDATE TRANSACTION (FILE HANDLING)
        int selectedIndex = transactionList.getSelectedIndex();
        if (selectedIndex == -1) {
            JOptionPane.showMessageDialog(this, "Please select a transaction first.");
            return;
        }

        String selectedLine = fullTransactions.get(selectedIndex);
        String[] parts = selectedLine.split(",");
        if (parts.length < 8) {
            JOptionPane.showMessageDialog(this, "Invalid transaction format.");
            return;
        }

        if (parts[7].trim().equalsIgnoreCase("paid")) {
            JOptionPane.showMessageDialog(this, "This transaction is already marked as paid.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Mark as paid?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) return;

        parts[7] = "paid";
        fullTransactions.set(selectedIndex, String.join(",", parts));

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("transaction.txt"))) {
            for (String line : fullTransactions) {
                writer.write(line);
                writer.newLine();
            }
            JOptionPane.showMessageDialog(this, "Transaction updated to 'paid'.");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error updating file.");
        }
    }

    private void generateReceipt() {
        int selectedIndex = transactionList.getSelectedIndex();
        if (selectedIndex == -1) {
            JOptionPane.showMessageDialog(this, "Please select a transaction.");
            return;
        }

        String line = fullTransactions.get(selectedIndex);
        String[] parts = line.split(",");
        if (parts.length < 8) {
            JOptionPane.showMessageDialog(this, "Invalid transaction format.");
            return;
        }

        JFrame receipt = new JFrame();
        receipt.setTitle("Receipt");
        receipt.setSize(250, 350);
        receipt.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        receipt.setLocationRelativeTo(null);
        receipt.getContentPane().setBackground(new Color(0xfdffe6));
        receipt.setResizable(false);
        receipt.setLayout(null);

        JLabel title = new JLabel("Paw Care™");
        title.setBounds(-30, -30, 300, 90);
        title.setHorizontalAlignment(JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setForeground(new Color(0x1842ed));
        receipt.add(title);

        JLabel subtitle = new JLabel("Transaction");
        subtitle.setBounds(-35, 45, 300, 90);
        subtitle.setHorizontalAlignment(JLabel.CENTER);
        subtitle.setFont(new Font("Arial", Font.BOLD, 20));
        receipt.add(subtitle);

        JLabel info1 = new JLabel("Client: " + parts[0].trim() + " (" + parts[1].trim() + ")");
        info1.setBounds(10, 85, 300, 90);
        info1.setFont(new Font("Arial", Font.PLAIN, 12));
        receipt.add(info1);

        JLabel info2 = new JLabel("Pet: " + parts[3].trim() + " - " + parts[4].trim());
        info2.setBounds(10, 105, 300, 90);
        info2.setFont(new Font("Arial", Font.PLAIN, 12));
        receipt.add(info2);

        JLabel info3 = new JLabel("Service Selected: " + parts[5].trim());
        info3.setBounds(10, 140, 300, 90);
        info3.setFont(new Font("Arial", Font.PLAIN, 12));
        receipt.add(info3);

        JLabel info4 = new JLabel("Total Price: " + parts[6].trim());
        info4.setBounds(10, 180, 300, 90);
        info4.setFont(new Font("Arial", Font.BOLD, 15));
        info4.setForeground(new Color(0x02a322));
        receipt.add(info4);

        JLabel info5 = new JLabel("Digital Receipt Copy");
        info5.setBounds(-30, 250, 300, 90);
        info5.setHorizontalAlignment(JLabel.CENTER);
        info5.setFont(new Font("Arial", Font.BOLD, 15));
        info5.setForeground(new Color(0xdb0000));
        receipt.add(info5);

        receipt.setVisible(true);
    }
}