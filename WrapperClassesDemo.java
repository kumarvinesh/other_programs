import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class WrapperClassesDemo extends JFrame implements ActionListener {

    private JTextField nameField, emailField, contactField;
    private JComboBox<String> courseBox;
    private JButton submitButton;

    public WrapperClassesDemo() {
        setTitle("Student Registration Form");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center the frame

        // Create components
        JLabel nameLabel = new JLabel("Name:");
        nameField = new JTextField(20);

        JLabel emailLabel = new JLabel("Email:");
        emailField = new JTextField(20);

        JLabel contactLabel = new JLabel("Contact:");
        contactField = new JTextField(20);

        JLabel courseLabel = new JLabel("Course:");
        String[] courses = {"Computer Science", "Information Technology", "Electrical", "Mechanical"};
        courseBox = new JComboBox<>(courses);

        submitButton = new JButton("Submit");
        submitButton.addActionListener(this);

        // Layout
        setLayout(new GridLayout(5, 2, 10, 10));
        add(nameLabel); add(nameField);
        add(emailLabel); add(emailField);
        add(contactLabel); add(contactField);
        add(courseLabel); add(courseBox);
        add(new JLabel()); add(submitButton);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        String contact = contactField.getText().trim();

        if (name.isEmpty() || email.isEmpty() || contact.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all the fields", "Error", JOptionPane.ERROR_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "Registration Successful!", "Success", JOptionPane.INFORMATION_MESSAGE);
            // You can add database saving logic here
            clearForm();
        }
    }

    private void clearForm() {
        nameField.setText("");
        emailField.setText("");
        contactField.setText("");
        courseBox.setSelectedIndex(0);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(WrapperClassesDemo::new);
    }
}
