package gymManagementSystem;


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;

public class GymGUI extends JFrame {
    private ArrayList<GymMember> members = new ArrayList<>();
    private JTextField idField, nameField, locationField, phoneField, emailField, dobField, 
                      startDateField, referralField, paidAmountField, removalReasonField, trainerField;
    private JRadioButton maleRadio, femaleRadio;
    private JComboBox<String> planCombo;
    private JTextField regularPriceField, premiumChargeField, discountField;
    private ButtonGroup genderGroup;

    public GymGUI() {
        setTitle("Gym Management System");
        setSize(600, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(18, 2));

        // Initialize text fields
        idField = new JTextField();
        nameField = new JTextField();
        locationField = new JTextField();
        phoneField = new JTextField();
        emailField = new JTextField();
        dobField = new JTextField();
        startDateField = new JTextField();
        referralField = new JTextField();
        paidAmountField = new JTextField();
        removalReasonField = new JTextField();
        trainerField = new JTextField();

        // Gender radio buttons
        maleRadio = new JRadioButton("Male");
        femaleRadio = new JRadioButton("Female");
        genderGroup = new ButtonGroup();
        genderGroup.add(maleRadio);
        genderGroup.add(femaleRadio);

        // Plan combo box
        planCombo = new JComboBox<>(new String[]{"basic", "standard", "deluxe"});

        // Non-editable fields
        regularPriceField = new JTextField("6500.0");
        regularPriceField.setEditable(false);
        premiumChargeField = new JTextField("50000.0");
        premiumChargeField.setEditable(false);
        discountField = new JTextField("0.0");
        discountField.setEditable(false);

        // Add components to frame
        add(new JLabel("ID:"));
        add(idField);
        add(new JLabel("Name:"));
        add(nameField);
        add(new JLabel("Location:"));
        add(locationField);
        add(new JLabel("Phone:"));
        add(phoneField);
        add(new JLabel("Email:"));
        add(emailField);
        add(new JLabel("Gender:"));
        add(maleRadio);
        add(new JLabel(""));
        add(femaleRadio);
        add(new JLabel("DOB:"));
        add(dobField);
        add(new JLabel("Membership Start Date:"));
        add(startDateField);
        add(new JLabel("Referral Source:"));
        add(referralField);
        add(new JLabel("Paid Amount:"));
        add(paidAmountField);
        add(new JLabel("Removal Reason:"));
        add(removalReasonField);
        add(new JLabel("Trainer's Name:"));
        add(trainerField);
        add(new JLabel("Plan:"));
        add(planCombo);
        add(new JLabel("Regular Plan Price:"));
        add(regularPriceField);
        add(new JLabel("Premium Plan Charge:"));
        add(premiumChargeField);
        add(new JLabel("Discount Amount:"));
        add(discountField);

        // Buttons
        JButton addRegularBtn = new JButton("Add Regular Member");
        JButton addPremiumBtn = new JButton("Add Premium Member");
        JButton activateBtn = new JButton("Activate Membership");
        JButton deactivateBtn = new JButton("Deactivate Membership");
        JButton markAttendanceBtn = new JButton("Mark Attendance");
        JButton upgradePlanBtn = new JButton("Upgrade Plan");
        JButton calculateDiscountBtn = new JButton("Calculate Discount");
        JButton revertRegularBtn = new JButton("Revert Regular Member");
        JButton revertPremiumBtn = new JButton("Revert Premium Member");
        JButton payDueBtn = new JButton("Pay Due Amount");
        JButton displayBtn = new JButton("Display");
        JButton clearBtn = new JButton("Clear");
        JButton saveBtn = new JButton("Save to File");

        // Add buttons to frame
        add(addRegularBtn);
        add(addPremiumBtn);
        add(activateBtn);
        add(deactivateBtn);
        add(markAttendanceBtn);
        add(upgradePlanBtn);
        add(calculateDiscountBtn);
        add(revertRegularBtn);
        add(revertPremiumBtn);
        add(payDueBtn);
        add(displayBtn);
        add(clearBtn);
        add(saveBtn);

        // Event listeners
        addRegularBtn.addActionListener(e -> addRegularMember());
        addPremiumBtn.addActionListener(e -> addPremiumMember());
        activateBtn.addActionListener(e -> activateMembership());
        deactivateBtn.addActionListener(e -> deactivateMembership());
        markAttendanceBtn.addActionListener(e -> markAttendance());
        upgradePlanBtn.addActionListener(e -> upgradePlan());
        calculateDiscountBtn.addActionListener(e -> calculateDiscount());
        revertRegularBtn.addActionListener(e -> revertRegularMember());
        revertPremiumBtn.addActionListener(e -> revertPremiumMember());
        payDueBtn.addActionListener(e -> payDueAmount());
        displayBtn.addActionListener(e -> displayMembers());
        clearBtn.addActionListener(e -> clearFields());
        saveBtn.addActionListener(e -> saveToFile());

        setVisible(true);
    }

    private void addRegularMember() {
        try {
            int id = Integer.parseInt(idField.getText());
            if (isIdDuplicate(id)) {
                JOptionPane.showMessageDialog(this, "Member ID already exists.");
                return;
            }
            String name = nameField.getText();
            String location = locationField.getText();
            String phone = phoneField.getText();
            String email = emailField.getText();
            String gender = maleRadio.isSelected() ? "Male" : femaleRadio.isSelected() ? "Female" : "";
            String dob = dobField.getText();
            String startDate = startDateField.getText();
            String referral = referralField.getText();

            RegularMember member = new RegularMember(id, name, location, phone, email, gender, dob, startDate, referral);
            members.add(member);
            JOptionPane.showMessageDialog(this, "Regular Member added successfully.");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid ID format.");
        }
    }

    private void addPremiumMember() {
        try {
            int id = Integer.parseInt(idField.getText());
            if (isIdDuplicate(id)) {
                JOptionPane.showMessageDialog(this, "Member ID already exists.");
                return;
            }
            String name = nameField.getText();
            String location = locationField.getText();
            String phone = phoneField.getText();
            String email = emailField.getText();
            String gender = maleRadio.isSelected() ? "Male" : femaleRadio.isSelected() ? "Female" : "";
            String dob = dobField.getText();
            String startDate = startDateField.getText();
            String trainer = trainerField.getText();

            PremiumMember member = new PremiumMember(id, name, location, phone, email, gender, dob, startDate, trainer);
            members.add(member);
            JOptionPane.showMessageDialog(this, "Premium Member added successfully.");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid ID format.");
        }
    }

    private boolean isIdDuplicate(int id) {
        for (GymMember member : members) {
            if (member.getId() == id) {
                return true;
            }
        }
        return false;
    }

    private GymMember findMember(int id) {
        for (GymMember member : members) {
            if (member.getId() == id) {
                return member;
            }
        }
        return null;
    }

    private void activateMembership() {
        try {
            int id = Integer.parseInt(idField.getText());
            GymMember member = findMember(id);
            if (member == null) {
                JOptionPane.showMessageDialog(this, "Member ID not found.");
                return;
            }
            member.activateMembership();
            JOptionPane.showMessageDialog(this, "Membership activated successfully.");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid ID format.");
        }
    }

    private void deactivateMembership() {
        try {
            int id = Integer.parseInt(idField.getText());
            GymMember member = findMember(id);
            if (member == null) {
                JOptionPane.showMessageDialog(this, "Member ID not found.");
                return;
            }
            member.deactivateMembership();
            JOptionPane.showMessageDialog(this, "Membership deactivated successfully.");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid ID format.");
        }
    }

    private void markAttendance() {
        try {
            int id = Integer.parseInt(idField.getText());
            GymMember member = findMember(id);
            if (member == null) {
                JOptionPane.showMessageDialog(this, "Member ID not found.");
                return;
            }
            if (!member.getActiveStatus()) {
                JOptionPane.showMessageDialog(this, "Member is not active.");
                return;
            }
            member.markAttendance();
            JOptionPane.showMessageDialog(this, "Attendance marked successfully.");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid ID format.");
        }
    }

    private void upgradePlan() {
        try {
            int id = Integer.parseInt(idField.getText());
            GymMember member = findMember(id);
            if (member == null) {
                JOptionPane.showMessageDialog(this, "Member ID not found.");
                return;
            }
            if (!(member instanceof RegularMember)) {
                JOptionPane.showMessageDialog(this, "Not a Regular Member.");
                return;
            }
            RegularMember regular = (RegularMember) member;
            String result = regular.upgradePlan((String) planCombo.getSelectedItem());
            JOptionPane.showMessageDialog(this, result);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid ID format.");
        }
    }

    private void calculateDiscount() {
        try {
            int id = Integer.parseInt(idField.getText());
            GymMember member = findMember(id);
            if (member == null) {
                JOptionPane.showMessageDialog(this, "Member ID not found.");
                return;
            }
            if (!(member instanceof PremiumMember)) {
                JOptionPane.showMessageDialog(this, "Not a Premium Member.");
                return;
            }
            PremiumMember premium = (PremiumMember) member;
            premium.calculateDiscount();
            discountField.setText(String.valueOf(premium.getDiscountAmount()));
            JOptionPane.showMessageDialog(this, "Discount calculated.");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid ID format.");
        }
    }

    private void revertRegularMember() {
        try {
            int id = Integer.parseInt(idField.getText());
            GymMember member = findMember(id);
            if (member == null) {
                JOptionPane.showMessageDialog(this, "Member ID not found.");
                return;
            }
            if (!(member instanceof RegularMember)) {
                JOptionPane.showMessageDialog(this, "Not a Regular Member.");
                return;
            }
            RegularMember regular = (RegularMember) member;
            regular.revertRegularMember(removalReasonField.getText());
            JOptionPane.showMessageDialog(this, "Regular Member reverted successfully.");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid ID format.");
        }
    }

    private void revertPremiumMember() {
        try {
            int id = Integer.parseInt(idField.getText());
            GymMember member = findMember(id);
            if (member == null) {
                JOptionPane.showMessageDialog(this, "Member ID not found.");
                return;
            }
            if (!(member instanceof PremiumMember)) {
                JOptionPane.showMessageDialog(this, "Not a Premium Member.");
                return;
            }
            PremiumMember premium = (PremiumMember) member;
            premium.revertPremiumMember();
            JOptionPane.showMessageDialog(this, "Premium Member reverted successfully.");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid ID format.");
        }
    }

    private void payDueAmount() {
        try {
            int id = Integer.parseInt(idField.getText());
            double amount = Double.parseDouble(paidAmountField.getText());
            GymMember member = findMember(id);
            if (member == null) {
                JOptionPane.showMessageDialog(this, "Member ID not found.");
                return;
            }
            if (!(member instanceof PremiumMember)) {
                JOptionPane.showMessageDialog(this, "Not a Premium Member.");
                return;
            }
            PremiumMember premium = (PremiumMember) member;
            String result = premium.payDueAmount(amount);
            JOptionPane.showMessageDialog(this, result);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid input format.");
        }
    }

    private void displayMembers() {
        JFrame displayFrame = new JFrame("Member Details");
        displayFrame.setSize(600, 400);
        JTextArea textArea = new JTextArea();
        textArea.setEditable(false);
        for (GymMember member : members) {
            textArea.append("Member ID: " + member.getId() + "\n");
            textArea.append("Name: " + member.getName() + "\n");
            textArea.append("Type: " + (member instanceof RegularMember ? "Regular" : "Premium") + "\n");
            textArea.append("Active: " + member.getActiveStatus() + "\n\n");
        }
        displayFrame.add(new JScrollPane(textArea));
        displayFrame.setVisible(true);
    }

    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        locationField.setText("");
        phoneField.setText("");
        emailField.setText("");
        dobField.setText("");
        startDateField.setText("");
        referralField.setText("");
        paidAmountField.setText("");
        removalReasonField.setText("");
        trainerField.setText("");
        genderGroup.clearSelection();
        planCombo.setSelectedIndex(0);
    }

    private void saveToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter("MemberDetails.txt"))) {
            for (GymMember member : members) {
                writer.printf("%-5d %-15s %-15s %-15s %-25s %-10s %-10s %-10s %-10d %-10.2f %-10b",
                    member.getId(), member.getName(), member.getLocation(), member.getPhone(),
                    member.getEmail(), member.getGender(), member.getDOB(), member.getMembershipStartDate(),
                    member.getAttendance(), member.getLoyaltyPoints(), member.getActiveStatus());
                if (member instanceof RegularMember) {
                    RegularMember regular = (RegularMember) member;
                    writer.printf(" %-15s %-15.2f %-15s\n", regular.getPlan(), regular.getPrice(), regular.getRemovalReason());
                } else {
                    PremiumMember premium = (PremiumMember) member;
                    writer.printf(" %-15s %-15.2f %-15b %-15.2f\n", premium.getPersonalTrainer(),
                        premium.getPaidAmount(), premium.getIsFullPayment(), premium.getDiscountAmount());
                }
            }
            JOptionPane.showMessageDialog(this, "Data saved to MemberDetails.txt.");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error saving to file.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GymGUI());
    }
}