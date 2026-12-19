package ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Frame;
import java.awt.GridLayout;
import java.awt.TextField;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.*;
import javax.swing.event.*;
import javax.swing.table.DefaultTableModel;

import model.Event;
import model.EventLog;
import model.Ingredient;
import model.Ingredients;
import persistence.ingredients.JsonReaderIngredients;
import persistence.ingredients.JsonWriterIngredients;

// Constructs an application where the user can view, add, and filter ingredients by category
// it also allows sta to be saved and loaded
public class GUI extends JPanel implements ActionListener, FocusListener, DocumentListener {
    private static final String JSON_STORE_INGREDIENTS = "./data/ingredients/ingredients.json";
    private Ingredients fridge;
    private List<Ingredient> ingredients;
    private JFrame homeFrame;
    private JFrame ingredientsFrame;
    private JFrame addFrame;
    private JFrame saveFrame;
    private JFrame loadFrame;
    private JPanel homePanel;
    private DefaultTableModel model;
    private JTextField filter;
    private JTextField name = new JTextField();
    private JTextField quantity = new JTextField();
    private JTextField category = new JTextField();
    private String hint;
    private JsonWriterIngredients jsonWriterIngredients;
    private JsonReaderIngredients jsonReaderIngredients;

    @SuppressWarnings("methodlength")
    // EFFECTS: Constructs the home window for application
    public GUI() throws FileNotFoundException {
        jsonWriterIngredients = new JsonWriterIngredients(JSON_STORE_INGREDIENTS);
        jsonReaderIngredients = new JsonReaderIngredients(JSON_STORE_INGREDIENTS);
        fridge = new Ingredients();
        ingredients = fridge.getIngredients();
        homeFrame = new JFrame("Fridge Organizer");

        JButton viewButton = new JButton("View Ingredients");
        viewButton.addActionListener(this);
        JButton saveButton = new JButton("Save Data");
        saveButton.addActionListener(this);
        JButton loadButton = new JButton("Load Data");
        loadButton.addActionListener(this);
        JLabel homeLabel = new JLabel("Hi, I'm your fridge manager!");

        homePanel = new JPanel();
        homePanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 10, 30));
        homePanel.setLayout(new GridLayout(0, 1));

        homePanel.add(homeLabel);
        homePanel.add(loadButton);
        homePanel.add(viewButton);
        homePanel.add(saveButton);

        homeFrame.add(homePanel, BorderLayout.CENTER);
        homeFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        homeFrame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                printEventLogOnExit();
            }
        });
        homeFrame.pack();
        homeFrame.setVisible(true);
    }

    @SuppressWarnings("methodlength")
    // EFFECTS: direct results when different buttons are clicked
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() instanceof JButton) {
            JButton clickedButton = (JButton) e.getSource();
            if (clickedButton.getText().equals("View Ingredients")) {
                closeWindow(homeFrame);
                viewIngredientsAction();
            } else if (clickedButton.getText().equals("Save Data")) {
                saveDataAction();
            } else if (clickedButton.getText().equals("Load Data")) {
                loadDataAction();
            } else if (clickedButton.getText().equals("Add")) {
                new Image();
                addDataAction();
            } else if (clickedButton.getText().equals("Filter")) {
                filterDataAction();
            } else if (clickedButton.getText().equals("Return Home")) {
                returnAction();
            } else if (clickedButton.getText().equals("OK")) {
                closeWindow(addFrame);
                updateFridge();
                displayIngredients();
            } else if (clickedButton.getText().equals("phew, all saved")) {
                closeWindow(saveFrame);
            } else if (clickedButton.getText().equals("ready to organize")) {
                closeWindow(loadFrame);
            }
        }   
    }

    @SuppressWarnings("methodlength")
    // implementation based on ListDemo from Oracle Swing examples
    // EFFECTS: view ingredients window
    private void viewIngredientsAction() {
        ingredientsFrame = new JFrame("Ingredients");

        JButton addButton = new JButton("Add");
        addButton.addActionListener(this);
        JButton filterButton = new JButton("Filter");
        filterButton.addActionListener(this);
        JButton returnButton = new JButton("Return Home");
        returnButton.addActionListener(this);
        filter = new JTextField(10);
        hint = "Enter a category...";
        filter.setText(hint);
        filter.setForeground(Color.GRAY);
        filter.addFocusListener(this);
        filter.getDocument().addDocumentListener(this);

        String[] columnNames = {"Name", "Category", "Quantity",};
        model = new DefaultTableModel(columnNames, 0);
        JTable table = new JTable(model);
        JScrollPane listScrollPane = new JScrollPane(table);

        JPanel buttonPane = new JPanel();
        buttonPane.setLayout(new BoxLayout(buttonPane, BoxLayout.LINE_AXIS));
        buttonPane.add(returnButton);
        buttonPane.add(Box.createHorizontalStrut(5));
        buttonPane.add(new JSeparator(SwingConstants.VERTICAL));
        buttonPane.add(Box.createHorizontalStrut(5));
        buttonPane.add(filter);
        buttonPane.add(filterButton);
        buttonPane.add(addButton);
        buttonPane.setBorder(BorderFactory.createEmptyBorder(5,5,5,5));

        ingredientsFrame.add(listScrollPane, BorderLayout.CENTER);
        ingredientsFrame.add(buttonPane, BorderLayout.PAGE_END);
        ingredientsFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        ingredientsFrame.pack();
        ingredientsFrame.setVisible(true);

        displayIngredients();
    }

    // MODIFIES: ingredients.ingredients
    // EFFECTS: adds ingredient to the end of table
    private void addDataAction() {
        addFrame = new JFrame("Add Ingredient");

        JButton okButton = new JButton("OK");
        okButton.addActionListener(this);
        JLabel nameLabel = new JLabel("Name");
        JLabel categoryLabel = new JLabel("Category");
        JLabel quantityLabel = new JLabel("Quantity (positive integer)");

        name = new JTextField();
        quantity = new JTextField();
        category = new JTextField();

        JPanel panel = new JPanel();
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 10, 30));
        panel.setLayout(new GridLayout(0, 2));

        panel.add(nameLabel);
        panel.add(name);
        panel.add(categoryLabel);
        panel.add(category);
        panel.add(quantityLabel);
        panel.add(quantity);
        panel.add(okButton);

        addFrame.add(panel, BorderLayout.CENTER);
        addFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        addFrame.pack();
        addFrame.setVisible(true);
    }

    // MODIFIES: ingredients
    // EFFECTS: update ingredients in fridge
    private void updateFridge() {
        int number = Integer.parseInt(quantity.getText());
        Ingredient i = new Ingredient(name.getText(), category.getText(), number);
        List<Ingredient> grocery = new ArrayList<>();
        grocery.add(i);
        fridge.updateIngredients(grocery);
    }

    // EFFECTS: display entire ingredient list
    private void displayIngredients() {
        model.setRowCount(0);
        for (Ingredient i : ingredients) {
            model.addRow(new Object[]{i.getName(), i.getCategory(), i.getQuantity()});
        }
        model.fireTableDataChanged();
    }

    // EFFECTS: displays table of ingredients filtered by category
    private void filterDataAction() {
        String c = filter.getText().trim().toLowerCase();
        if (c.equals("") | c.equals(hint.toLowerCase())) {
            displayIngredients();
        } else {
            model.setRowCount(0);
            List<Ingredient> ingredients = fridge.filter(c);
            for (Ingredient i : ingredients) {
                model.addRow(new Object[]{i.getName(), c, i.getQuantity()});
            }
            model.fireTableDataChanged();
        }
    }

    // EFFECTS: returns to home page
    private void returnAction() {
        ingredientsFrame.setVisible(false);
        homeFrame.setVisible(true);
    }

    // EFFECTS: saves current status of application
    private void saveDataAction() {
        saveFrame = new JFrame("Save Data");
        JPanel panel = new JPanel();
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 10, 30));
        panel.setLayout(new GridLayout(0, 1));
        try {
            jsonWriterIngredients.open();
            jsonWriterIngredients.write(fridge);
            jsonWriterIngredients.close();
            JButton doneButton = new JButton("phew, all saved");
            doneButton.addActionListener(this);
            JLabel text = new JLabel("Data saved!");
            text.setHorizontalTextPosition(JLabel.CENTER);
            panel.add(text);
            panel.add(doneButton);
            saveFrame.add(panel, BorderLayout.CENTER);
            saveFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            saveFrame.pack();
            saveFrame.setVisible(true);
        } catch (FileNotFoundException e) {
            JLabel error = new JLabel("Something went wrong");
            panel.add(error);
        }
    }

    @SuppressWarnings("methodlength")
    // MODIFIES: this
    // EFFECTS: loads previously saved data
    private void loadDataAction() {
        loadFrame = new JFrame("Load Data");
        JPanel panel = new JPanel();
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 10, 30));
        panel.setLayout(new GridLayout(0, 1));
        try {
            fridge = jsonReaderIngredients.read();
            ingredients = fridge.getIngredients();
            if (ingredientsFrame == null || !ingredientsFrame.isVisible()) {
                viewIngredientsAction();
            } else {
                displayIngredients();
            }
            JButton doneButton = new JButton("ready to organize");
            doneButton.addActionListener(this);
            JLabel text = new JLabel("Data loaded!");
            text.setHorizontalTextPosition(JLabel.CENTER);
            panel.add(text);
            panel.add(doneButton);
            loadFrame.add(panel, BorderLayout.CENTER);
            loadFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            loadFrame.pack();
            loadFrame.setVisible(true);
            displayIngredients();
        } catch (IOException e) {
            JLabel error = new JLabel("Something went wrong");
            panel.add(error);
        }
    }

    // MODIFIES: filter.getText()
    // EFFECTS: hint text disappears when user enter text
    @Override
    public void focusGained(FocusEvent e) {
        if (filter.getText().equals(hint)) {
            filter.setText("");
            filter.setForeground(Color.BLACK);
        }
    }

    // MODIFIES: filter.getText()
    // EFFECTS: hint text appears when filter text box is empty
    @Override
    public void focusLost(FocusEvent e) {
        if (filter.getText().isEmpty()) {
            filter.setText(hint);
            filter.setForeground(Color.GRAY);
        }
    }

    // EFFECTS: updates text status
    @Override
    public void insertUpdate(DocumentEvent e) {
        handleTextChange();
    }

    // EFFECTS: updates text status
    @Override
    public void removeUpdate(DocumentEvent e) {
        handleTextChange();
    }

    // EFFECTS: updates text status
    @Override
    public void changedUpdate(DocumentEvent e) {
        handleTextChange();
    }

    // MODIFIES: filter.getText()
    // EFFECT: hint text is gray, normal text is black
    private void handleTextChange() {
        if (filter.getText().equals(hint)) {
            filter.setForeground(Color.GRAY);
        } else {
            filter.setForeground(Color.BLACK);
        }
    }

    // EFFECT: helper method to close window
    private void closeWindow(JFrame frame) {
        frame.setVisible(false);;
    }

    private void printEventLogOnExit() {
        EventLog eventLog = EventLog.getInstance();
        System.out.println("============ EVENT LOG ============");
        for (Event event : eventLog) {
            System.out.println(event);
        }
        System.out.println("===================================");
    }
}
