package gui;

import all_products.Sinem.Beverage;
import all_products.Sinem.Dessert;

import javax.swing.*;
import java.awt.*;

public class ProductFilterGUI extends JFrame {

    private Object[] beverages;
    private Object[] desserts;

    private JTextField beveragePriceField;
    private JTextField beverageCaloriesField;

    private JTextField dessertSugarField;
    private JTextField dessertCaloriesField;

    private JTextArea resultArea;

    public ProductFilterGUI(Object[] beverages, Object[] desserts){
        this.beverages = beverages;
        this.desserts = desserts;

        setTitle("Product Filtering System");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));

        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 5, 5));

        JPanel beveragePanel = new JPanel(new GridLayout(3, 2, 5, 5));
        beveragePanel.setBorder(BorderFactory.createTitledBorder("Filter Beverages"));

        beveragePriceField = new JTextField();
        beverageCaloriesField = new JTextField();

        beveragePanel.add(new JLabel("Maximum Price:"));
        beveragePanel.add(beveragePriceField);

        beveragePanel.add(new JLabel("Maximum Calories:"));
        beveragePanel.add(beverageCaloriesField);

        JButton beverageButton = new JButton("Filter Beverages");
        beveragePanel.add(beverageButton);

        JPanel dessertPanel = new JPanel(new GridLayout(3, 2 , 5, 5));
        dessertPanel.setBorder(BorderFactory.createTitledBorder("Filter Desserts"));

        dessertSugarField = new JTextField();
        dessertCaloriesField = new JTextField();

        dessertPanel.add(new JLabel("Maximum Sugar:"));
        dessertPanel.add(dessertSugarField);

        dessertPanel.add(new JLabel("Maximum Calories:"));
        dessertPanel.add(dessertCaloriesField);

        JButton dessertButton = new JButton("Filter Desserts");
        dessertPanel.add(dessertButton);

        inputPanel.add(beveragePanel);
        inputPanel.add(dessertPanel);

        resultArea = new JTextArea();
        resultArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(resultArea);

        mainPanel.add(inputPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        add(mainPanel);

        beverageButton.addActionListener(e -> filterBeverages());

        dessertButton.addActionListener(e -> filterDesserts());

    }

    private void filterBeverages(){
        try{
            double maxPrice = Double.parseDouble(beveragePriceField.getText());

            double maxCalories = Double.parseDouble(beverageCaloriesField.getText());

            resultArea.setText("");
            boolean found = false;

            for(Object obj : beverages){
                Beverage beverage = (Beverage) obj;

                if(beverage.price <= maxPrice && beverage.getCalories() <= maxCalories){

                    resultArea.append(beverage + "\n");
                    found = true;


                }
            }

            if(!found){
                resultArea.setText("No beverages match the conditions.");
            }

        } catch (NumberFormatException ex){
            JOptionPane.showMessageDialog(this, "Please enter valid numeric values.",
                    "Input error.",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void filterDesserts(){
        try{
            double maxSugar = Double.parseDouble(dessertSugarField.getText());

            double maxCalories = Double.parseDouble(dessertCaloriesField.getText());

            resultArea.setText("");
            boolean found = false;

            for(Object obj : desserts){
                Dessert dessert = (Dessert) obj;

                if(dessert.getSugarContent() <= maxSugar && dessert.getCalories() <= maxCalories){

                    resultArea.append(dessert + "\n");
                    found = true;
                }

            }
            if(!found){
                resultArea.setText("No desserts match the conditions.");
            }
        } catch (NumberFormatException ex){

            JOptionPane.showMessageDialog(this,
                    "Please enter valid numeric values.",
                    "Input error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
