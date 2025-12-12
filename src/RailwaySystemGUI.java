import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.*;
import java.io.FileWriter;
import java.util.*;



public class RailwaySystemGUI extends JFrame {

    // ================= PASSENGER CLASS =================
    static class Passenger {
        String name, gender, trainClass, pnr;
        int age, seats;
        double fare;

        Passenger(String name, int age, String gender, int seats, String trainClass, double fare, String pnr) {
            this.name = name;
            this.age = age;
            this.gender = gender;
            this.seats = seats;
            this.trainClass = trainClass;
            this.fare = fare;
            this.pnr = pnr;
        }
    }

    // ================= TRAIN CLASS =================
    static class Train {
        int trainNo;
        String trainName;
        String from;
        String to;
        String time;

        double fareGeneral, fareSleeper, fareAC;
        int totalSeats;
        int bookedSeats = 0;

        List<Passenger> passengers = new ArrayList<>();

        Train(int no, String name, String from, String to, String time, double baseFare, int seats) {
            this.trainNo = no;
            this.trainName = name;
            this.from = from;
            this.to = to;
            this.time = time;

            this.fareGeneral = baseFare;
            this.fareSleeper = baseFare * 1.5;
            this.fareAC = baseFare * 2.0;

            this.totalSeats = seats;
        }

        int availableSeats() {
            return totalSeats - bookedSeats;
        }
    }

    // DB
    Map<Integer, Train> trainDB = new HashMap<>();

    public RailwaySystemGUI() {
        setTitle("Railway Reservation System");
        setSize(900, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initializeTrains();
        buildUI();
    }

    // ================ PNR GENERATOR =====================
    String generatePNR(int trainNo) {
        return "PNR" + trainNo + (System.currentTimeMillis() % 1000000);
    }

    // ================ TXT TICKET GENERATOR ===============
    void generateTicketTXT(Train t, Passenger p) {
        try {
            String fileName = p.pnr + "_ticket.txt";
            FileWriter fw = new FileWriter(fileName);

            fw.write("----- TRAIN TICKET -----\n");
            fw.write("PNR: " + p.pnr + "\n");
            fw.write("Passenger: " + p.name + " (" + p.age + ", " + p.gender + ")\n\n");

            fw.write("Train: " + t.trainName + " (" + t.trainNo + ")\n");
            fw.write("Route: " + t.from + " -> " + t.to + "\n");
            fw.write("Time: " + t.time + "\n\n");

            fw.write("Class: " + p.trainClass + "\n");
            fw.write("Seats: " + p.seats + "\n");
            fw.write("Fare per Seat: ₹" + p.fare + "\n");
            fw.write("Total Fare: ₹" + (p.seats * p.fare) + "\n");

            fw.close();

            JOptionPane.showMessageDialog(this, "Ticket saved as " + fileName);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error saving ticket!");
        }
    }

    // ================ TRAIN DATA ========================
    void initializeTrains() {
        // ===== Tamil Nadu (1–25) =====
trainDB.put(1, new Train(1, "Chennai Express", "Chennai", "Coimbatore", "06:00 AM", 505, 75));
trainDB.put(2, new Train(2, "Kaveri Superfast", "Chennai", "Trichy", "07:10 AM", 335, 55));
trainDB.put(3, new Train(3, "Vaigai Express", "Madurai", "Chennai", "01:10 PM", 495, 70));
trainDB.put(4, new Train(4, "Pallavan Express", "Chennai", "Karaikudi", "03:45 PM", 420, 65));
trainDB.put(5, new Train(5, "Nilgiri Express", "Chennai", "Mettupalayam", "09:00 PM", 535, 80));
trainDB.put(6, new Train(6, "Pearl City Express", "Chennai", "Tuticorin", "07:30 PM", 600, 90));
trainDB.put(7, new Train(7, "Brindavan Express", "Bangalore", "Chennai", "06:00 AM", 360, 55));
trainDB.put(8, new Train(8, "Rockfort Express", "Chennai", "Trichy", "10:30 PM", 335, 60));
trainDB.put(9, new Train(9, "Ananthapuri Express", "Chennai", "Trivandrum", "04:00 PM", 925, 140));
trainDB.put(10, new Train(10, "West Coast Express", "Chennai", "Mangalore", "11:30 AM", 900, 135));
trainDB.put(11, new Train(11, "Tirunelveli Express", "Chennai", "Tirunelveli", "08:30 PM", 650, 95));
trainDB.put(12, new Train(12, "Kanyakumari Express", "Chennai", "Kanyakumari", "05:10 PM", 740, 110));
trainDB.put(13, new Train(13, "Coimbatore Intercity", "Coimbatore", "Chennai", "05:15 AM", 505, 75));
trainDB.put(14, new Train(14, "Madurai Intercity", "Madurai", "Chennai", "07:00 AM", 495, 72));
trainDB.put(15, new Train(15, "Chendur Express", "Chennai", "Tiruchendur", "04:00 PM", 760, 115));
trainDB.put(16, new Train(16, "Mannai Express", "Chennai", "Mannargudi", "10:20 PM", 380, 60));
trainDB.put(17, new Train(17, "Tuticorin Intercity", "Madurai", "Tuticorin", "06:00 AM", 150, 30));
trainDB.put(18, new Train(18, "Rameswaram Express", "Chennai", "Rameswaram", "07:15 PM", 680, 105));
trainDB.put(19, new Train(19, "Sethu Express", "Madurai", "Rameswaram", "11:00 PM", 170, 35));
trainDB.put(20, new Train(20, "Thanjavur Express", "Chennai", "Thanjavur", "09:00 PM", 360, 65));
trainDB.put(21, new Train(21, "Tiruvannamalai Express", "Chennai", "Tiruvannamalai", "05:45 AM", 200, 40));
trainDB.put(22, new Train(22, "Erode Passenger", "Erode", "Coimbatore", "06:30 AM", 100, 25));
trainDB.put(23, new Train(23, "Salem Express", "Chennai", "Salem", "08:00 PM", 340, 60));
trainDB.put(24, new Train(24, "Trichy Intercity", "Chennai", "Trichy", "03:00 PM", 335, 55));
trainDB.put(25, new Train(25, "Velankanni Express", "Chennai", "Velankanni", "10:00 PM", 360, 65));

// ===== Andhra Pradesh (26–50) =====
trainDB.put(26, new Train(26, "Godavari Express", "Visakhapatnam", "Hyderabad", "05:00 PM", 710, 105));
trainDB.put(27, new Train(27, "Vijayawada Express", "Chennai", "Vijayawada", "07:30 AM", 450, 70));
trainDB.put(28, new Train(28, "Seshadri Express", "Visakhapatnam", "Bangalore", "05:30 PM", 1020, 150));
trainDB.put(29, new Train(29, "Tirupati Express", "Hyderabad", "Tirupati", "08:00 PM", 580, 90));
trainDB.put(30, new Train(30, "Narsapur Express", "Hyderabad", "Narsapur", "06:00 PM", 460, 75));
trainDB.put(31, new Train(31, "Vizianagaram Passenger", "Vizianagaram", "Visakhapatnam", "04:30 PM", 65, 20));
trainDB.put(32, new Train(32, "Rayalaseema Express", "Nandyal", "Tirupati", "06:00 AM", 360, 60));
trainDB.put(33, new Train(33, "Guntur Intercity", "Guntur", "Visakhapatnam", "05:00 AM", 370, 65));
trainDB.put(34, new Train(34, "Amaravati Express", "Vijayawada", "Hubli", "06:00 PM", 680, 95));
trainDB.put(35, new Train(35, "Kakinada Express", "Kakinada", "Bangalore", "09:00 PM", 950, 145));
trainDB.put(36, new Train(36, "Nellore Passenger", "Chennai", "Nellore", "06:15 AM", 180, 35));
trainDB.put(37, new Train(37, "Tuni Passenger", "Tuni", "Visakhapatnam", "03:00 PM", 110, 25));
trainDB.put(38, new Train(38, "Renigunta Express", "Vijayawada", "Renigunta", "11:00 AM", 430, 70));
trainDB.put(39, new Train(39, "Kurnool Express", "Hyderabad", "Kurnool", "08:00 AM", 220, 40));
trainDB.put(40, new Train(40, "Srikakulam Express", "Srikakulam", "Visakhapatnam", "10:00 AM", 120, 30));
trainDB.put(41, new Train(41, "Kadapa Express", "Kadapa", "Chennai", "05:00 PM", 420, 70));
trainDB.put(42, new Train(42, "Kolluru Passenger", "Kolluru", "Vijayawada", "02:00 PM", 90, 20));
trainDB.put(43, new Train(43, "Ongole Intercity", "Chennai", "Ongole", "07:30 AM", 290, 50));
trainDB.put(44, new Train(44, "Machilipatnam Express", "Machilipatnam", "Vijayawada", "04:00 PM", 80, 20));
trainDB.put(45, new Train(45, "Rajahmundry Express", "Hyderabad", "Rajahmundry", "10:00 PM", 450, 75));
trainDB.put(46, new Train(46, "Vishaka Intercity", "Visakhapatnam", "Vijayawada", "08:00 AM", 370, 65));
trainDB.put(47, new Train(47, "Sullurpet Passenger", "Sullurpet", "Chennai", "01:00 PM", 90, 20));
//trainDB.put(48, new Train(48, new Train(48, "Polavaram Express", "Rajahmundry", "Eluru", "09:00 AM", 110, 22)));
trainDB.put(49, new Train(49, "Samalkot Express", "Samalkot", "Visakhapatnam", "02:30 PM", 150, 30));
trainDB.put(50, new Train(50, "Bhimavaram Express", "Bhimavaram", "Vijayawada", "06:00 PM", 110, 25));

// ===== Karnataka (51–75) =====
trainDB.put(51, new Train(51, "Bangalore Express", "Bangalore", "Chennai", "06:30 AM", 360, 60));
trainDB.put(52, new Train(52, "Mysore Express", "Bangalore", "Mysore", "07:00 AM", 145, 30));
trainDB.put(53, new Train(53, "Hampi Express", "Bangalore", "Hospet", "10:00 PM", 530, 90));
trainDB.put(54, new Train(54, "Karwar Express", "Bangalore", "Karwar", "07:00 PM", 610, 100));
trainDB.put(55, new Train(55, "Udupi Express", "Bangalore", "Udupi", "05:00 PM", 400, 70));
trainDB.put(56, new Train(56, "Hubli Intercity", "Hubli", "Bangalore", "06:00 AM", 480, 80));
trainDB.put(57, new Train(57, "Belagavi Express", "Bangalore", "Belagavi", "09:00 PM", 510, 85));
trainDB.put(58, new Train(58, "Shimoga Express", "Bangalore", "Shimoga", "11:00 AM", 300, 55));
trainDB.put(59, new Train(59, "Dharwad Passenger", "Dharwad", "Hubli", "05:00 PM", 30, 15));
trainDB.put(60, new Train(60, "Mangalore Mail", "Mangalore", "Bangalore", "11:00 PM", 360, 70));
trainDB.put(61, new Train(61, "Vijayapura Express", "Bangalore", "Vijayapura", "08:00 PM", 530, 95));
trainDB.put(62, new Train(62, "Raichur Express", "Raichur", "Bangalore", "06:00 PM", 410, 75));
trainDB.put(63, new Train(63, "Kolar Passenger", "Kolar", "Bangalore", "04:00 PM", 70, 18));
trainDB.put(64, new Train(64, "Chikmagalur Express", "Bangalore", "Chikmagalur", "09:00 AM", 260, 50));
trainDB.put(65, new Train(65, "Hassan Express", "Bangalore", "Hassan", "07:00 AM", 190, 40));
trainDB.put(66, new Train(66, "Tumkur Passenger", "Tumkur", "Bangalore", "02:00 PM", 70, 20));
trainDB.put(67, new Train(67, "Bijapur Passenger", "Bijapur", "Solapur", "05:00 PM", 110, 25));
trainDB.put(68, new Train(68, "Gadag Express", "Bangalore", "Gadag", "10:00 PM", 470, 85));
trainDB.put(69, new Train(69, "Bagalkot Express", "Bangalore", "Bagalkot", "07:00 PM", 510, 90));
trainDB.put(70, new Train(70, "Koppal Passenger", "Koppal", "Hospet", "12:00 PM", 65, 18));
trainDB.put(71, new Train(71, "Bhatkal Express", "Mangalore", "Bhatkal", "09:00 AM", 150, 28));
trainDB.put(72, new Train(72, "Shivamogga Intercity", "Shivamogga", "Bangalore", "06:00 AM", 300, 55));
trainDB.put(73, new Train(73, "Sakleshpur Passenger", "Sakleshpur", "Hassan", "04:00 PM", 60, 20));
trainDB.put(74, new Train(74, "Navarang Express", "Bangalore", "Hubli", "07:00 AM", 480, 80));
trainDB.put(75, new Train(75, "Mandya Passenger", "Mandya", "Mysore", "02:00 PM", 45, 15));

// ===== Kerala (76–100) =====
trainDB.put(76, new Train(76, "Kerala Express", "Trivandrum", "New Delhi", "11:15 AM", 3030, 280));
trainDB.put(77, new Train(77, "Malabar Express", "Mangalore", "Trivandrum", "06:00 PM", 650, 110));
trainDB.put(78, new Train(78, "Ernakulam Express", "Ernakulam", "Chennai", "05:00 PM", 690, 115));
trainDB.put(79, new Train(79, "Guruvayur Express", "Guruvayur", "Chennai", "08:00 AM", 680, 110));
trainDB.put(80, new Train(80, "Kollam Express", "Kollam", "Chennai", "03:00 PM", 780, 120));
trainDB.put(81, new Train(81, "Kozhikode Intercity", "Kozhikode", "Kannur", "09:00 AM", 90, 25));
trainDB.put(82, new Train(82, "Trivandrum Intercity", "Ernakulam", "Trivandrum", "02:00 PM", 220, 45));
trainDB.put(83, new Train(83, "Alappuzha Express", "Alappuzha", "Chennai", "07:15 PM", 730, 115));
trainDB.put(84, new Train(84, "Shoranur Passenger", "Shoranur", "Palakkad", "10:00 AM", 55, 15));
trainDB.put(85, new Train(85, "Kasaragod Express", "Kasaragod", "Ernakulam", "04:00 PM", 350, 60));
trainDB.put(86, new Train(86, "Wayanad Express", "Calicut", "Mysore", "08:00 PM", 220, 45));
trainDB.put(87, new Train(87, "Punalur Passenger", "Punalur", "Kollam", "01:00 PM", 45, 15));
trainDB.put(88, new Train(88, "Thrissur Express", "Thrissur", "Ernakulam", "09:30 AM", 80, 20));
trainDB.put(89, new Train(89, "Munnar Express", "Ernakulam", "Munnar", "06:00 AM", 130, 35));
trainDB.put(90, new Train(90, "Pathanamthitta Express", "Pathanamthitta", "Kottayam", "08:00 AM", 80, 20));
trainDB.put(91, new Train(91, "Kottayam Express", "Kottayam", "Ernakulam", "06:30 PM", 65, 18));
trainDB.put(92, new Train(92, "Varkala Passenger", "Varkala", "Trivandrum", "07:30 AM", 55, 15));
trainDB.put(93, new Train(93, "Payyanur Passenger", "Payyanur", "Kannur", "05:00 PM", 45, 12));
trainDB.put(94, new Train(94, "Malappuram Express", "Malappuram", "Calicut", "03:00 PM", 50, 15));
trainDB.put(95, new Train(95, "Idukki Express", "Ernakulam", "Idukki", "04:00 PM", 120, 30));
trainDB.put(96, new Train(96, "Kanhangad Express", "Kanhangad", "Mangalore", "12:00 PM", 80, 20));
trainDB.put(97, new Train(97, "Aluva Passenger", "Aluva", "Thrissur", "09:00 AM", 60, 18));
trainDB.put(98, new Train(98, "Trichur Passenger", "Trichur", "Palakkad", "05:00 PM", 70, 20));
trainDB.put(99, new Train(99, "Haripad Express", "Haripad", "Ernakulam", "01:00 PM", 100, 25));
trainDB.put(100, new Train(100, "Kottarakkara Passenger", "Kottarakkara", "Kollam", "10:00 AM", 40, 12));

        // ... (keep all your train initializations)
    }

    // ================= MAIN UI TABS ======================
    void buildUI() {
        JTabbedPane tabs = new JTabbedPane();

        tabs.addTab("Train Schedule", schedulePanel());
        tabs.addTab("Seat Availability", seatPanel());
        tabs.addTab("Fare Enquiry", farePanel());
        tabs.addTab("Trains Between Stations", betweenPanel());
        tabs.addTab("Book Ticket", bookingPanel());
        tabs.addTab("Cancel Ticket", cancelPanel());
        tabs.addTab("Passenger List", passengerListPanel());

        add(tabs);
    }

    // ================ SCHEDULE PANEL ====================
    JPanel schedulePanel() {
        JPanel p = new JPanel(new BorderLayout());
        String[] cols = {"Train No", "Name", "From", "To", "Time"};
        DefaultTableModel m = new DefaultTableModel(cols, 0);

        for (Train t : trainDB.values()) {
            m.addRow(new Object[]{t.trainNo, t.trainName, t.from, t.to, t.time});
        }

        JTable table = new JTable(m);
        p.add(new JScrollPane(table), BorderLayout.CENTER);
        return p;
    }

    // ================ SEAT PANEL ==================
    JPanel seatPanel() {
        JPanel p = new JPanel(new GridLayout(3, 2));

        JTextField t1 = new JTextField();
        JLabel result = new JLabel("");

        JButton btn = new JButton("Check");
        btn.addActionListener(e -> {
            try {
                int tn = Integer.parseInt(t1.getText());
                if (trainDB.containsKey(tn)) {
                    result.setText("Available Seats: " + trainDB.get(tn).availableSeats());
                } else result.setText("Train Not Found!");
            } catch (Exception ex) {
                result.setText("Invalid Input!");
            }
        });

        p.add(new JLabel("Train No:")); p.add(t1);
        p.add(btn); p.add(result);
        return p;
    }

    // ================ FARE PANEL ==================
    JPanel farePanel() {
        JPanel p = new JPanel(new GridLayout(4, 2));

        JTextField t1 = new JTextField();
        JLabel result = new JLabel("");

        JButton btn = new JButton("Get Fare");
        btn.addActionListener(e -> {
            try {
                int tn = Integer.parseInt(t1.getText());
                if (trainDB.containsKey(tn)) {
                    Train t = trainDB.get(tn);
                    result.setText("<html>General: ₹" + t.fareGeneral +
                            "<br>Sleeper: ₹" + t.fareSleeper +
                            "<br>AC: ₹" + t.fareAC + "</html>");
                } else result.setText("Train Not Found!");
            } catch (Exception ex) {
                result.setText("Invalid Input!");
            }
        });

        p.add(new JLabel("Train No:")); p.add(t1);
        p.add(btn); p.add(result);
        return p;
    }

    // ================ TRAINS BETWEEN PANEL ==================
    JPanel betweenPanel() {
        JPanel p = new JPanel(new GridLayout(4, 2));

        JTextField s = new JTextField();
        JTextField d = new JTextField();
        JLabel res = new JLabel("");

        JButton btn = new JButton("Search");
        btn.addActionListener(e -> {
            String src = s.getText().trim();
            String dest = d.getText().trim();

            StringBuilder sb = new StringBuilder("<html>");
            for (Train t : trainDB.values()) {
                if (t.from.equalsIgnoreCase(src) && t.to.equalsIgnoreCase(dest))
                    sb.append(t.trainNo).append(" - ").append(t.trainName)
                            .append(" (").append(t.time).append(")<br>");
            }
            sb.append("</html>");
            res.setText(sb.toString());
        });

        p.add(new JLabel("Source:")); p.add(s);
        p.add(new JLabel("Destination:")); p.add(d);
        p.add(btn); p.add(res);
        return p;
    }

    // ================ BOOKING PANEL ==================
    JPanel bookingPanel() {
        JPanel p = new JPanel(new GridLayout(8, 2, 5, 5));

        JTextField trainF = new JTextField();
        JTextField seatF = new JTextField();
        JTextField nameF = new JTextField();
        JTextField ageF = new JTextField();

        JComboBox<String> genderBox = new JComboBox<>(new String[]{"Male", "Female", "Other"});
        JComboBox<String> classBox = new JComboBox<>(new String[]{"General", "Sleeper", "AC"});

        JLabel result = new JLabel("");

        JButton btn = new JButton("Book Ticket");

        btn.addActionListener(e -> {
            try {
                int tn = Integer.parseInt(trainF.getText());
                int seats = Integer.parseInt(seatF.getText());
                String name = nameF.getText();
                int age = Integer.parseInt(ageF.getText());
                String gender = genderBox.getSelectedItem().toString();
                String cls = classBox.getSelectedItem().toString();

                if (!trainDB.containsKey(tn)) {
                    result.setText("Train Not Found!");
                    return;
                }

                Train t = trainDB.get(tn);

                if (seats > t.availableSeats()) {
                    result.setText("Only " + t.availableSeats() + " seats available!");
                    return;
                }

                double fare = 0;
                switch (cls) {
                    case "General": fare = t.fareGeneral; break;
                    case "Sleeper": fare = t.fareSleeper; break;
                    case "AC": fare = t.fareAC; break;
                }

                String pnr = generatePNR(tn);
                Passenger psg = new Passenger(name, age, gender, seats, cls, fare, pnr);

                t.passengers.add(psg);
                t.bookedSeats += seats;

                generateTicketTXT(t, psg);

                JOptionPane.showMessageDialog(this,
                        "Booking Successful!\nPNR: " + pnr);

                result.setText("PNR: " + pnr);

            } catch (Exception ex) {
                result.setText("Invalid Input!");
            }
        });

        p.add(new JLabel("Train No:")); p.add(trainF);
        p.add(new JLabel("Seats:")); p.add(seatF);
        p.add(new JLabel("Name:")); p.add(nameF);
        p.add(new JLabel("Age:")); p.add(ageF);
        p.add(new JLabel("Gender:")); p.add(genderBox);
        p.add(new JLabel("Class:")); p.add(classBox);

        p.add(btn); p.add(result);

        return p;
    }

    // ================ CANCELLATION PANEL ==================
    JPanel cancelPanel() {
        JPanel p = new JPanel(new GridLayout(3, 2));

        JTextField pnrF = new JTextField();
        JLabel result = new JLabel("");

        JButton btn = new JButton("Cancel Ticket");

        btn.addActionListener(e -> {
            String pnr = pnrF.getText().trim();
            boolean found = false;

            for (Train t : trainDB.values()) {
                Iterator<Passenger> it = t.passengers.iterator();

                while (it.hasNext()) {
                    Passenger psg = it.next();

                    if (psg.pnr.equals(pnr)) {
                        found = true;

                        t.bookedSeats -= psg.seats;
                        it.remove();

                        result.setText("Ticket Cancelled. Refund: ₹" + (psg.seats * psg.fare));
                        return;
                    }
                }
            }

            if (!found) result.setText("Invalid PNR!");
        });

        p.add(new JLabel("Enter PNR:")); p.add(pnrF);
        p.add(btn); p.add(result);

        return p;
    }

    // ================ PASSENGER LIST PANEL ==================
    JPanel passengerListPanel() {
        JPanel p = new JPanel(new BorderLayout());

        JPanel top = new JPanel(new GridLayout(1, 2));
        JTextField trainF = new JTextField();
        JButton btn = new JButton("Load");

        top.add(new JLabel("Train No:"));
        top.add(trainF);

        String[] cols = {"PNR", "Name", "Age", "Gender", "Seats", "Class"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = new JTable(model);

        btn.addActionListener(e -> {
            model.setRowCount(0);
            try {
                int tn = Integer.parseInt(trainF.getText());

                if (!trainDB.containsKey(tn)) {
                    JOptionPane.showMessageDialog(this, "Train Not Found!");
                    return;
                }

                Train t = trainDB.get(tn);

                for (Passenger psg : t.passengers) {
                    model.addRow(new Object[]{
                            psg.pnr, psg.name, psg.age, psg.gender,
                            psg.seats, psg.trainClass
                    });
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid Train Number!");
            }
        });

        p.add(top, BorderLayout.NORTH);
        p.add(new JScrollPane(table), BorderLayout.CENTER);
        p.add(btn, BorderLayout.SOUTH);

        return p;
    }

    // ================= MAIN ==================
    public static void main(String[] args) {

        UIManager.put("Panel.background", new Color(240, 240, 255));
    UIManager.put("Button.background", new Color(150, 180, 255));
    UIManager.put("Label.foreground", Color.BLACK);
        SwingUtilities.invokeLater(() -> new RailwaySystemGUI().setVisible(true));
    }
}
