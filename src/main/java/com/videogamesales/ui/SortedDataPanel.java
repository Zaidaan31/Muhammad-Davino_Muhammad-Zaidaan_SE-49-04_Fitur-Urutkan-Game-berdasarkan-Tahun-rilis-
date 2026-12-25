package com.videogamesales.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingWorker;
import javax.swing.border.EmptyBorder;
import javax.swing.table.AbstractTableModel;

import com.videogamesales.model.Game;
import com.videogamesales.sorting.QuickSort;
import com.videogamesales.sorting.SelectionSort;
import com.videogamesales.sorting.SortingStrategy;

/** Halaman tabel data game yang sudah diurutkan berdasarkan tahun rilis. */
public class SortedDataPanel extends JPanel {

    private final Color backgroundColor = new Color(245, 247, 250);
    private final Color primaryColor = new Color(37, 99, 235);
    private final Color textColor = new Color(35, 45, 60);
    private final Color mutedColor = new Color(120, 130, 145);
    private final Color borderColor = new Color(225, 230, 238);

    private final JComboBox<String> algorithmCombo = new JComboBox<>(
            new String[]{"Quick Sort", "Selection Sort"}
    );
    private final JSpinner dataCountSpinner = new JSpinner();
    private final JButton sortButton = new JButton("Urutkan Data");
    private final JLabel statusLabel = new JLabel("Belum ada data.");
    private final SortedGameTableModel tableModel = new SortedGameTableModel();

    private List<Game> games;

    public SortedDataPanel() {
        setLayout(new BorderLayout(0, 20));
        setBackground(backgroundColor);
        setBorder(new EmptyBorder(30, 30, 30, 30));

        add(createHeader(), BorderLayout.NORTH);

        JPanel content = new JPanel(new BorderLayout(0, 20));
        content.setOpaque(false);
        content.add(createControlPanel(), BorderLayout.NORTH);
        content.add(createTablePanel(), BorderLayout.CENTER);

        add(content, BorderLayout.CENTER);

        sortButton.setEnabled(false);
    }

    /** Dipanggil setelah dataset selesai dibaca. */
    public void setGames(List<Game> games) {
        this.games = games;

        if (games.isEmpty()) {
            return;
        }

        dataCountSpinner.setModel(
                new SpinnerNumberModel(games.size(), 1, games.size(), 100)
        );
        sortButton.setEnabled(true);
        sortData();
    }

    private JPanel createHeader() {
        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setOpaque(false);

        JLabel title = new JLabel("Hasil Sorting");
        title.setFont(new Font("SansSerif", Font.BOLD, 27));
        title.setForeground(textColor);

        JLabel subtitle = new JLabel(
                "Daftar game diurutkan berdasarkan tahun rilis (terlama ke terbaru)"
        );
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitle.setForeground(mutedColor);

        header.add(title);
        header.add(Box.createVerticalStrut(6));
        header.add(subtitle);

        return header;
    }

    private JPanel createControlPanel() {
        JPanel panel = createCard();
        panel.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 0));

        algorithmCombo.setPreferredSize(new Dimension(180, 36));
        dataCountSpinner.setPreferredSize(new Dimension(120, 36));

        sortButton.setBackground(primaryColor);
        sortButton.setForeground(Color.WHITE);
        sortButton.setFocusPainted(false);
        sortButton.setFont(new Font("SansSerif", Font.BOLD, 13));
        sortButton.setPreferredSize(new Dimension(160, 36));
        sortButton.addActionListener(e -> sortData());

        panel.add(createFieldLabel("Algoritma"));
        panel.add(algorithmCombo);
        panel.add(Box.createHorizontalStrut(10));
        panel.add(createFieldLabel("Jumlah Data"));
        panel.add(dataCountSpinner);
        panel.add(Box.createHorizontalStrut(10));
        panel.add(sortButton);

        return panel;
    }

    private JPanel createTablePanel() {
        JPanel panel = createCard();
        panel.setLayout(new BorderLayout(0, 15));

        JLabel title = new JLabel("Tabel Data Terurut");
        title.setFont(new Font("SansSerif", Font.BOLD, 16));
        title.setForeground(textColor);

        JTable table = new JTable(tableModel);
        table.setRowHeight(30);
        table.setFont(new Font("SansSerif", Font.PLAIN, 12));
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));
        table.getTableHeader().setReorderingAllowed(false);

        int[] columnWidths = {70, 380, 100, 130, 220};
        for (int i = 0; i < columnWidths.length; i++) {
            table.getColumnModel().getColumn(i)
                    .setPreferredWidth(columnWidths[i]);
        }

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(borderColor));

        statusLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        statusLabel.setForeground(mutedColor);

        panel.add(title, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(statusLabel, BorderLayout.SOUTH);

        return panel;
    }

    private void sortData() {
        String algorithm = (String) algorithmCombo.getSelectedItem();
        int dataCount = (int) dataCountSpinner.getValue();

        // Salinan array, supaya urutan data asli tidak berubah.
        Game[] data = games.subList(0, dataCount).toArray(new Game[0]);

        SortingStrategy strategy = "Selection Sort".equals(algorithm)
                ? new SelectionSort()
                : new QuickSort();

        sortButton.setEnabled(false);
        sortButton.setText("Mengurutkan...");

        SwingWorker<Game[], Void> worker = new SwingWorker<>() {

            @Override
            protected Game[] doInBackground() {
                strategy.sort(data);
                return data;
            }

            @Override
            protected void done() {
                try {
                    tableModel.setGames(get());
                    statusLabel.setText(
                            "Menampilkan " + dataCount
                            + " game, diurutkan dengan " + algorithm + "."
                    );
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(
                            SortedDataPanel.this,
                            "Sorting gagal: " + ex.getMessage(),
                            "Sorting Error",
                            JOptionPane.ERROR_MESSAGE
                    );
                } finally {
                    sortButton.setEnabled(true);
                    sortButton.setText("Urutkan Data");
                }
            }
        };

        worker.execute();
    }

    private JLabel createFieldLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("SansSerif", Font.BOLD, 12));
        label.setForeground(new Color(110, 120, 135));
        return label;
    }

    private JPanel createCard() {
        JPanel panel = new JPanel();
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(borderColor),
                new EmptyBorder(20, 20, 20, 20)
        ));

        return panel;
    }

    /** Model tabel yang membaca langsung dari array hasil sorting. */
    private static class SortedGameTableModel extends AbstractTableModel {

        private final String[] columns = {
            "No", "Nama Game", "Tahun Rilis", "Genre", "Publisher"
        };
        private Game[] games = new Game[0];

        void setGames(Game[] games) {
            this.games = games;
            fireTableDataChanged();
        }

        @Override
        public int getRowCount() {
            return games.length;
        }

        @Override
        public int getColumnCount() {
            return columns.length;
        }

        @Override
        public String getColumnName(int column) {
            return columns[column];
        }

        @Override
        public Object getValueAt(int row, int column) {
            Game game = games[row];

            switch (column) {
                case 0:
                    return row + 1;
                case 1:
                    return game.getName();
                case 2:
                    return game.getYear();
                case 3:
                    return game.getGenre();
                default:
                    return game.getPublisher();
            }
        }
    }
}
