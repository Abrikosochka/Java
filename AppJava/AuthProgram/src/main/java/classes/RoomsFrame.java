package classes;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

public class RoomsFrame extends JFrame {
    private final RoomDao roomDao;
    private JTextField numberField;
    private JSpinner guestsSpinner;
    private JTextField areaField;
    private JLabel photoPreview;
    private byte[] selectedPhotoBytes;
    private DefaultTableModel tableModel;
    private JTable table;

    public RoomsFrame(String dbPath) {
        super("Rooms Management");
        this.roomDao = new DbRoomDaoImpl(dbPath);
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        setSize(720, 480);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Add Room", createAddPanel());
        tabs.addTab("View Rooms", createListPanel());
        setContentPane(tabs);
        refreshRooms();
    }

    private JPanel createAddPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gc = new GridBagConstraints();
        gc.insets = new Insets(6, 6, 6, 6);
        gc.fill = GridBagConstraints.HORIZONTAL;

        numberField = new JTextField();
        areaField = new JTextField();
        guestsSpinner = new JSpinner(new SpinnerNumberModel(1, 1, 20, 1));
        JButton choosePhotoBtn = new JButton("Choose Photo");
        photoPreview = new JLabel();
        photoPreview.setPreferredSize(new Dimension(160, 120));
        photoPreview.setHorizontalAlignment(SwingConstants.CENTER);
        photoPreview.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        JButton saveBtn = new JButton("Save Room");

        gc.gridx = 0; gc.gridy = 0; panel.add(new JLabel("Number:"), gc);
        gc.gridx = 1; gc.gridy = 0; panel.add(numberField, gc);
        gc.gridx = 0; gc.gridy = 1; panel.add(new JLabel("Area (m²):"), gc);
        gc.gridx = 1; gc.gridy = 1; panel.add(areaField, gc);
        gc.gridx = 0; gc.gridy = 2; panel.add(new JLabel("Guests:"), gc);
        gc.gridx = 1; gc.gridy = 2; panel.add(guestsSpinner, gc);
        gc.gridx = 0; gc.gridy = 3; panel.add(new JLabel("Photo:"), gc);
        gc.gridx = 1; gc.gridy = 3; panel.add(choosePhotoBtn, gc);
        gc.gridx = 1; gc.gridy = 4; panel.add(photoPreview, gc);
        gc.gridx = 1; gc.gridy = 5; panel.add(saveBtn, gc);

        choosePhotoBtn.addActionListener(e -> choosePhoto());
        saveBtn.addActionListener(e -> saveRoom());

        return panel;
    }

    private JPanel createListPanel() {
        JPanel panel = new JPanel(new BorderLayout(6, 6));
        tableModel = new DefaultTableModel(new Object[]{"ID", "Number", "Area", "Guests"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        table = new JTable(tableModel);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        JLabel img = new JLabel();
        img.setPreferredSize(new Dimension(220, 160));
        img.setHorizontalAlignment(SwingConstants.CENTER);
        img.setBorder(BorderFactory.createTitledBorder("Photo"));
        panel.add(img, BorderLayout.EAST);

        table.getSelectionModel().addListSelectionListener(e -> {
            int idx = table.getSelectedRow();
            if (idx < 0) { img.setIcon(null); return; }
            Integer id = (Integer) tableModel.getValueAt(idx, 0);
            // Reload to get photo
            List<Room> rooms = roomDao.getAll();
            for (Room r : rooms) {
                if (r.getId() != null && r.getId().equals(id)) {
                    img.setIcon(toScaledIcon(r.getPhoto(), img.getWidth(), img.getHeight()));
                    break;
                }
            }
        });
        return panel;
    }

    private void choosePhoto() {
        JFileChooser chooser = new JFileChooser();
        int res = chooser.showOpenDialog(this);
        if (res == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            try {
                selectedPhotoBytes = Files.readAllBytes(file.toPath());
                photoPreview.setIcon(toScaledIcon(selectedPhotoBytes, photoPreview.getWidth(), photoPreview.getHeight()));
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Cannot read image: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void saveRoom() {
        String number = numberField.getText().trim();
        String areaTxt = areaField.getText().trim();
        int guests = (Integer) guestsSpinner.getValue();

        if (number.isEmpty() || areaTxt.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Fill all required fields", "Validation", JOptionPane.WARNING_MESSAGE);
            return;
        }
        double area;
        try {
            area = Double.parseDouble(areaTxt);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Area must be a number", "Validation", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Room room = new Room(number, area, guests, selectedPhotoBytes);
        roomDao.save(room);
        JOptionPane.showMessageDialog(this, "Room saved", "Success", JOptionPane.INFORMATION_MESSAGE);
        clearForm();
        refreshRooms();
    }

    private void clearForm() {
        numberField.setText("");
        areaField.setText("");
        guestsSpinner.setValue(1);
        selectedPhotoBytes = null;
        photoPreview.setIcon(null);
    }

    private void refreshRooms() {
        List<Room> rooms = roomDao.getAll();
        tableModel.setRowCount(0);
        for (Room r : rooms) {
            tableModel.addRow(new Object[]{ r.getId(), r.getNumber(), r.getArea(), r.getGuests() });
        }
    }

    private static ImageIcon toScaledIcon(byte[] bytes, int w, int h) {
        if (bytes == null) return null;
        ImageIcon icon = new ImageIcon(bytes);
        if (icon.getIconWidth() <= 0 || icon.getIconHeight() <= 0) return icon;
        Image scaled = icon.getImage().getScaledInstance(Math.max(1, w), Math.max(1, h), Image.SCALE_SMOOTH);
        return new ImageIcon(scaled);
    }
}

