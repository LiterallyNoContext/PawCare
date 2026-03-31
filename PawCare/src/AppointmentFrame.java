import java.awt.*;
import java.io.*;
import java.util.*;
import javax.swing.*;

abstract class Person { // ABSTRACTION
    protected String name;

    public Person(String name) {
        this.name = name;
    }

    public abstract String display();
}

class Client extends Person { // INHERITANCE
    private String contact;

    public Client(String name, String contact) {
        super(name);
        this.contact = contact;
    }

    public String getContact() { return contact; } // ENCAPSULATION -> Getters & Setters
    public void setContact(String contact) { this.contact = contact; }

    @Override // POLYMORPHISM -> Runtime Polymorphism (Method Overriding)
    public String display() {
        return name + " (" + contact + ")";
    }
}

class Pet extends Client { // INHERITANCE
    private String petName;
    private String petSpecies;

    public Pet(String name, String contact, String petName, String petSpecies) {
        super(name, contact);
        this.petName = petName;
        this.petSpecies = petSpecies;
    }

    public String getPetName() { return petName; } // ENCAPSULATION -> Getters & Setters
    public void setPetName(String petName) { this.petName = petName; }
    
    public String getPetSpecies() { return petSpecies; }
    public void setPetSpecies(String petSpecies) { this.petSpecies = petSpecies; }

    @Override // POLYMORPHISM -> Runtime Polymorphism (Method Overriding)
    public String display() {
        return petName + " - " + petSpecies;
    }

    @Override
    public String toString() {
        return display();
    }
}

public class AppointmentFrame extends JFrame {

    public String cName;
    public String cContact;
    JButton client = new JButton();
    JLabel currentC = new JLabel();
    JLabel currentDate = new JLabel(); 
    JButton tDate = new JButton();
    JButton cDate = new JButton();
    JButton petB = new JButton();
    JButton serviceB = new JButton();
    JButton receiptB = new JButton();
    JButton exit = new JButton();

    private int total = 0;
    private String serviceName = "";
    private String selectedDate = null;
    private DefaultListModel<Pet> petListModel = new DefaultListModel<>();
    private JList<Pet> petList = new JList<>(petListModel);
    private JScrollPane sPets = new JScrollPane(petList);

    public AppointmentFrame() {
        
        this.setTitle("Appointment Window");
        this.setSize(500, 500);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.getContentPane().setBackground(new Color(0xfdffe6));
        this.setResizable(false);
        
        ImageIcon logo = new ImageIcon("src/images/logo_trans.png");
        Image image = logo.getImage();
        Image scaledImage = image.getScaledInstance(30, 30, Image.SCALE_SMOOTH);
        ImageIcon resizedIcon = new ImageIcon(scaledImage);

        this.setIconImage(logo.getImage());

        JLabel title = new JLabel("Veterinary Transaction System", resizedIcon, JLabel.LEFT);
        title.setHorizontalAlignment(JLabel.CENTER);
        title.setVerticalAlignment(JLabel.TOP);
        title.setForeground(new Color(0x1842ed));
        title.setFont(new Font("Arial", Font.BOLD,25));
        title.setBounds(40,20,400,50);

        JLabel clientName = new JLabel();
        clientName.setText("Client's Info:");
        clientName.setHorizontalAlignment(JLabel.CENTER);
        clientName.setVerticalAlignment(JLabel.CENTER);
        clientName.setForeground(new Color(0x1842ed));
        clientName.setFont(new Font("Arial", Font.BOLD,15));
        clientName.setBounds(-3, 160, 200, 20);

        this.add(client);
        client.setBounds(50, 180, 100, 20);
        client.setText("Add Client");
        client.setFocusable(false);
        client.setFont(new Font("Times New Roman", Font.BOLD, 10));
        client.addActionListener(e -> addClient());

        currentC.setHorizontalAlignment(JLabel.CENTER);
        currentC.setVerticalAlignment(JLabel.CENTER);
        currentC.setForeground(new Color(0x000000));
        currentC.setFont(new Font("Arial", Font.BOLD,12));
        currentC.setBounds(-27, 180, 250, 20);
        currentC.setVisible(false);

        currentDate.setHorizontalAlignment(JLabel.CENTER); 
        currentDate.setVerticalAlignment(JLabel.CENTER); 
        currentDate.setForeground(new Color(0x000000)); 
        currentDate.setFont(new Font("Arial", Font.BOLD,12)); 
        currentDate.setBounds(25, 260, 150, 20); 
        currentDate.setVisible(false); 
        this.add(currentDate); 

        JLabel date = new JLabel();
        date.setText("Tentative Date:");
        date.setHorizontalAlignment(JLabel.CENTER);
        date.setVerticalAlignment(JLabel.CENTER);
        date.setForeground(new Color(0x1842ed));
        date.setFont(new Font("Arial", Font.BOLD,15));
        date.setBounds(0, 240, 200, 20);

        this.add(tDate);
        tDate.setBounds(27, 260, 150, 20);
        tDate.setText("Set Appointment");
        tDate.setFocusable(false);
        tDate.setFont(new Font("Times New Roman", Font.BOLD, 10));
        tDate.addActionListener(e -> showAvailableDates());
        
        this.add(cDate);
        cDate.setBounds(27, 280, 150, 20);
        cDate.setText("Change Date");
        cDate.setFocusable(false);
        cDate.setFont(new Font("Times New Roman", Font.BOLD, 10));
        cDate.addActionListener(e -> showAvailableDates());
        cDate.setVisible(false);


        this.add(receiptB);
        receiptB.setBounds(27, 320, 150, 50);
        receiptB.setText("Generate Receipt");
        receiptB.setFocusable(false);
        receiptB.setFont(new Font("Times New Roman", Font.BOLD, 13));
        receiptB.setVisible(false);
        receiptB.addActionListener(e -> saveReceipt());

        this.add(petB);
        petB.setBounds(263, 120, 150, 40);
        petB.setText("Add Pet(s)");
        petB.setFocusable(false);
        petB.setFont(new Font("Times New Roman", Font.BOLD, 20));
        petB.setForeground(new Color(0xfdffe6));
        petB.setBackground(new Color(0x1842ed));
        petB.setVisible(false);
        petB.addActionListener(e -> addPet());
        
        sPets.setBounds(220, 170, 240, 160);
        sPets.setVisible(false);

        this.add(serviceB);
        serviceB.setBounds(263, 340, 150, 30);
        serviceB.setText("Choose Services");
        serviceB.setFocusable(false);
        serviceB.setFont(new Font("Times New Roman", Font.BOLD, 10));
        serviceB.setForeground(new Color(0xfdffe6));
        serviceB.setBackground(new Color(0x1842ed));
        serviceB.setVisible(false);
        serviceB.addActionListener(e -> chooseService());

        this.add(exit);
        exit.setBounds(20, 425, 80, 20);
        exit.setText("EXIT");
        exit.setFocusable(false);
        exit.setFont(new Font("Times New Roman", Font.BOLD, 8));
        exit.addActionListener(e -> dispose());

        this.setLayout(null);
        this.add(title);
        this.add(clientName);
        this.add(client);
        this.add(currentC);
        this.add(petB);
        this.add(sPets);
        this.add(serviceB);
        this.add(date);
        this.add(tDate);
        this.add(cDate);
        this.add(exit);

        this.setVisible(true);
    }

    private void addClient() {
        String name = JOptionPane.showInputDialog("Enter client name:");
        cName = name;
        String contact = JOptionPane.showInputDialog("Enter contact info:");
        cContact = contact;
        if (name != null && contact != null) {
            Client c = new Client(name, contact);
            currentC.setText("" + c.display());
            petB.setVisible(true);
            client.setVisible(false);
            currentC.setVisible(true);
            sPets.setVisible(true);
        }
    }

    private void addPet() {
        if (selectedDate == null) {
            JOptionPane.showMessageDialog(this, "Please select a date first.", "No Date Selected", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String name = JOptionPane.showInputDialog(this, "Enter pet's name:");
        String species = JOptionPane.showInputDialog(this, "Enter pet's species (Dog/Cat):");

        if (name != null && species != null && !name.isEmpty() && !species.isEmpty()) {
            Pet p = new Pet(cName, cContact, name, species);
            System.out.println(cName +"("+ cContact + ") " + p.display());
            petListModel.addElement(p);
            serviceB.setVisible(true);
        }
    }

    private void showAvailableDates() { 
        File dateFile = new File("date.txt");
        if (!dateFile.exists()) {
            JOptionPane.showMessageDialog(this, "No available dates yet.");
            return;
        }

        ArrayList<String> dates = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(dateFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) dates.add(line);
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error reading date.txt");
            return;
        }

        if (dates.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No available dates found.");
            return;
        }

        selectedDate = (String) JOptionPane.showInputDialog(
                this,
                "Select an available appointment date:",
                "Choose Date",
                JOptionPane.PLAIN_MESSAGE,
                null,
                dates.toArray(),
                dates.get(0)
        );

        if (selectedDate != null) {
            currentDate.setText("" + selectedDate);
            cDate.setVisible(true);
            tDate.setVisible(false);
            currentDate.setVisible(true);
        }
    }

    private void chooseService() {
        Pet selectedPet = petList.getSelectedValue();

        if (selectedPet == null) {
            JOptionPane.showMessageDialog(this, "Please select a pet first.", "No Pet Selected", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String species = selectedPet.getPetSpecies().trim().toLowerCase();
        String groomingPrice = species.equals("cat") ? "Full Grooming (₱1000)" : "Full Grooming (₱900)";
        int groomingCost = species.equals("cat") ? 1000 : 900;

        String[] options = {"Consultation (₱500)", "Vaccination (₱300)", groomingPrice};

        String selectedService = (String) JOptionPane.showInputDialog(this, "Choose a service for " + selectedPet.getPetName() + ":", "Service Selection", JOptionPane.PLAIN_MESSAGE, null, options, options[0]);

        if (selectedService != null) {

            if (selectedService.contains("Consultation")) {
                total = 500;
                serviceName = "Consultation";
            } else if (selectedService.contains("Vaccination")) {
                total = 300;
                serviceName = "Vaccination";
            } else if (selectedService.contains("Grooming")) {
                total = groomingCost;
                serviceName = "Full Grooming";
            }
            receiptB.setVisible(true);
        }
    }
    public void saveReceipt() {
        Pet selectedPet = petList.getSelectedValue();
    
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter("transaction.txt", true));
            writer.write(cName + "," + cContact + "," + selectedDate + "," + selectedPet.getPetName() + "," + selectedPet.getPetSpecies() + "," + serviceName + "," + total + "," + "Unpaid");
            writer.newLine();
            writer.close();
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error creating transaction");
            return;
        }

        JFrame receipt = new JFrame();
        JLabel title = new JLabel();
        
        title.setText("Paw Care™");
        title.setHorizontalAlignment(JLabel.CENTER);
        title.setVerticalAlignment(JLabel.TOP);
        title.setForeground(new Color(0x1842ed));
        title.setFont(new Font("Arial", Font.BOLD,20));
        title.setBounds(-30,20,300,90);

        JLabel title1 = new JLabel();
        title1.setText("Transaction");
        title1.setHorizontalAlignment(JLabel.CENTER);
        title1.setVerticalAlignment(JLabel.CENTER);
        title1.setForeground(new Color(0x000000));
        title1.setFont(new Font("Arial", Font.BOLD,20));
        title1.setBounds(-35,45,300,90);

        JLabel info1 = new JLabel();
        info1.setText("Client: " + cName + " (" + cContact + ")");
        info1.setHorizontalAlignment(JLabel.LEFT);
        info1.setVerticalAlignment(JLabel.CENTER);
        info1.setForeground(new Color(0x000000));
        info1.setFont(new Font("Arial", Font.PLAIN,12));
        info1.setBounds(10,85,300,90);

        JLabel info2 = new JLabel();
        info2.setText("Pet: "  + selectedPet.getPetName() + " - " + selectedPet.getPetSpecies());
        info2.setHorizontalAlignment(JLabel.LEFT);
        info2.setVerticalAlignment(JLabel.CENTER);
        info2.setForeground(new Color(0x000000));
        info2.setFont(new Font("Arial", Font.PLAIN,12));
        info2.setBounds(10,105,300,90);

        JLabel info3 = new JLabel();
        info3.setText("Service Selected: " + serviceName);
        info3.setHorizontalAlignment(JLabel.LEFT);
        info3.setVerticalAlignment(JLabel.CENTER);
        info3.setForeground(new Color(0x000000));
        info3.setFont(new Font("Arial", Font.PLAIN,12));
        info3.setBounds(10,140,300,90);

        JLabel info4 = new JLabel();
        info4.setText("Total Price: " + total);
        info4.setHorizontalAlignment(JLabel.LEFT);
        info4.setVerticalAlignment(JLabel.CENTER);
        info4.setForeground(new Color(0x02a322));
        info4.setFont(new Font("Arial", Font.BOLD,15));
        info4.setBounds(10,180,300,90);

        JLabel title2 = new JLabel();
        title2.setText("Digital Receipt Copy");
        title2.setHorizontalAlignment(JLabel.CENTER);
        title2.setVerticalAlignment(JLabel.CENTER);
        title2.setForeground(new Color(0xdb0000));
        title2.setFont(new Font("Arial", Font.BOLD,15));
        title2.setBounds(-30,250,300,90);

        receipt.setLayout(null);
        receipt.add(title);
        receipt.add(title1);
        receipt.add(info1);
        receipt.add(info2);
        receipt.add(info3);
        receipt.add(info4);
        receipt.add(title2);

        receipt.setTitle("Receipt");
        receipt.setSize(250, 350);
        receipt.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        receipt.setLocationRelativeTo(null);
        receipt.getContentPane().setBackground(new Color(0xfdffe6));
        receipt.setResizable(false);

        receipt.setVisible(true);
        receiptB.setVisible(false);
    }
}