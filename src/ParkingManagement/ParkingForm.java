/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package ParkingManagement;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.Timer;
import javax.swing.WindowConstants;

public class ParkingForm extends javax.swing.JFrame {
    
    public ArrayList<CustomerData> customerDataList = new ArrayList<>();
    public ArrayList<CustomerData> incomeDataList = new ArrayList<>();
    HashMap<String, JButton> parkingSpots = new HashMap<>();
    Color defaultButtonColor;
    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    
    public ParkingForm() {
        initComponents();
        this.setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(245,245,245));
        
        txtParkID.setEditable(true);
        
        parkingSpots.put("1A", btn1A);
        parkingSpots.put("1B", btn1B);
        parkingSpots.put("1C", btn1C);
        parkingSpots.put("1D", btn1D);
        parkingSpots.put("1E", btn1E);
        parkingSpots.put("2A", btn2A);
        parkingSpots.put("2B", btn2B);
        parkingSpots.put("2C", btn2C);
        parkingSpots.put("2D", btn2D);
        parkingSpots.put("2E", btn2E);
        parkingSpots.put("3A", btn3A);
        parkingSpots.put("3B", btn3B);
        parkingSpots.put("3C", btn3C);
        parkingSpots.put("3D", btn3D);
        parkingSpots.put("3E", btn3E);
        
        defaultButtonColor = btn1A.getBackground();
        
        LocalDate currentDate = LocalDate.now();
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd MMMM yyyy");
        labelDate.setText("Date: " + currentDate.format(dateFormatter));
        
        Timer timer = new Timer(1000, new ActionListener(){
            public void actionPerformed(ActionEvent e){
                LocalTime currentTime = LocalTime.now();
                DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");
                labelTime.setText("Time: " + currentTime.format(timeFormatter));
            }
        });
        timer.start();

        txtTimeIn.setText(LocalDateTime.now().format(formatter));
        
        updateAvailableSpots();
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jRadioButton1 = new javax.swing.JRadioButton();
        jButton2 = new javax.swing.JButton();
        btnCheckOut = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        btn1A = new javax.swing.JButton();
        btn1B = new javax.swing.JButton();
        btn1C = new javax.swing.JButton();
        btn1D = new javax.swing.JButton();
        btn1E = new javax.swing.JButton();
        btn2A = new javax.swing.JButton();
        btn2B = new javax.swing.JButton();
        btn2C = new javax.swing.JButton();
        btn2D = new javax.swing.JButton();
        btn2E = new javax.swing.JButton();
        btn3A = new javax.swing.JButton();
        btn3B = new javax.swing.JButton();
        btn3C = new javax.swing.JButton();
        btn3D = new javax.swing.JButton();
        btn3E = new javax.swing.JButton();
        lblAvailable = new javax.swing.JLabel();
        labelTime = new javax.swing.JLabel();
        labelDate = new javax.swing.JLabel();
        txtTimeIn = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        txtPlateNumber = new javax.swing.JTextField();
        btnCheckIn = new javax.swing.JButton();
        txtParkID = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        btnBook = new javax.swing.JButton();
        btnRefresh = new javax.swing.JButton();
        jSeparator1 = new javax.swing.JSeparator();
        jLabel7 = new javax.swing.JLabel();
        txtPhoneNumber = new javax.swing.JTextField();
        jPanel3 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        btnIncome = new javax.swing.JButton();
        btnView = new javax.swing.JButton();

        jRadioButton1.setText("jRadioButton1");

        jButton2.setText("jButton2");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(255, 255, 255));

        btnCheckOut.setBackground(new java.awt.Color(255, 0, 51));
        btnCheckOut.setFont(new java.awt.Font("Calibri", 1, 14)); // NOI18N
        btnCheckOut.setForeground(new java.awt.Color(255, 255, 255));
        btnCheckOut.setText("Check Out");
        btnCheckOut.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCheckOutActionPerformed(evt);
            }
        });

        jPanel1.setBackground(new java.awt.Color(245, 245, 245));
        jPanel1.setForeground(new java.awt.Color(0, 102, 102));
        jPanel1.setToolTipText("");

        btn1A.setBackground(new java.awt.Color(0, 121, 135));
        btn1A.setFont(new java.awt.Font("Calibri", 1, 14)); // NOI18N
        btn1A.setForeground(new java.awt.Color(255, 255, 255));
        btn1A.setText("1A");
        btn1A.setActionCommand("");
        btn1A.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn1AActionPerformed(evt);
            }
        });

        btn1B.setBackground(new java.awt.Color(0, 121, 135));
        btn1B.setFont(new java.awt.Font("Calibri", 1, 14)); // NOI18N
        btn1B.setForeground(new java.awt.Color(255, 255, 255));
        btn1B.setText("1B");
        btn1B.setActionCommand("");
        btn1B.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn1BActionPerformed(evt);
            }
        });

        btn1C.setBackground(new java.awt.Color(0, 121, 135));
        btn1C.setFont(new java.awt.Font("Calibri", 1, 14)); // NOI18N
        btn1C.setForeground(new java.awt.Color(255, 255, 255));
        btn1C.setText("1C");
        btn1C.setActionCommand("");
        btn1C.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn1CActionPerformed(evt);
            }
        });

        btn1D.setBackground(new java.awt.Color(0, 121, 135));
        btn1D.setFont(new java.awt.Font("Calibri", 1, 14)); // NOI18N
        btn1D.setForeground(new java.awt.Color(255, 255, 255));
        btn1D.setText("1D");
        btn1D.setActionCommand("");
        btn1D.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn1DActionPerformed(evt);
            }
        });

        btn1E.setBackground(new java.awt.Color(0, 121, 135));
        btn1E.setFont(new java.awt.Font("Calibri", 1, 14)); // NOI18N
        btn1E.setForeground(new java.awt.Color(255, 255, 255));
        btn1E.setText("1E");
        btn1E.setActionCommand("");
        btn1E.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn1EActionPerformed(evt);
            }
        });

        btn2A.setBackground(new java.awt.Color(0, 121, 135));
        btn2A.setFont(new java.awt.Font("Calibri", 1, 14)); // NOI18N
        btn2A.setForeground(new java.awt.Color(255, 255, 255));
        btn2A.setText("2A");
        btn2A.setActionCommand("");
        btn2A.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn2AActionPerformed(evt);
            }
        });

        btn2B.setBackground(new java.awt.Color(0, 121, 135));
        btn2B.setFont(new java.awt.Font("Calibri", 1, 14)); // NOI18N
        btn2B.setForeground(new java.awt.Color(255, 255, 255));
        btn2B.setText("2B");
        btn2B.setActionCommand("");
        btn2B.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn2BActionPerformed(evt);
            }
        });

        btn2C.setBackground(new java.awt.Color(0, 121, 135));
        btn2C.setFont(new java.awt.Font("Calibri", 1, 14)); // NOI18N
        btn2C.setForeground(new java.awt.Color(255, 255, 255));
        btn2C.setText("2C");
        btn2C.setActionCommand("");
        btn2C.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn2CActionPerformed(evt);
            }
        });

        btn2D.setBackground(new java.awt.Color(0, 121, 135));
        btn2D.setFont(new java.awt.Font("Calibri", 1, 14)); // NOI18N
        btn2D.setForeground(new java.awt.Color(255, 255, 255));
        btn2D.setText("2D");
        btn2D.setActionCommand("");
        btn2D.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn2DActionPerformed(evt);
            }
        });

        btn2E.setBackground(new java.awt.Color(0, 121, 135));
        btn2E.setFont(new java.awt.Font("Calibri", 1, 14)); // NOI18N
        btn2E.setForeground(new java.awt.Color(255, 255, 255));
        btn2E.setText("2E");
        btn2E.setActionCommand("");
        btn2E.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn2EActionPerformed(evt);
            }
        });

        btn3A.setBackground(new java.awt.Color(0, 121, 135));
        btn3A.setFont(new java.awt.Font("Calibri", 1, 14)); // NOI18N
        btn3A.setForeground(new java.awt.Color(255, 255, 255));
        btn3A.setText("3A");
        btn3A.setActionCommand("");
        btn3A.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn3AActionPerformed(evt);
            }
        });

        btn3B.setBackground(new java.awt.Color(0, 121, 135));
        btn3B.setFont(new java.awt.Font("Calibri", 1, 14)); // NOI18N
        btn3B.setForeground(new java.awt.Color(255, 255, 255));
        btn3B.setText("3B");
        btn3B.setActionCommand("");
        btn3B.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn3BActionPerformed(evt);
            }
        });

        btn3C.setBackground(new java.awt.Color(0, 121, 135));
        btn3C.setFont(new java.awt.Font("Calibri", 1, 14)); // NOI18N
        btn3C.setForeground(new java.awt.Color(255, 255, 255));
        btn3C.setText("3C");
        btn3C.setActionCommand("");
        btn3C.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn3CActionPerformed(evt);
            }
        });

        btn3D.setBackground(new java.awt.Color(0, 121, 135));
        btn3D.setFont(new java.awt.Font("Calibri", 1, 14)); // NOI18N
        btn3D.setForeground(new java.awt.Color(255, 255, 255));
        btn3D.setText("3D");
        btn3D.setActionCommand("");
        btn3D.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn3DActionPerformed(evt);
            }
        });

        btn3E.setBackground(new java.awt.Color(0, 121, 135));
        btn3E.setFont(new java.awt.Font("Calibri", 1, 14)); // NOI18N
        btn3E.setForeground(new java.awt.Color(255, 255, 255));
        btn3E.setText("3E");
        btn3E.setActionCommand("");
        btn3E.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn3EActionPerformed(evt);
            }
        });

        lblAvailable.setBackground(new java.awt.Color(0, 51, 51));
        lblAvailable.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblAvailable.setForeground(new java.awt.Color(51, 51, 51));
        lblAvailable.setText("Available: ");

        labelTime.setBackground(new java.awt.Color(0, 51, 51));
        labelTime.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        labelTime.setForeground(new java.awt.Color(51, 51, 51));
        labelTime.setText("Time");

        labelDate.setBackground(new java.awt.Color(0, 51, 51));
        labelDate.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        labelDate.setForeground(new java.awt.Color(51, 51, 51));
        labelDate.setText("Date");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(lblAvailable, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(18, 18, 18)
                        .addComponent(labelDate, javax.swing.GroupLayout.PREFERRED_SIZE, 143, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(67, 67, 67)
                        .addComponent(labelTime, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btn2A, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btn3A, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btn1A, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btn2B, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btn3B, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btn1B, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(35, 35, 35)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btn2C, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btn1C, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btn3C, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(47, 47, 47)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(btn2D, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(btn1D, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(39, 39, 39)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(btn2E, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(btn1E, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(btn3D, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(39, 39, 39)
                                .addComponent(btn3E, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(42, 42, 42))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblAvailable, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(labelDate)
                    .addComponent(labelTime))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btn1D, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btn1E, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btn1C, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btn1B, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btn2D, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btn2E, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btn2C, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btn3D, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btn3E, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btn3C, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(btn1A, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btn2A, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btn3A, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(btn2B, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btn3B, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(0, 26, Short.MAX_VALUE))
        );

        txtTimeIn.setFont(new java.awt.Font("Calibri", 0, 14)); // NOI18N
        txtTimeIn.setSelectionColor(new java.awt.Color(0, 102, 0));
        txtTimeIn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTimeInActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Calibri", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(204, 0, 51));
        jLabel1.setText("Car Parking Management");

        jLabel6.setFont(new java.awt.Font("Calibri", 0, 14)); // NOI18N
        jLabel6.setText("Plate Number");

        jLabel9.setFont(new java.awt.Font("Calibri", 0, 14)); // NOI18N
        jLabel9.setText("Date/Time In");

        txtPlateNumber.setFont(new java.awt.Font("Calibri", 0, 14)); // NOI18N
        txtPlateNumber.setSelectionColor(new java.awt.Color(0, 102, 0));
        txtPlateNumber.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtPlateNumberActionPerformed(evt);
            }
        });

        btnCheckIn.setBackground(new java.awt.Color(0, 102, 204));
        btnCheckIn.setFont(new java.awt.Font("Calibri", 1, 14)); // NOI18N
        btnCheckIn.setForeground(new java.awt.Color(255, 255, 255));
        btnCheckIn.setText("Check In");
        btnCheckIn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCheckInActionPerformed(evt);
            }
        });

        txtParkID.setFont(new java.awt.Font("Calibri", 0, 14)); // NOI18N
        txtParkID.setSelectionColor(new java.awt.Color(0, 102, 0));
        txtParkID.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtParkIDActionPerformed(evt);
            }
        });

        jLabel11.setFont(new java.awt.Font("Calibri", 0, 14)); // NOI18N
        jLabel11.setText("Park ID");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 102, 102));

        btnBook.setBackground(new java.awt.Color(255, 0, 153));
        btnBook.setFont(new java.awt.Font("Calibri", 1, 14)); // NOI18N
        btnBook.setForeground(new java.awt.Color(255, 255, 255));
        btnBook.setText("Book");
        btnBook.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnBook.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBookActionPerformed(evt);
            }
        });

        btnRefresh.setBackground(new java.awt.Color(0, 153, 51));
        btnRefresh.setFont(new java.awt.Font("Calibri", 1, 14)); // NOI18N
        btnRefresh.setForeground(new java.awt.Color(255, 255, 255));
        btnRefresh.setText("Refresh");
        btnRefresh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRefreshActionPerformed(evt);
            }
        });

        jLabel7.setFont(new java.awt.Font("Calibri", 0, 14)); // NOI18N
        jLabel7.setText("Phone Number");

        txtPhoneNumber.setFont(new java.awt.Font("Calibri", 0, 14)); // NOI18N
        txtPhoneNumber.setSelectionColor(new java.awt.Color(0, 102, 0));

        jPanel3.setBackground(new java.awt.Color(240, 240, 240));

        jLabel4.setBackground(new java.awt.Color(0, 153, 51));
        jLabel4.setFont(new java.awt.Font("Calibri", 2, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 121, 135));
        jLabel4.setText("parkcars");

        btnIncome.setBackground(new java.awt.Color(240, 240, 240));
        btnIncome.setFont(new java.awt.Font("Calibri", 0, 14)); // NOI18N
        btnIncome.setForeground(new java.awt.Color(0, 0, 0));
        btnIncome.setText("Income Record");
        btnIncome.setBorder(null);
        btnIncome.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnIncomeActionPerformed(evt);
            }
        });

        btnView.setBackground(new java.awt.Color(240, 240, 240));
        btnView.setFont(new java.awt.Font("Calibri", 0, 14)); // NOI18N
        btnView.setForeground(new java.awt.Color(0, 0, 0));
        btnView.setText("Customer Record");
        btnView.setBorder(null);
        btnView.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnView.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnViewActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4)
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(btnView, javax.swing.GroupLayout.DEFAULT_SIZE, 165, Short.MAX_VALUE)
                        .addComponent(btnIncome, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap(35, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(70, 70, 70)
                .addComponent(btnView, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnIncome, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(328, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addComponent(jLabel2))
                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 41, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(209, 209, 209)
                        .addComponent(jLabel1))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 590, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnCheckIn, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnCheckOut, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(181, 181, 181)
                        .addComponent(btnRefresh, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(298, 298, 298)
                        .addComponent(btnBook, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                            .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(24, 24, 24)
                            .addComponent(txtTimeIn, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(22, 22, 22)
                            .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtParkID, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                            .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(txtPlateNumber, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(18, 18, 18)
                            .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(txtPhoneNumber, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(29, 29, 29))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(txtPlateNumber, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel6, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtPhoneNumber, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtParkID, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(22, 22, 22))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(txtTimeIn, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(btnCheckOut, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnCheckIn, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(btnBook, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnRefresh, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(28, 28, 28)
                        .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn1AActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn1AActionPerformed
        String parkId = "1A";
        customerInfo(parkId);
    }//GEN-LAST:event_btn1AActionPerformed

    private void btn1BActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn1BActionPerformed
        String parkId = "1B";
        customerInfo(parkId);
    }//GEN-LAST:event_btn1BActionPerformed

    private void btn1CActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn1CActionPerformed
        String parkId = "1C";
        customerInfo(parkId);
    }//GEN-LAST:event_btn1CActionPerformed

    private void btn1DActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn1DActionPerformed
        String parkId = "1D";
        customerInfo(parkId);
    }//GEN-LAST:event_btn1DActionPerformed

    private void btn1EActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn1EActionPerformed
        String parkId = "1E";
        customerInfo(parkId);
    }//GEN-LAST:event_btn1EActionPerformed

    private void btn2AActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn2AActionPerformed
        String parkId = "2A";
        customerInfo(parkId);
    }//GEN-LAST:event_btn2AActionPerformed

    private void btn2BActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn2BActionPerformed
        String parkId = "2B";
        customerInfo(parkId);
    }//GEN-LAST:event_btn2BActionPerformed

    private void btn2CActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn2CActionPerformed
        String parkId = "2C";
        customerInfo(parkId);
    }//GEN-LAST:event_btn2CActionPerformed

    private void btn2DActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn2DActionPerformed
        String parkId = "2D";
        customerInfo(parkId);
    }//GEN-LAST:event_btn2DActionPerformed

    private void btn2EActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn2EActionPerformed
        String parkId = "2E";
        customerInfo(parkId);
    }//GEN-LAST:event_btn2EActionPerformed

    private void btn3AActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn3AActionPerformed
        String parkId = "3A";
        customerInfo(parkId);
    }//GEN-LAST:event_btn3AActionPerformed

    private void btn3BActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn3BActionPerformed
        String parkId = "3B";
        customerInfo(parkId);
    }//GEN-LAST:event_btn3BActionPerformed

    private void btn3CActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn3CActionPerformed
        String parkId = "3C";
        customerInfo(parkId);
    }//GEN-LAST:event_btn3CActionPerformed

    private void btn3DActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn3DActionPerformed
        String parkId = "3D";
        customerInfo(parkId);
    }//GEN-LAST:event_btn3DActionPerformed

    private void btn3EActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn3EActionPerformed
        String parkId = "3E";
        customerInfo(parkId);
    }//GEN-LAST:event_btn3EActionPerformed

    private void clearInputFields() {
        txtPlateNumber.setText("");
        txtPhoneNumber.setText("");
        txtTimeIn.setText("");
        txtParkID.setText("");
    }

    private void customerInfo(String parkId) {
        txtParkID.setText(parkId);
        for (CustomerData data : customerDataList) {
            if (data.getParkId().equals(parkId)) {
                txtPlateNumber.setText(data.plate);
                txtPhoneNumber.setText(data.phone);
                try {
                    DateTimeFormatter inputFormat = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
                    DateTimeFormatter outputFormat = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
                    LocalDateTime parsedTime = LocalDateTime.parse(data.timeIn, inputFormat);
                    txtTimeIn.setText(parsedTime.format(outputFormat));
                } catch (Exception e) {
                    txtTimeIn.setText(data.timeIn);
                }
                return;
            }
        }

        txtTimeIn.setText(LocalDateTime.now().format(formatter));
    }
    
    public void updateAvailableSpots() {
        int availableCount = 0;
        for (JButton spot : parkingSpots.values()) {
            if (spot.getBackground().equals(defaultButtonColor)) {
                availableCount++;
            }
        }
        lblAvailable.setText("Available: " + availableCount);
    }
    
    private boolean isValidParkId(String parkId) {
        return parkingSpots.containsKey(parkId);
    }
    
    public void removeCustomer(CustomerData customer) {
        for (int i = 0; i < customerDataList.size(); i++) {
            if (customerDataList.get(i).getParkId().equals(customer.getParkId())) {
                customerDataList.remove(i);
                break;
            }
        }
    }

    public void resetSpotColor(String parkId) {
        JButton spotBtn = parkingSpots.get(parkId);
        if (spotBtn != null) {
            spotBtn.setBackground(defaultButtonColor);
        }
    } 
    
    private boolean isPlateBookedToday(String plate, String todayDate) {
        for (CustomerData data : customerDataList) {
            String dataDate = data.getTimeIn().substring(0, 10); // Extract date portion
            if (data.getPlateNumber().equalsIgnoreCase(plate) && dataDate.equals(todayDate)) {
                return true;
            }
        }
        return false;
    }
    
    private void btnCheckInActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCheckInActionPerformed
        String plate = txtPlateNumber.getText().trim();
        String phone = txtPhoneNumber.getText().trim();
        String parkId = txtParkID.getText().trim();
        String timeInInput = txtTimeIn.getText().trim();
        long payment = 0;

        if (plate.isEmpty() || phone.isEmpty() || parkId.isEmpty() || timeInInput.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please fill all the fields.");
            return;
        }

        if (!isValidParkId(parkId)) {
            JOptionPane.showMessageDialog(null, "Invalid parking spot ID.");
            return;
        }

        LocalDateTime timeIn;
        try {
            timeIn = LocalDateTime.parse(timeInInput, formatter);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Invalid Date/Time format.");
            return;
        }

        String dateOnly = timeIn.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));

        for (CustomerData data : customerDataList) {
            boolean sameDate = data.getTimeIn().startsWith(dateOnly);
            boolean samePlate = data.getPlateNumber().equalsIgnoreCase(plate);
            boolean sameSpot = data.getParkId().equalsIgnoreCase(parkId);
            String status = data.getStatus();

            if (sameDate && samePlate && !sameSpot) {
                JOptionPane.showMessageDialog(null, "This plate is already booked or parked on another spot today!");
                return;
            }

            if (sameDate && sameSpot && !samePlate) {
                JOptionPane.showMessageDialog(null, "That parking spot is already used on this date!");
                return;
            }

            if (sameDate && samePlate && status.equalsIgnoreCase("Checked-In")) {
                JOptionPane.showMessageDialog(null, "This plate number already checked-in today!");
                return;
            }
        }

        boolean foundBooking = false;
        for (CustomerData data : customerDataList) {
            if (data.getStatus().equals("Booked") &&
            data.getPlateNumber().equalsIgnoreCase(plate) &&
            data.getParkId().equalsIgnoreCase(parkId) &&
            data.getTimeIn().startsWith(dateOnly)) {
                CustomerData checkedInCustomer = new CustomerData(
                    data.getPlateNumber(),
                    data.getPhoneNumber(),
                    data.getTimeIn(),
                    data.getParkId(),
                    "Checked-In",
                    0,
                    ""
                );
                customerDataList.add(checkedInCustomer);
                customerDataList.remove(data);

                foundBooking = true;
                break;
            }
        }

        if (!foundBooking) {
            CustomerData newCustomer = new CustomerData(plate, phone, timeIn.format(formatter), parkId, "Checked-In", payment, "");
            customerDataList.add(newCustomer);
        }

        JButton spotBtn = parkingSpots.get(parkId);
        if (spotBtn != null) spotBtn.setBackground(Color.RED);

        JOptionPane.showMessageDialog(null, "Checked in successfully!");
        clearInputFields();
        updateAvailableSpots();

    }//GEN-LAST:event_btnCheckInActionPerformed

    private void btnCheckOutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCheckOutActionPerformed
        String parkId = txtParkID.getText().trim();
        JButton spotBtn = parkingSpots.get(parkId);
        if (spotBtn == null) {
            JOptionPane.showMessageDialog(null, "❌ Invalid parking spot ID.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        CustomerData found = null;
        for (CustomerData data : customerDataList) {
            if (data.getParkId().equalsIgnoreCase(parkId) && "Checked-In".equalsIgnoreCase(data.getStatus())) {
                found = data;
                break;
            }
        }

        if (found == null) {
            JOptionPane.showMessageDialog(null, "❌ No Checked-In customer found for this spot!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        Checkout checkOutForm = new Checkout(found, this);
        checkOutForm.setVisible(true); 
    }//GEN-LAST:event_btnCheckOutActionPerformed

    private void txtTimeInActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTimeInActionPerformed
        txtTimeIn.setText(LocalDateTime.now().format(formatter));
    }//GEN-LAST:event_txtTimeInActionPerformed

    private void txtParkIDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtParkIDActionPerformed

    }//GEN-LAST:event_txtParkIDActionPerformed

    private void btnBookActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBookActionPerformed
        String plate = txtPlateNumber.getText().trim();
        String phone = txtPhoneNumber.getText().trim();
        String parkId = txtParkID.getText().trim();
        String dateText = txtTimeIn.getText().trim();
        long payment = 5000;

        if (plate.isEmpty() || phone.isEmpty() || parkId.isEmpty() || dateText.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please fill in all fields.");
            return;
        }
        
        if (!isValidParkId(parkId)) {
            JOptionPane.showMessageDialog(null, "Invalid parking spot ID.");
            return;
        }

        String dateOnly = dateText.substring(0, 10);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate bookingDate = LocalDate.parse(dateOnly, formatter);
        LocalDate exceptToday = LocalDate.now();

        if (bookingDate.equals(exceptToday)) {
            JOptionPane.showMessageDialog(null, "Cannot book for today.");
            return;
        }

        if (bookingDate.isBefore(exceptToday)) {
            JOptionPane.showMessageDialog(null, "Cannot book for past dates.");
            return;
        }

        for (CustomerData data : customerDataList) {
            if (data.getPlateNumber().equalsIgnoreCase(plate) && data.getTimeIn().startsWith(dateOnly)) {
                JOptionPane.showMessageDialog(null, "This plate number already exists!");
                return;
            }
            if (data.getParkId().equalsIgnoreCase(parkId) && data.getTimeIn().startsWith(dateOnly)) {
                JOptionPane.showMessageDialog(null, "That parking spot is occupied!");
                return;
            }
        }

        String timeIn = dateText;
        CustomerData newBooking = new CustomerData(plate, phone, timeIn, parkId, "Booked", payment, "");
        customerDataList.add(newBooking);
        incomeDataList.add(newBooking);

        JOptionPane.showMessageDialog(null, "Booking Successful for " + bookingDate.toString());
        clearInputFields();
        updateAvailableSpots();
    }//GEN-LAST:event_btnBookActionPerformed

    private void btnRefreshActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshActionPerformed
        clearInputFields();
        txtTimeIn.setText(LocalDateTime.now().format(formatter));
        updateAvailableSpots();
    }//GEN-LAST:event_btnRefreshActionPerformed

    private void btnViewActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnViewActionPerformed
        ViewRecord viewRecord = new ViewRecord(this, customerDataList);
        viewRecord.setVisible(true);
    }//GEN-LAST:event_btnViewActionPerformed

    private void txtPlateNumberActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPlateNumberActionPerformed

    }//GEN-LAST:event_txtPlateNumberActionPerformed

    private void btnIncomeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIncomeActionPerformed
        Income incomeForm = new Income(this, incomeDataList);
        incomeForm.setVisible(true);
    }//GEN-LAST:event_btnIncomeActionPerformed

    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(ParkingForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ParkingForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ParkingForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ParkingForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ParkingForm().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn1A;
    private javax.swing.JButton btn1B;
    private javax.swing.JButton btn1C;
    private javax.swing.JButton btn1D;
    private javax.swing.JButton btn1E;
    private javax.swing.JButton btn2A;
    private javax.swing.JButton btn2B;
    private javax.swing.JButton btn2C;
    private javax.swing.JButton btn2D;
    private javax.swing.JButton btn2E;
    private javax.swing.JButton btn3A;
    private javax.swing.JButton btn3B;
    private javax.swing.JButton btn3C;
    private javax.swing.JButton btn3D;
    private javax.swing.JButton btn3E;
    private javax.swing.JButton btnBook;
    private javax.swing.JButton btnCheckIn;
    private javax.swing.JButton btnCheckOut;
    private javax.swing.JButton btnIncome;
    private javax.swing.JButton btnRefresh;
    private javax.swing.JButton btnView;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JRadioButton jRadioButton1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JLabel labelDate;
    private javax.swing.JLabel labelTime;
    private javax.swing.JLabel lblAvailable;
    private javax.swing.JTextField txtParkID;
    private javax.swing.JTextField txtPhoneNumber;
    private javax.swing.JTextField txtPlateNumber;
    private javax.swing.JTextField txtTimeIn;
    // End of variables declaration//GEN-END:variables

    
}
