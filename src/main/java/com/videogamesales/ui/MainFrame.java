package com.videogamesales.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.io.IOException;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingWorker;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.axis.LogAxis;
import org.jfree.chart.axis.NumberAxis;
import org.jfree.chart.axis.ValueAxis;
import org.jfree.chart.renderer.xy.XYLineAndShapeRenderer;
import org.jfree.data.xy.XYSeries;
import org.jfree.data.xy.XYSeriesCollection;

import com.videogamesales.model.BenchmarkResult;
import com.videogamesales.model.Game;
import com.videogamesales.service.BenchmarkService;
import com.videogamesales.service.GameService;

public class MainFrame extends JFrame {

    private final Color backgroundColor = new Color(245, 247, 250);
    private final Color primaryColor = new Color(37, 99, 235);
    private final Color sidebarColor = new Color(24, 35, 56);
    private final Color textColor = new Color(35, 45, 60);
    private JComboBox<String> algorithmCombo;
    private JComboBox<String> scenarioCombo;
    private JSpinner inputSizeSpinner;
    private JButton runButton;
    private JButton runAllButton;
    private List<Game> games;
    private final BenchmarkService benchmarkService
            = new BenchmarkService();

    private DefaultTableModel tableModel;
    private JTable resultTable;
    private final XYSeriesCollection chartDataset = new XYSeriesCollection();

    public MainFrame() {
        setTitle("Video Game Sales Analyzer");
        setSize(1200, 750);
        setMinimumSize(new Dimension(950, 650));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        add(createSidebar(), BorderLayout.WEST);
        add(createDashboard(), BorderLayout.CENTER);
        try {
            GameService gameService = new GameService();
            games = gameService.loadGames("data/vgsales.csv");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Gagal membaca dataset: " + e.getMessage(),
                    "Dataset Error",
                    JOptionPane.ERROR_MESSAGE
            );

            games = java.util.Collections.emptyList();
        }
    }

    private JPanel createSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(220, 0));
        sidebar.setBackground(sidebarColor);
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(new EmptyBorder(30, 20, 25, 20));

        JLabel title = new JLabel("VG SALES");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 24));

        JLabel subtitle = new JLabel("ANALYZER");
        subtitle.setForeground(new Color(160, 175, 200));
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 12));

        sidebar.add(title);
        sidebar.add(subtitle);
        sidebar.add(Box.createVerticalStrut(45));

        sidebar.add(createMenuLabel("Dashboard", true));

        sidebar.add(Box.createVerticalGlue());

        JLabel footer = new JLabel("AKA Project - 2026");
        footer.setForeground(new Color(160, 175, 200));
        footer.setFont(new Font("SansSerif", Font.PLAIN, 11));

        sidebar.add(footer);

        return sidebar;
    }

    private JLabel createMenuLabel(String text, boolean active) {
        JLabel label = new JLabel("   " + text);
        label.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        label.setPreferredSize(new Dimension(180, 42));
        label.setOpaque(true);
        label.setBackground(active ? primaryColor : sidebarColor);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("SansSerif", Font.BOLD, 13));
        return label;
    }

    private JPanel createDashboard() {
        JPanel dashboard = new JPanel(new BorderLayout(0, 20));
        dashboard.setBackground(backgroundColor);
        dashboard.setBorder(new EmptyBorder(30, 30, 30, 30));

        dashboard.add(createHeader(), BorderLayout.NORTH);

        JPanel content = new JPanel(new BorderLayout(0, 20));
        content.setOpaque(false);

        content.add(createControlPanel(), BorderLayout.NORTH);
        content.add(createAnalysisPanel(), BorderLayout.CENTER);

        dashboard.add(content, BorderLayout.CENTER);

        return dashboard;
    }

    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);

        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setOpaque(false);

        JLabel title = new JLabel("Dashboard");
        title.setFont(new Font("SansSerif", Font.BOLD, 27));
        title.setForeground(textColor);

        JLabel subtitle = new JLabel(
                "Analisis performa algoritma sorting Video Game Sales Dataset"
        );
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitle.setForeground(new Color(120, 130, 145));

        titlePanel.add(title);
        titlePanel.add(Box.createVerticalStrut(6));
        titlePanel.add(subtitle);

        header.add(titlePanel, BorderLayout.WEST);

        return header;
    }

    private JPanel createControlPanel() {
        JPanel panel = createCard();
        panel.setLayout(new BorderLayout(0, 20));

        JLabel title = new JLabel("Pengaturan Pengujian");
        title.setFont(new Font("SansSerif", Font.BOLD, 16));
        title.setForeground(textColor);

        JPanel controls = new JPanel(new GridLayout(1, 3, 20, 0));
        controls.setOpaque(false);

        JPanel algorithmField = createInputField("Algoritma");
        algorithmCombo = new JComboBox<>(
                new String[]{"Selection Sort", "Quick Sort"}
        );
        algorithmField.add(algorithmCombo);

        JPanel sizeField = createInputField("Ukuran Input");
        inputSizeSpinner = new JSpinner(
                new SpinnerNumberModel(1000, 100, 16327, 100)
        );
        sizeField.add(inputSizeSpinner);

        JPanel scenarioField = createInputField("Skenario");
        scenarioCombo = new JComboBox<>(
                new String[]{
                    "Best Case (Terurut Naik)",
                    "Average Case (Acak)",
                    "Worst Case (Terurut Turun)"
                }
        );
        scenarioField.add(scenarioCombo);

        controls.add(algorithmField);
        controls.add(sizeField);
        controls.add(scenarioField);

        runButton = new JButton("Jalankan Pengujian");
        runButton.setBackground(primaryColor);
        runButton.setForeground(Color.WHITE);
        runButton.setFocusPainted(false);
        runButton.setFont(new Font("SansSerif", Font.BOLD, 13));
        runButton.setPreferredSize(new Dimension(190, 40));

        runButton.addActionListener(e -> {
            String algorithm = (String) algorithmCombo.getSelectedItem();
            String scenario = (String) scenarioCombo.getSelectedItem();
            int inputSize = (int) inputSizeSpinner.getValue();

            if (games == null || games.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Dataset belum berhasil dimuat.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            if (inputSize > games.size()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Ukuran input melebihi jumlah data tersedia.",
                        "Input tidak valid",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            runButton.setEnabled(false);
            runAllButton.setEnabled(false);
            runButton.setText("Memproses...");

            SwingWorker<BenchmarkResult, Void> worker
                    = new SwingWorker<BenchmarkResult, Void>() {

                @Override
                protected BenchmarkResult doInBackground() {
                    return benchmarkService.runBenchmark(
                            games,
                            algorithm,
                            inputSize,
                            scenario
                    );
                }

                @Override
                protected void done() {
                    try {
                        BenchmarkResult result = get();

                        addResult(result);

                        JOptionPane.showMessageDialog(
                                MainFrame.this,
                                "Pengujian berhasil!\n\n"
                                + "Algoritma: " + result.getAlgorithm()
                                + "\nSkenario: " + result.getScenario()
                                + "\nUkuran input: " + result.getInputSize()
                                + "\nJumlah perbandingan: "
                                + result.getComparisonCount()
                                + "\nRunning time: "
                                + String.format(
                                        "%.3f ms",
                                        result.getExecutionTime()
                                ),
                                "Hasil Benchmark",
                                JOptionPane.INFORMATION_MESSAGE
                        );

                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(
                                MainFrame.this,
                                "Pengujian gagal: " + ex.getMessage(),
                                "Benchmark Error",
                                JOptionPane.ERROR_MESSAGE
                        );
                    } finally {
                        runButton.setEnabled(true);
                        runAllButton.setEnabled(true);
                        runButton.setText("Jalankan Pengujian");
                    }
                }
            };

            worker.execute();
        });

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setOpaque(false);
        runAllButton = new JButton("Jalankan Semua");
        runAllButton.setFocusPainted(false);
        runAllButton.setFont(new Font("SansSerif", Font.BOLD, 13));
        runAllButton.setPreferredSize(new Dimension(190, 40));
        runAllButton.addActionListener(e -> runAllBenchmarks());

        buttonPanel.add(runAllButton);
        buttonPanel.add(runButton);

        panel.add(title, BorderLayout.NORTH);
        panel.add(controls, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        return panel;
    }

    private void runAllBenchmarks() {
        if (games == null || games.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Dataset belum berhasil dimuat.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        String[] algorithms = {"Selection Sort", "Quick Sort"};
        int[] inputSizes = {100, 1000, 5000, 10000, games.size()};
        String[] scenarios = new String[scenarioCombo.getItemCount()];

        for (int i = 0; i < scenarios.length; i++) {
            scenarios[i] = scenarioCombo.getItemAt(i);
        }

        int total = algorithms.length * inputSizes.length * scenarios.length;

        tableModel.setRowCount(0);
        chartDataset.removeAllSeries();
        runButton.setEnabled(false);
        runAllButton.setEnabled(false);
        runAllButton.setText("Memproses 0/" + total);

        SwingWorker<Void, BenchmarkResult> worker = new SwingWorker<>() {

            @Override
            protected Void doInBackground() {
                for (String scenario : scenarios) {
                    for (int inputSize : inputSizes) {
                        for (String algorithm : algorithms) {
                            publish(benchmarkService.runBenchmark(
                                    games,
                                    algorithm,
                                    inputSize,
                                    scenario
                            ));
                        }
                    }
                }

                return null;
            }

            @Override
            protected void process(List<BenchmarkResult> results) {
                for (BenchmarkResult result : results) {
                    addResult(result);
                }

                runAllButton.setText(
                        "Memproses " + tableModel.getRowCount() + "/" + total
                );
            }

            @Override
            protected void done() {
                try {
                    get();

                    JOptionPane.showMessageDialog(
                            MainFrame.this,
                            "Semua pengujian selesai.",
                            "Hasil Benchmark",
                            JOptionPane.INFORMATION_MESSAGE
                    );
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(
                            MainFrame.this,
                            "Pengujian gagal: " + ex.getMessage(),
                            "Benchmark Error",
                            JOptionPane.ERROR_MESSAGE
                    );
                } finally {
                    runButton.setEnabled(true);
                    runAllButton.setEnabled(true);
                    runAllButton.setText("Jalankan Semua");
                }
            }
        };

        worker.execute();
    }

    private void addResult(BenchmarkResult result) {
        tableModel.addRow(new Object[]{
            result.getAlgorithm(),
            result.getScenario(),
            result.getInputSize(),
            result.getComparisonCount(),
            String.format("%.3f ms", result.getExecutionTime())
        });

        updateChart(result);
    }

    private JPanel createInputField(String labelText) {
        JPanel field = new JPanel();
        field.setLayout(new BoxLayout(field, BoxLayout.Y_AXIS));
        field.setOpaque(false);

        JLabel label = new JLabel(labelText);
        label.setFont(new Font("SansSerif", Font.BOLD, 12));
        label.setForeground(new Color(110, 120, 135));

        field.add(label);
        field.add(Box.createVerticalStrut(10));

        return field;
    }

    private JPanel createInfoField(String labelText, String value) {
        JPanel field = new JPanel();
        field.setLayout(new BoxLayout(field, BoxLayout.Y_AXIS));
        field.setOpaque(false);

        JLabel label = new JLabel(labelText);
        label.setFont(new Font("SansSerif", Font.BOLD, 12));
        label.setForeground(new Color(110, 120, 135));

        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        valueLabel.setForeground(textColor);

        field.add(label);
        field.add(Box.createVerticalStrut(10));
        field.add(valueLabel);

        return field;
    }

    private JTabbedPane createAnalysisPanel() {
        JPanel tablePanel = createCard();
        tablePanel.setLayout(new BorderLayout(0, 15));

        JLabel tableTitle = new JLabel("Tabel Hasil Pengujian");
        tableTitle.setFont(new Font("SansSerif", Font.BOLD, 16));
        tableTitle.setForeground(textColor);

        String[] columns = {
            "Algoritma",
            "Skenario",
            "Ukuran Input",
            "Perbandingan",
            "Running Time"
        };

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        resultTable = new JTable(tableModel);
        resultTable.setRowHeight(30);
        resultTable.setFont(new Font("SansSerif", Font.PLAIN, 12));
        resultTable.getTableHeader().setFont(
                new Font("SansSerif", Font.BOLD, 12)
        );

        JScrollPane scrollPane = new JScrollPane(resultTable);
        scrollPane.setBorder(
                BorderFactory.createLineBorder(
                        new Color(225, 230, 238)
                )
        );

        tablePanel.add(tableTitle, BorderLayout.NORTH);
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(new Font("SansSerif", Font.BOLD, 13));
        tabs.addTab("Tabel Hasil", tablePanel);
        tabs.addTab("Grafik Running Time", createChartPanel());

        return tabs;
    }

    private JPanel createChartPanel() {
        JFreeChart chart = ChartFactory.createXYLineChart(
                "Perbandingan Running Time",
                "Ukuran Input (n)",
                "Running Time (ms)",
                chartDataset
        );

        XYLineAndShapeRenderer renderer
                = new XYLineAndShapeRenderer(true, true);
        Color[] seriesColors = {
            Color.RED, Color.BLUE, new Color(0, 140, 70),
            new Color(215, 120, 0), Color.MAGENTA, new Color(0, 130, 140)
        };

        for (int i = 0; i < seriesColors.length; i++) {
            renderer.setSeriesPaint(i, seriesColors[i]);
        }

        chart.getXYPlot().setRenderer(renderer);
        chart.getXYPlot().setBackgroundPaint(Color.WHITE);
        chart.getXYPlot().setRangeGridlinePaint(new Color(210, 215, 225));
        chart.getXYPlot().setDomainGridlinePaint(new Color(210, 215, 225));

        NumberAxis inputAxis = (NumberAxis) chart.getXYPlot().getDomainAxis();
        inputAxis.setAutoRangeIncludesZero(true);

        ValueAxis linearAxis = chart.getXYPlot().getRangeAxis();
        LogAxis logAxis = new LogAxis("Running Time (ms, skala log)");

        JCheckBox logScaleCheck = new JCheckBox("Skala logaritmik");
        logScaleCheck.setOpaque(false);
        logScaleCheck.addActionListener(e -> chart.getXYPlot().setRangeAxis(
                logScaleCheck.isSelected() ? logAxis : linearAxis
        ));

        JPanel panel = createCard();
        panel.setLayout(new BorderLayout());
        panel.add(logScaleCheck, BorderLayout.NORTH);
        panel.add(new ChartPanel(chart), BorderLayout.CENTER);

        return panel;
    }

    private void updateChart(BenchmarkResult result) {
        String seriesName = result.getAlgorithm()
                + " - " + result.getScenario();

        if (chartDataset.getSeriesIndex(seriesName) < 0) {
            chartDataset.addSeries(new XYSeries(seriesName));
        }

        XYSeries series = chartDataset.getSeries(
                chartDataset.getSeriesIndex(seriesName)
        );

        series.addOrUpdate(result.getInputSize(), result.getExecutionTime());
    }

    private JPanel createCard() {
        JPanel panel = new JPanel();
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(225, 230, 238)),
                new EmptyBorder(20, 20, 20, 20)
        ));

        return panel;
    }
}
