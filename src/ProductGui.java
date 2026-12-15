import javax.swing.*;
import java.awt.*;

public class ProductGui extends JFrame {


    private Object[] vectorPhysicalProduct;
    private Object[] vectorDigitalProduct;

    private JComboBox<String> type;
    private JComboBox<String> list;

    private JTextField fCondition;
    private JTextField sCondition;

    private JLabel firstLabel;
    private JLabel secLabel;

    private JTextArea result;


    public ProducGUI(Object[] vectorPhysicalProduct, Object[] vectorDigitalProduct) {
        this.vectorPhysicalProduct = vectorPhysicalProduct;
        this.vectorDigitalProduct = vectorDigitalProduct;


        setTitle("Product fiind");
        setSize(900, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);


        JPanel mainPan = new JPanel(new BorderLayout(10, 10));
        mainPan.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel inpPan = new JPanel(new GridLayout(5, 2, 10, 10));


        list = new JComboBox<>(new String[]{
                "Physical",
                "Digital"
        });
        type = new JComboBox<>(new String[]{
                "Physical: Material and Color",
                "Physical: Name and Warranty",
                "Digital: Platform and Format",
                "Digital: Name and Size"
        });


        firstLabel = new JLabel("Material");
        secLabel = new JLabel("Color");

        fCondition = new JTextField();
        sCondition = new JTextField();

        JButton searchBu = new JButton("Search");

        inpPan.add(new JLabel("Search list"));
        inpPan.add(list);

        inpPan.add(new JLabel("Search type"));
        inpPan.add(type);

        inpPan.add(firstLabel);
        inpPan.add(fCondition);
        inpPan.add(secLabel);
        inpPan.add(sCondition);

        inpPan.add(new JLabel());
        inpPan.add(searchBu);

        result = new JTextArea();
        result.setEditable(false);
        result.setFont(new Font("Arial Black", Font.PLAIN, 16));

        JScrollPane scrolling = new JScrollPane(result);

        mainPan.add(inpPan, BorderLayout.NORTH);
        mainPan.add(scrolling, BorderLayout.CENTER);

        add(mainPan);

        type.addActionListener(e -> updLabel());
        searchBu.addActionListener(e -> searchd());
    }


    private void updLabel() {

        if (type.getSelectedIndex() == 0) {
            firstLabel.setText("Material");
            secLabel.setText("Color");
        } else if (type.getSelectedIndex() == 1) {
            firstLabel.setText("Name");
            secLabel.setText("Warranty");
        } else if (type.getSelectedIndex() == 2) {
            firstLabel.setText("Platform");
            secLabel.setText("Format");
        } else if (type.getSelectedIndex() == 3) {

            firstLabel.setText("Name");
            secLabel.setText("Size");
        }

    }

    private void searchd() {
        result.setText("");

        String fIn = fCondition.getText().trim();
        String sIN = sCondition.getText().trim();

        if (fIn.isEmpty() || sIN.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter both condition",
                    "Mising condition",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }
        int index = type.getSelectedIndex();

        try {
            if (index == 0) {
                filterPhysicalByMaterialAndColor(vectorPhysicalProduct, fIn, sIN);
            } else if (index == 1) {
                int warranty = Integer.parseInt(sIN);
                filterPhysicalByNameAndWarranty(vectorPhysicalProduct, fIn, warranty);
            } else if (index == 2) {
                filterDigitalProductByPlatformAndFormat(vectorDigitalProduct, fIn, sIN);
            } else if (index == 3) {
                double minSize = Double.parseDouble(sIN);
                filterDigitalProductByNameAndSize(vectorDigitalProduct, fIn, minSize);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid number.",
                    "Invalid input",
                    JOptionPane.ERROR_MESSAGE
            );
        }

    }

    private void display(Product v) {
        result.append(v.toString());
        result.append("Final price: " + v.calculatePrice() + " euros\n\n");
    }

    private void filterPhysicalByMaterialAndColor(Object[] vectorPhysicalProduct, String Material, String Color) {
        boolean found = false;

        for (Object pp : vectorPhysicalProduct) {
            PhysicalProduct p = (PhysicalProduct) pp;
            if (p.getMaterial().equalsIgnoreCase(Material) && p.getColor().equalsIgnoreCase(Color)) {
                display(p);
                found = true;
            }
        }
        if (!found) {
            result.setText("No PhysicalProduct match the conditions");
        }
    }

    private void filterPhysicalByNameAndWarranty(Object[] vectorPhysicalProduct, String Name, int Warranty) {
        boolean found = false;

        for (Object pp : vectorPhysicalProduct) {
            PhysicalProduct p = (PhysicalProduct) pp;
            if (p.getName().equalsIgnoreCase(Name) && p.getWarranty() > Warranty) {
                display(p);
                found = true;
            }
        }
        if (!found) {
            result.setText("No PhysicalProduct match the conditions");
        }
    }

    private void filterDigitalProductByPlatformAndFormat(Object[] vectorDigitalProduct, String Platform, String Format) {
        boolean found = false;
        for (Object dp : vectorDigitalProduct) {
            DigitalProduct d = (DigitalProduct) dp;
            if (d.getPlatform().equalsIgnoreCase(Platform) && d.getFileFormat().equalsIgnoreCase(Format)) {
                display(d);
                found = true;
            }
        }
        if (!found) {
            result.setText("No DigitalProduct match the conditions");
        }
    }

    private void filterDigitalProductByNameAndSize(Object[] vectorDigitalProduct, String Name, double minSize) {
        boolean found = false;
        for (Object dp : vectorDigitalProduct) {
            DigitalProduct d = (DigitalProduct) dp;
            if (d.getName().equalsIgnoreCase(Name) && d.getFileSize() > minSize) {
                display(d);
                found = true;
            }
        }
        if (!found) {
            result.setText("No DigitalProduct match the conditions");
        }
    }


}