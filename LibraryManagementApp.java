import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;

// Book class (Serializable)
class Book implements Serializable {

    private String id;
    private String title;
    private String author;
    private String genre;
    private int quantity;

    public Book(String id, String title, String author, String genre, int quantity) {

        this.id = id;
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.quantity = quantity;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getGenre() {
        return genre;
    }

    public int getQuantity() {
        return quantity;
    }

}

// Main GUI
public class LibraryManagementApp extends JFrame {

    private JTextField idField, titleField, authorField, genreField, qtyField;

    private DefaultTableModel tableModel;

    private ArrayList<Book> books;

    private final String FILE = "books.dat";

    public LibraryManagementApp() {

        books = loadBooks();

        setTitle("Library Management System");

        setSize(700, 500);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        // Top panel
        JPanel inputPanel = new JPanel(new GridLayout(6, 2));

        inputPanel.add(new JLabel("Book ID"));
        idField = new JTextField();
        inputPanel.add(idField);

        inputPanel.add(new JLabel("Title"));
        titleField = new JTextField();
        inputPanel.add(titleField);

        inputPanel.add(new JLabel("Author"));
        authorField = new JTextField();
        inputPanel.add(authorField);

        inputPanel.add(new JLabel("Genre"));
        genreField = new JTextField();
        inputPanel.add(genreField);

        inputPanel.add(new JLabel("Quantity"));
        qtyField = new JTextField();
        inputPanel.add(qtyField);

        JButton addBtn = new JButton("Add Book");
        JButton deleteBtn = new JButton("Delete Book");

        inputPanel.add(addBtn);
        inputPanel.add(deleteBtn);

        add(inputPanel, BorderLayout.NORTH);

        // Table
        tableModel = new DefaultTableModel(
                new String[] { "ID", "Title", "Author", "Genre", "Qty" }, 0);

        JTable table = new JTable(tableModel);

        add(new JScrollPane(table), BorderLayout.CENTER);

        // Load existing
        refreshTable();

        // Add book event
        addBtn.addActionListener(e -> addBook());

        // Delete event
        deleteBtn.addActionListener(e -> {

            int row = table.getSelectedRow();

            if (row >= 0) {

                books.remove(row);

                saveBooks();

                refreshTable();
            }
        });

    }

    private void addBook() {

        try {

            String id = idField.getText();

            String title = titleField.getText();

            String author = authorField.getText();

            String genre = genreField.getText();

            int qty = Integer.parseInt(qtyField.getText());

            Book book = new Book(id, title, author, genre, qty);

            books.add(book);

            saveBooks();

            refreshTable();

            clearFields();

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(this,
                    "Invalid input");
        }
    }

    private void refreshTable() {

        tableModel.setRowCount(0);

        for (Book b : books) {

            tableModel.addRow(new Object[] {

                    b.getId(),
                    b.getTitle(),
                    b.getAuthor(),
                    b.getGenre(),
                    b.getQuantity()
            });
        }
    }

    private void clearFields() {

        idField.setText("");

        titleField.setText("");

        authorField.setText("");

        genreField.setText("");

        qtyField.setText("");
    }

    // Save books to file
    private void saveBooks() {

        try {

            ObjectOutputStream oos = new ObjectOutputStream(
                    new FileOutputStream(FILE));

            oos.writeObject(books);

            oos.close();

        } catch (Exception e) {

            System.out.println("Save error");
        }
    }

    // Load books
    private ArrayList<Book> loadBooks() {

        try {

            ObjectInputStream ois = new ObjectInputStream(
                    new FileInputStream(FILE));

            ArrayList<Book> list = (ArrayList<Book>) ois.readObject();

            ois.close();

            return list;

        } catch (Exception e) {

            return new ArrayList<>();
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new LibraryManagementApp().setVisible(true);
        });
    }

}
