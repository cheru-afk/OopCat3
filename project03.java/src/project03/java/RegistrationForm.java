package project03.java;


import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;

public class RegistrationForm extends JFrame {

    private final JTextField idField;
    private final JTextField nameField;
    private final JTextField dobField;
    private final JTextField addressField;
    private final JRadioButton male;
    private final JRadioButton female;
    private final JCheckBox terms;
    private final JTable table;
    private final DefaultTableModel model;
    private final DatabaseHandler db;

    public RegistrationForm() {
        db = new DatabaseHandler();
        setTitle("Student Registration");
        setSize(800, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Form panel
        JPanel formPanel = new JPanel(new GridLayout(7, 2));
        formPanel.add(new JLabel("ID:"));
        idField = new JTextField();
        formPanel.add(idField);

        formPanel.add(new JLabel("Name:"));
        nameField = new JTextField();
        formPanel.add(nameField);

        formPanel.add(new JLabel("Gender:"));
        JPanel genderPanel = new JPanel();
        male = new JRadioButton("Male");
        female = new JRadioButton("Female");
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(male);
        genderGroup.add(female);
        genderPanel.add(male);
        genderPanel.add(female);
        formPanel.add(genderPanel);

        formPanel.add(new JLabel("DOB:"));
        dobField = new JTextField();
        formPanel.add(dobField);

        formPanel.add(new JLabel("Address:"));
        addressField = new JTextField();
        formPanel.add(addressField);

        terms = new JCheckBox("Accept Terms");
        formPanel.add(terms);

        JButton registerButton = new JButton("Register");
        formPanel.add(registerButton);

        JButton exitButton = new JButton("Exit");
        formPanel.add(exitButton);

        add(formPanel, BorderLayout.WEST);

        // Table panel
        model = new DefaultTableModel(new String[]{"ID", "Name", "Gender", "DOB", "Address"}, 0);
        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // Button actions
        registerButton.addActionListener(e -> registerStudent());
        exitButton.addActionListener(e -> System.exit(0));

        loadTableData();
        setVisible(true);
    }

    private void registerStudent() {
        String id = idField.getText();
        String name = nameField.getText();
        String gender = male.isSelected() ? "Male" : female.isSelected() ? "Female" : "";
        String dob = dobField.getText();
        String address = addressField.getText();

        if (id.isEmpty() || name.isEmpty() || gender.isEmpty() || dob.isEmpty() || address.isEmpty() || !terms.isSelected()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields and accept terms.");
            return;
        }

        db.insertStudent(id, name, gender, dob, address);
        model.addRow(new Object[]{id, name, gender, dob, address});
        clearForm();
    }

    private void loadTableData() {
        try {
            var rs = db.getAllStudents();
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("id"),
                    rs.getString("name"),
                    rs.getString("gender"),
                    rs.getString("dob"),
                    rs.getString("address")
                });
            }
        } catch (SQLException e) {
        }
    }

    private void clearForm() {
        idField.setText("");
        nameField.setText("");
        dobField.setText("");
        addressField.setText("");
        genderGroup.clearSelection();
        terms.setSelected(false);
    }
}