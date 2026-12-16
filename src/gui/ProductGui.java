package gui;

import all_products.PatrascuMarian.DigitalProduct;
import all_products.PatrascuMarian.PhysicalProduct;
import all_products.Product;

import javax.swing.*;
import java.awt.*;

public class ProductGui extends JFrame {

        private Object[] vectorPhysicalProduct;
        private Object[] vectorDigitalProduct;

        private JComboBox<String> type;

        private JTextField fCondition;
        private JTextField sCondition;

        private JLabel firstLabel;
        private JLabel secLabel;

        private JTextArea result;


        public ProductGui(Object[] vectorPhysicalProduct, Object[] vectorDigitalProduct) {
            this.vectorPhysicalProduct = vectorPhysicalProduct;
            this.vectorDigitalProduct = vectorDigitalProduct;

            setTitle("Product Search");
            setSize(900, 600);
            setDefaultCloseOperation(EXIT_ON_CLOSE);
            setLocationRelativeTo(null);

            JPanel mainPan = new JPanel(new BorderLayout(10, 10));
            mainPan.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

            JPanel inpPan = new JPanel(new GridLayout(4, 2, 10, 10));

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
            result.setFont(new Font("Arial Black", Font.PLAIN, 14));

            JScrollPane scrolling = new JScrollPane(result);

            mainPan.add(inpPan, BorderLayout.NORTH);
            mainPan.add(scrolling, BorderLayout.CENTER);

            add(mainPan);

            type.addActionListener(e -> updLabel());
            searchBu.addActionListener(e -> searchd());
        }


    private void updLabel() {
            int index = type.getSelectedIndex();

            if (index == 0) {
                firstLabel.setText("Material");
                secLabel.setText("Color");
            } else if (index == 1) {
                firstLabel.setText("Name");
                secLabel.setText("Minimum warranty (months)");
            } else if (index == 2) {
                firstLabel.setText("Platform (Windows/Android/iOS/Web)");
                secLabel.setText("Format (EXE/APK/ZIP/IPA/MP3/MP4)");
            } else if (index == 3) {
                firstLabel.setText("Name");
                secLabel.setText("Minimum size (MB)");
            }

            fCondition.setText("");
            sCondition.setText("");
            result.setText("");
        }

        private void searchd() {
            result.setText("");

            String fIn = fCondition.getText().trim();
            String sIn = sCondition.getText().trim();

            if (fIn.isEmpty() || sIn.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Please enter both conditions.",
                        "Missing conditions",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            int index = type.getSelectedIndex();

            try {
                if (index == 0) {
                    filterPhysicalByMaterialAndColor(vectorPhysicalProduct, fIn, sIn);
                } else if (index == 1) {
                    int warranty = Integer.parseInt(sIn);
                    filterPhysicalByNameAndWarranty(vectorPhysicalProduct, fIn, warranty);
                } else if (index == 2) {
                    filterDigitalProductByPlatformAndFormat(vectorDigitalProduct, fIn, sIn);
                } else if (index == 3) {
                    double minSize = Double.parseDouble(sIn);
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

        private void filterPhysicalByMaterialAndColor(Object[] vectorPhysicalProduct, String material, String color) {
            boolean found = false;

            for (Object pp : vectorPhysicalProduct) {
                PhysicalProduct p = (PhysicalProduct) pp;
                if (p.getMaterial().equalsIgnoreCase(material) && p.getColor().equalsIgnoreCase(color)) {
                    display(p);
                    found = true;
                }
            }
            if (!found) {
                result.setText("No PhysicalProduct match the conditions");
            }
        }

        private void filterPhysicalByNameAndWarranty(Object[] vectorPhysicalProduct, String name, int warranty) {
            boolean found = false;

            for (Object pp : vectorPhysicalProduct) {
                PhysicalProduct p = (PhysicalProduct) pp;
                if (p.getName().equalsIgnoreCase(name) && p.getWarranty() > warranty) {
                    display(p);
                    found = true;
                }
            }
            if (!found) {
                result.setText("No PhysicalProduct match the conditions");
            }
        }

        private void filterDigitalProductByPlatformAndFormat(Object[] vectorDigitalProduct, String platform, String format) {
            boolean found = false;

            for (Object dp : vectorDigitalProduct) {
                DigitalProduct d = (DigitalProduct) dp;
                if (d.getPlatform().equalsIgnoreCase(platform) && d.getFileFormat().equalsIgnoreCase(format)) {
                    display(d);
                    found = true;
                }
            }
            if (!found) {
                result.setText("No DigitalProduct match the conditions");
            }
        }

        private void filterDigitalProductByNameAndSize(Object[] vectorDigitalProduct, String name, double minSize) {
            boolean found = false;

            for (Object dp : vectorDigitalProduct) {
                DigitalProduct d = (DigitalProduct) dp;
                if (d.getName().equalsIgnoreCase(name) && d.getFileSize() > minSize) {
                    display(d);
                    found = true;
                }
            }
            if (!found) {
                result.setText("No DigitalProduct match the conditions");
            }
        }
    }