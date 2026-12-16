package gui;

import vegetables_StegaruSorin.Pepper;
import vegetables_StegaruSorin.Tomato;
import vegetables_StegaruSorin.Vegetable;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class VegetableGUI extends JFrame {

    private ArrayList<Vegetable> allVegetables;
    private ArrayList<Vegetable> vegetables;
    private ArrayList<Tomato> tomatoes;
    private ArrayList<Pepper> peppers;

    private JComboBox<String> searchType;
    private JComboBox<String> listSelection;

    private JTextField firstCondition;
    private JTextField secondCondition;

    private JLabel firstLabel;
    private JLabel secondLabel;

    private JTextArea resultsArea;

    public VegetableGUI(ArrayList<Vegetable> vegetables, ArrayList<Tomato> tomatoes, ArrayList<Pepper> peppers) {
        this.vegetables = vegetables;
        this.tomatoes = tomatoes;
        this.peppers = peppers;

        allVegetables = new ArrayList<>();
        allVegetables.addAll(vegetables);
        allVegetables.addAll(tomatoes);
        allVegetables.addAll(peppers);

        setTitle("Vegetable Search");
        setSize(700, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 10, 10));

        listSelection = new JComboBox<>(new String[]{
                "All Vegetables",
                "Vegetables",
                "Tomatoes",
                "Peppers"
        });

        searchType = new JComboBox<>(new String[]{
                "Color and Origin",
                "Weight and Price"
        });

        firstLabel = new JLabel("Color:");
        secondLabel = new JLabel("Origin:");

        firstCondition = new JTextField();
        secondCondition = new JTextField();

        JButton searchButton = new JButton("Search");

        JButton backButton = new JButton("Back to Main Menu");
        backButton.addActionListener(e -> {
            dispose();
            new MainGUI().setVisible(true);
        });

        inputPanel.add(new JLabel("Select list:"));
        inputPanel.add(listSelection);

        inputPanel.add(new JLabel("Search type:"));
        inputPanel.add(searchType);

        inputPanel.add(firstLabel);
        inputPanel.add(firstCondition);

        inputPanel.add(secondLabel);
        inputPanel.add(secondCondition);

        inputPanel.add(new JLabel());
        inputPanel.add(searchButton);

        resultsArea = new JTextArea();
        resultsArea.setEditable(false);
        resultsArea.setFont(new Font("Monospaced", Font.PLAIN, 12));

        JScrollPane scrollPane = new JScrollPane(resultsArea);

        mainPanel.add(inputPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(backButton, BorderLayout.SOUTH);

        add(mainPanel);

        searchType.addActionListener(e -> updateLabels());
        searchButton.addActionListener(e -> performSearch());
    }

    private void updateLabels() {
        if (searchType.getSelectedIndex() == 0) {
            firstLabel.setText("Color:");
            secondLabel.setText("Origin:");
        } else {
            firstLabel.setText("Minimum weight:");
            secondLabel.setText("Maximum price:");
        }

        firstCondition.setText("");
        secondCondition.setText("");
        resultsArea.setText("");
    }

    private ArrayList<Vegetable> getSelectedList() {
        return switch (listSelection.getSelectedIndex()) {
            case 1 -> new ArrayList<>(vegetables);
            case 2 -> new ArrayList<>(tomatoes);
            case 3 -> new ArrayList<>(peppers);
            default -> allVegetables;
        };
    }

    private void performSearch() {
        resultsArea.setText("");

        String firstInput = firstCondition.getText().trim();
        String secondInput = secondCondition.getText().trim();

        if (firstInput.isEmpty() || secondInput.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter both conditions.",
                    "Missing input",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        ArrayList<Vegetable> selectedList = getSelectedList();

        if (searchType.getSelectedIndex() == 0) {
            searchByColorAndOrigin(
                    selectedList,
                    firstInput,
                    secondInput
            );
        } else {
            try {
                double minWeight = Double.parseDouble(firstInput);
                double maxPrice = Double.parseDouble(secondInput);

                if (minWeight < 0 || maxPrice < 0) {
                    JOptionPane.showMessageDialog(
                            this,
                            "Values cannot be negative."
                    );
                    return;
                }
                searchByWeightAndPrice(selectedList, minWeight, maxPrice
                );

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                        this,
                        "Please enter valid numeric values.",
                        "Invalid input",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void displayResult(Vegetable v) {
        resultsArea.append(v.toString() + "\n");
        resultsArea.append("Total price: " + v.calculatePrice() + " RON\n\n");
    }

    private void searchByColorAndOrigin(ArrayList<Vegetable> list, String color, String origin) {
        boolean found = false;

        for (Vegetable v : list) {
            if (v.getColor().equalsIgnoreCase(color) && v.getOrigin().equalsIgnoreCase(origin)) {
                displayResult(v);
                found = true;
            }
        } if (!found) {resultsArea.setText(
                    "No vegetables found matching these criteria.");
        }
    }

    private void searchByWeightAndPrice(ArrayList<Vegetable> list, double minWeight, double maxPrice) {
        boolean found = false;

        for (Vegetable v : list) {
            if (v.getWeight() >= minWeight && v.calculatePrice() <= maxPrice) {
                displayResult(v);
                found = true;
            }
        } if (!found) {
            resultsArea.setText("No vegetables found matching these criteria.");
        }
    }
}
