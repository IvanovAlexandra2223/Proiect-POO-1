
package gui;

import javax.swing.*;
import java.awt.*;

import static data.ProductLists.*;

public class MainGUI extends JFrame {

    public MainGUI() {
        setTitle("Product Management System");
        setSize(400, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 1, 15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

        JButton beveragesButton = new JButton("Beverages & Desserts");
        JButton productsButton = new JButton("Physical & Digital Products");
        JButton vegetablesButton = new JButton("Vegetables");

        beveragesButton.addActionListener(e -> {
            ProductFilterGUI gui = new ProductFilterGUI(
                    beverages.toArray(),
                    desserts.toArray()
            );
            gui.setVisible(true);
        });

        productsButton.addActionListener(e -> {
            ProductGui gui = new ProductGui(
                    vectorPhysicalProduct.toArray(),
                    vectorDigitalProduct.toArray()
            );
            gui.setVisible(true);
        });

        vegetablesButton.addActionListener(e -> {
            VegetableGUI gui = new VegetableGUI(
                    vegetables,
                    tomatoes,
                    peppers
            );
            gui.setVisible(true);
        });

        panel.add(beveragesButton);
        panel.add(productsButton);
        panel.add(vegetablesButton);

        add(panel);
    }
}
