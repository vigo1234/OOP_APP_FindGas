import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.Scanner;

public class Frame_UI extends JFrame {
    // Components
    JPanel pTop, pCenter, pRight;
    JPanel centerMainPanel, topMainPanel, rightMainPanel; // แยก panel ชัดเจนไม่ซ้ำกัน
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
        setVisible(true);  // ต้องมีเพื่อให้ JFrame แสดง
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
        title.setForeground(Color.BLACK);

        pTop.setPreferredSize(new Dimension(screenSize.width, screenSize.height / 5));
        pTop.setBackground(Color.GRAY);
        pTop.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        topMainPanel.setBackground(Color.WHITE);
        topMainPanel.add(title);

        pTop.add(topMainPanel, BorderLayout.CENTER);

        return pTop;
    }

    // Create center panel
    public JPanel setPCenter() {
        pCenter = new JPanel(new BorderLayout());
        centerMainPanel = new JPanel();

        pCenter.setPreferredSize(new Dimension(screenSize.width, screenSize.height));
        pCenter.setBackground(Color.BLUE);
        pCenter.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));

        centerMainPanel.setLayout(new BorderLayout());
        centerMainPanel.setBackground(Color.WHITE);

        pCenter.add(centerMainPanel, BorderLayout.CENTER);
        return pCenter;
    }

    // Create right panel
    public JPanel setPRight() {
        pRight = new JPanel(new BorderLayout());
        rightMainPanel = new JPanel(new BorderLayout());
        topInnerP = new JPanel();
        downInnerP = new JPanel();

        labelP = new JLabel();
        textF = new JTextField("2500");
        button = new JButton("OK");


        // Additional UI Panels for color bars and texts
        JPanel colorGasP = new JPanel();
        JPanel redP = new JPanel();
        JPanel yellowP = new JPanel();
        JPanel greenP = new JPanel();
        JPanel gasText = new JPanel();
        JPanel addDiffP = new JPanel();
        JPanel addFileP = new JPanel();

        JButton openFileB = new JButton("UPLOAD FILE");
        JButton buttonclear = new JButton("Clear");
        JLabel gasTitle = new JLabel("Gas Density Gradient");
        gasTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Setup main right panel
        pRight.setPreferredSize(new Dimension(screenSize.width / 5, screenSize.height));
        pRight.setBackground(Color.RED);
        pRight.setBorder(new EmptyBorder(10, 10, 10, 10));

        // Top area
        topInnerP.setBackground(Color.WHITE);
        topInnerP.setPreferredSize(new Dimension(screenSize.width / 5, screenSize.height / 4));
        topInnerP.add(labelP, BorderLayout.SOUTH);


        // Center area - color bars and labels
        rightMainPanel.setLayout(new BoxLayout(rightMainPanel, BoxLayout.Y_AXIS));
        rightMainPanel.setBackground(Color.WHITE);
        rightMainPanel.setPreferredSize(new Dimension(screenSize.width / 5, screenSize.height / 4));
        rightMainPanel.setBorder(new EmptyBorder(0, 10, 10, 10));

        colorGasP.setLayout(new BoxLayout(colorGasP, BoxLayout.X_AXIS));
        colorGasP.setBorder(new EmptyBorder(50, 10, 0, 10));

        gasText.setBorder(new EmptyBorder(0, 10, 50, 10));
        gasText.setLayout(new BoxLayout(gasText, BoxLayout.X_AXIS));
        gasText.add(new Label(" gas = 0% "));
        gasText.add(new Label(" gas < 50% "));
        gasText.add(new Label(" gas >= 50% "));

        // Color bars with fixed size and colors
        redP.setBackground(Color.RED);
        redP.setPreferredSize(new Dimension(200, 10));

        yellowP.setBackground(Color.YELLOW);
        yellowP.setPreferredSize(new Dimension(200, 10));

        greenP.setBackground(Color.GREEN);
        greenP.setPreferredSize(new Dimension(200, 10));

        colorGasP.add(redP);
        colorGasP.add(yellowP);
        colorGasP.add(greenP);

        rightMainPanel.add(gasTitle);
        rightMainPanel.add(colorGasP);
        rightMainPanel.add(gasText);

        // Bottom area - input and buttons
        downInnerP.setLayout(new BorderLayout());
        downInnerP.setPreferredSize(new Dimension(screenSize.width / 5, screenSize.height / 3));
        downInnerP.setBorder(new EmptyBorder(10, 10, 10, 10));

        textF.setPreferredSize(new Dimension(downInnerP.getWidth(), 30));

        addDiffP.setLayout(new BoxLayout(addDiffP, BoxLayout.X_AXIS));
        addFileP.setLayout(new BorderLayout());
        addFileP.setBorder(new EmptyBorder(10, 0, 0, 0));

        addDiffP.add(textF);
        addDiffP.add(Box.createHorizontalStrut(20));  // gap between text field and button
        addDiffP.add(button);
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cal.setF(Double.parseDouble(textF.getText()));
                updategrid(grid,false);
            }
        });


        buttonclear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cal.setF(Double.parseDouble(textF.getText()));
                grid = new double[10][20];
                updategrid(grid,true);
            }
        });

        openFileB.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                uploadFile();
            }
        });

        addFileP.add(openFileB, BorderLayout.NORTH);
        addFileP.add(buttonclear, BorderLayout.SOUTH);

        downInnerP.add(addDiffP, BorderLayout.NORTH);
        downInnerP.add(addFileP, BorderLayout.CENTER);

        pRight.add(topInnerP, BorderLayout.NORTH);
        pRight.add(rightMainPanel, BorderLayout.CENTER);
        pRight.add(downInnerP, BorderLayout.SOUTH);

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

            // สร้าง grid 2 มิติ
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

            updategrid(grid,false);

        } catch (Exception ex) {
            ex.printStackTrace();
            labelP.setText("Error reading file or parsing data.");
        }
    }
    private  void updategrid(double [][] grid,boolean clear){
        centerMainPanel.removeAll(); // ล้างของเก่า
        if (!clear){
            centerMainPanel.add(createTable(grid), BorderLayout.CENTER); // เพิ่มตารางใหม่
        }
        centerMainPanel.revalidate(); // รีเฟรช layout
        centerMainPanel.repaint();    // วาดใหม่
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
                String vomText = String.format("%.2f",vom);
                String percentUI = String.format("%.1f%%", per);
                JLabel vumPer = new JLabel(percentUI);
                JPanel cell = new JPanel();
                cell.setPreferredSize(new Dimension(30, 30));
                cell.setBorder(BorderFactory.createCompoundBorder(new LineBorder(Color.BLACK),new EmptyBorder(10,0,0,0)));

                if (per <= 0){
                    cell.setBackground(Color.red);
                }
                else if(per < 50){
                    cell.setBackground(Color.yellow);
                }
                else if(per >= 50){
                    cell.setBackground(Color.GREEN);
                }
                int finalR = r;
                int finalC = c;
                cell.add(vumPer, BorderLayout.CENTER);
                cell.addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseEntered(MouseEvent e) {
                        labelP.setText("Cell [" + finalR + "," + finalC + "] = " + perText + "Volum = " +vomText);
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

    // Main method for testing
    public static void main(String[] args) {
        new Frame_UI();
    }
}
