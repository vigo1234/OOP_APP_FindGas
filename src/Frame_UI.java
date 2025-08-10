import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.Scanner;

public class Frame_UI extends JFrame {
    // Theme colors
    private static final Color COLOR_DARK     = new Color(10, 64, 12);      // Main dark
    private static final Color COLOR_MEDIUM   = new Color(129, 144, 103);   // Secondary
    private static final Color COLOR_LIGHT    = new Color(177, 171, 134);   // Mid-light
    private static final Color COLOR_BRIGHT   = new Color(254, 250, 224);   // Bright background

    // Status colors (customized to fit theme)
    private static final Color COLOR_ALERT    = new Color(200, 50, 50);     // Alert
    private static final Color COLOR_WARNING  = new Color(240, 210, 80);    // Warning
    private static final Color COLOR_SAFE     = new Color(80, 160, 80);     // Safe

    // Components
    JPanel pTop, pCenter, pRight;
    JPanel centerMainPanel, topMainPanel, rightMainPanel;
    JPanel topInnerP, downInnerP;
    JLabel labelP;
    JTextField textF;
    JButton button;
    JPanel tablePanel;
    private File selectedFile;
    calculate_gas cal = new calculate_gas();
    double[][] grid;
    Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();

    // Constructor
    Frame_UI() {
        setFrame();
        setVisible(true);
    }

    // Set up main frame
    public void setFrame() {
        setExtendedState(MAXIMIZED_BOTH);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        add(setTopbar(), BorderLayout.NORTH);
        add(setPCenter(), BorderLayout.CENTER);
        add(setPRight(), BorderLayout.EAST);
    }

    // Create top bar panel
    public JPanel setTopbar() {
        pTop = new JPanel(new BorderLayout());
        topMainPanel = new JPanel();

        JLabel title = new JLabel("Try to find gas if you can");
        title.setFont(new Font("SF Pro Display", Font.BOLD, 28));
        title.setForeground(COLOR_DARK);

        pTop.setPreferredSize(new Dimension(screenSize.width, screenSize.height / 5));
        pTop.setBackground(COLOR_DARK);
        pTop.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        topMainPanel.setBorder(new EmptyBorder(50, 10, 10, 10));
        topMainPanel.setBackground(COLOR_BRIGHT);
        topMainPanel.add(title);

        pTop.add(topMainPanel, BorderLayout.CENTER);
        return pTop;
    }

    // Create center panel
    public JPanel setPCenter() {
        pCenter = new JPanel(new BorderLayout());
        centerMainPanel = new JPanel();

        pCenter.setPreferredSize(new Dimension(screenSize.width, screenSize.height));
        pCenter.setBackground(COLOR_MEDIUM);
        pCenter.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));

        centerMainPanel.setLayout(new BorderLayout());
        centerMainPanel.setBackground(COLOR_BRIGHT);

        pCenter.add(centerMainPanel, BorderLayout.CENTER);
        return pCenter;
    }

    // Create right panel
    public JPanel setPRight() {
        pRight = new JPanel(new GridLayout(3,1,10,10));
        pRight.setPreferredSize(new Dimension(screenSize.width / 5, screenSize.height));
        pRight.setBackground(COLOR_DARK);
        pRight.setBorder(new EmptyBorder(10, 10, 10, 10));

        // ───── TOP ─────
        topInnerP = new JPanel(new BorderLayout());
        topInnerP.setBackground(COLOR_BRIGHT);
        topInnerP.setPreferredSize(new Dimension(screenSize.width / 5, screenSize.height / 6));


        labelP = new JLabel("Status", SwingConstants.CENTER);
        labelP.setFont(new Font("SansSerif", Font.BOLD, 16));
        labelP.setForeground(COLOR_DARK);
        topInnerP.add(labelP, BorderLayout.CENTER);

        // ───── CENTER ─────
        rightMainPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        rightMainPanel.setBackground(COLOR_BRIGHT);
        rightMainPanel.setBorder(new EmptyBorder(15, 10, 15, 10));


        JPanel colorGasP = new JPanel();
        colorGasP.setLayout(new BoxLayout(colorGasP,BoxLayout.X_AXIS));
        colorGasP.setBackground(COLOR_BRIGHT);
        colorGasP.setBorder(new EmptyBorder(10, 0, 0, 0));

        JPanel redP = new JPanel();
        redP.setBackground(COLOR_ALERT);
        redP.setPreferredSize(new Dimension(90,30));
        JPanel yellowP = new JPanel();
        yellowP.setBackground(COLOR_WARNING);
        yellowP.setPreferredSize(new Dimension(90,30));
        JPanel greenP = new JPanel();
        greenP.setBackground(COLOR_SAFE);
        greenP.setPreferredSize(new Dimension(90,30));

        colorGasP.add(redP);
        colorGasP.add(yellowP);
        colorGasP.add(greenP);
        redP.add(new JLabel("gas = 0%", SwingConstants.CENTER));
        yellowP.add(new JLabel("gas < 50%", SwingConstants.CENTER));
        greenP.add(new JLabel("gas ≥ 50%", SwingConstants.CENTER));

        rightMainPanel.add(colorGasP);

        // ───── BOTTOM ─────
        downInnerP = new JPanel();
        downInnerP.setLayout(new BoxLayout(downInnerP, BoxLayout.Y_AXIS));
        downInnerP.setBackground(COLOR_BRIGHT);
        downInnerP.setBorder(new EmptyBorder(10, 10, 10, 10));


        textF = new JTextField("2500");
        textF.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));

        button = new JButton("OK");
        JButton buttonClear = new JButton("Clear");
        JButton openFileB = new JButton("UPLOAD FILE");

        JPanel addDiffP = new JPanel();
        addDiffP.setLayout(new BoxLayout(addDiffP, BoxLayout.X_AXIS));
        addDiffP.setBackground(COLOR_BRIGHT);
        addDiffP.add(textF);
        addDiffP.add(Box.createHorizontalStrut(10));
        addDiffP.add(button);

        JPanel addFileP = new JPanel(new GridLayout(2, 1, 0, 5));
        addFileP.setBackground(COLOR_BRIGHT);
        addFileP.add(openFileB);
        addFileP.add(buttonClear);

        downInnerP.add(addDiffP);
        downInnerP.add(Box.createVerticalStrut(15));
        downInnerP.add(addFileP);

        // ───── ACTIONS ─────
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cal.setF(Double.parseDouble(textF.getText()));
                updategrid(grid, false);
            }
        });

        buttonClear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cal.setF(Double.parseDouble(textF.getText()));
                grid = new double[10][20];
                updategrid(grid, true);
            }
        } );

        openFileB.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                uploadFile();
            }
        });

        // ───── ADD TO MAIN PANEL ─────
        pRight.add(topInnerP);
        pRight.add(rightMainPanel);
        pRight.add(downInnerP);

        return pRight;
    }

    // File upload logic
    public void uploadFile() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Select dept.txt File");
        fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
        fileChooser.setAcceptAllFileFilterUsed(false);
        fileChooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Text Files", "txt"));
        fileChooser.setCurrentDirectory(new File("src"));

        int result = fileChooser.showOpenDialog(null);
        if (result == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            if (file.getName().equalsIgnoreCase("dept.txt")) {
                selectedFile = file;
                labelP.setText("Selected : " + file.getName());
                readData();
            } else {
                labelP.setText("Invalid file. Please select dept.txt only.");
            }
        }
    }

    public void readData() {
        try {
            Scanner scan = new Scanner(selectedFile);
            StringBuilder allText = new StringBuilder();
            while (scan.hasNextLine()) {
                allText.append(scan.nextLine()).append(" ");
            }
            scan.close();

            String[] parts = allText.toString().trim().split("\\s+");
            double[] flatData = new double[parts.length];
            for (int i = 0; i < parts.length; i++) {
                flatData[i] = Double.parseDouble(parts[i]);
            }

            int rows = 10;
            int cols = 20;
            grid = new double[rows][cols];
            int index = 0;
            for (int r = 0; r < rows; r++) {
                for (int c = 0; c < cols; c++) {
                    if (index < flatData.length) {
                        grid[r][c] = flatData[index++];
                    } else {
                        grid[r][c] = 0.0;
                    }
                }
            }

            updategrid(grid, false);

        } catch (Exception ex) {
            ex.printStackTrace();
            labelP.setText("Error reading file or parsing data.");
        }
    }

    private void updategrid(double[][] grid, boolean clear) {
        centerMainPanel.removeAll();
        if (!clear) {
            centerMainPanel.add(createTable(grid), BorderLayout.CENTER);
        }
        centerMainPanel.revalidate();
        centerMainPanel.repaint();
    }

    public JPanel createTable(double[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;

        tablePanel = new JPanel(new GridLayout(rows, cols, 2, 2));
        tablePanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                double value = grid[r][c];
                double per = cal.CalP(value);
                double vom = cal.Calvalum(value);
                String perText = String.format("%.2f%%", per);
                String vomText = String.format("%.2f", vom);
                String percentUI = String.format("%.1f%%", per);
                JLabel vumPer = new JLabel(percentUI);
                JPanel cell = new JPanel();
                cell.setPreferredSize(new Dimension(30, 30));
                cell.setBorder(BorderFactory.createCompoundBorder(new LineBorder(COLOR_DARK), new EmptyBorder(10, 0, 0, 0)));

                if (per <= 0) {
                    cell.setBackground(COLOR_ALERT);
                } else if (per < 50) {
                    cell.setBackground(COLOR_WARNING);
                } else {
                    cell.setBackground(COLOR_SAFE);
                }

                int finalR = r;
                int finalC = c;
                cell.add(vumPer, BorderLayout.CENTER);
                cell.addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseEntered(MouseEvent e) {
                        labelP.setText("Cell [" + finalR + "," + finalC + "] = " + perText + " Volum = " + vomText);
                    }

                    @Override
                    public void mouseExited(MouseEvent e) {
                        labelP.setText("Hover over a cell to see value");
                    }
                });

                tablePanel.add(cell);
            }
        }

        return tablePanel;
    }

    // Main method
    public static void main(String[] args) {
        new Frame_UI();
    }
}
