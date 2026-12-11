import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.FileWriter;
import java.io.IOException;

public class GardenServiceGUI extends JFrame {
    private JTextField txtCustomerName;
    private JTextField txtPrice;
    private JRadioButton rbLeaf, rbLawn, rbHedge;
    private ButtonGroup serviceGroup;

    public GardenServiceGUI() {
        setTitle("Garden Service");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(5, 2, 10, 10));

        // --- Components ---
        JLabel lblName = new JLabel("Customer Name:");
        txtCustomerName = new JTextField();

        JLabel lblServices = new JLabel("Garden Services:");
        JPanel radioPanel = new JPanel(new GridLayout(3, 1));
        rbLeaf = new JRadioButton("Leaf Clearance");
        rbLawn = new JRadioButton("Lawn Mowing");
        rbHedge = new JRadioButton("Hedge Cutting");

        serviceGroup = new ButtonGroup();
        serviceGroup.add(rbLeaf);
        serviceGroup.add(rbLawn);
        serviceGroup.add(rbHedge);

        radioPanel.add(rbLeaf);
        radioPanel.add(rbLawn);
        radioPanel.add(rbHedge);

        JLabel lblPrice = new JLabel("Price:");
        txtPrice = new JTextField();

        JButton btnProcess = new JButton("PROCESS");

        // --- Layout ---
        add(lblName); add(txtCustomerName);
        add(lblServices); add(radioPanel);
        add(lblPrice); add(txtPrice);
        add(new JLabel("")); add(btnProcess); // Empty label for spacing

        // --- Menu Bar ---
        JMenuBar menuBar = new JMenuBar();

        JMenu fileMenu = new JMenu("File");
        JMenuItem exitItem = new JMenuItem("Exit");
        fileMenu.add(exitItem);

        JMenu toolsMenu = new JMenu("Tools");
        JMenuItem processItem = new JMenuItem("Process");
        JMenuItem clearItem = new JMenuItem("Clear");
        toolsMenu.add(processItem);
        toolsMenu.add(clearItem);

        menuBar.add(fileMenu);
        menuBar.add(toolsMenu);
        setJMenuBar(menuBar);

        // --- Action Listeners ---

        // Process Button
        btnProcess.addActionListener(e -> processData());

        // Process Menu Item (calls the same logic)
        processItem.addActionListener(e -> processData());

        // Exit Menu Item
        exitItem.addActionListener(e -> System.exit(0));

        // Clear Menu Item
        clearItem.addActionListener(e -> {
            txtCustomerName.setText("");
            txtPrice.setText("");
            serviceGroup.clearSelection();
        });

        setVisible(true);
    }

    // Logic to process data, display message, and save to file
    private void processData() {
        try {
            // 1. Get User Input
            String name = txtCustomerName.getText();
            double price = Double.parseDouble(txtPrice.getText());

            String selectedService = "";
            if (rbLeaf.isSelected()) selectedService = "Leaf Clearance";
            else if (rbLawn.isSelected()) selectedService = "Lawn Mowing";
            else if (rbHedge.isSelected()) selectedService = "Hedge Cutting";
            else {
                JOptionPane.showMessageDialog(this, "Please select a garden service.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return; // Stop processing if no service is selected
            }

            // 2. Perform Calculation
            Calculation calc = new Calculation(price);

            // 3. Construct the Message
            String message = "Customer Name: " + name + "\n" +
                    "GARDEN SERVICE: " + selectedService + "\n" +
                    "VAT: R " + calc.GetVat() + "\n" +
                    "DISCOUNT: R " + calc.GetDiscount() + "\n" +
                    "TOTAL: R " + calc.GetTotal();

            // 4. Display Popup
            JOptionPane.showMessageDialog(this, message, "Message", JOptionPane.INFORMATION_MESSAGE);

            // 5. Save to File (Appending)
            try (FileWriter writer = new FileWriter("data.txt", true)) {
                writer.write("DATA LOG\n");
                writer.write("******************************\n");
                writer.write(message + "\n");
                writer.write("******************************\n\n");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Error saving to file: " + ex.getMessage(), "File Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (NumberFormatException ex) {
            // Catch error if user types letters into the price field
            JOptionPane.showMessageDialog(this, "Please enter a valid numeric price.", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GardenServiceGUI());
    }
}