package schoolsystem.TeachersFunctions;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import schoolsystem.TeacherLogIn;

public class TeacherDashB extends JFrame implements ActionListener {

    private JButton btnAttendance, btnGrades, btnStudentInfo, btnBack;
    private JLabel lblTitle, lblPersonalTitle;
    private JPanel pnlPanel, pnlPersonal;

    public TeacherDashB() {

        setSize(800, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        // BACKGROUND
        ImageIcon img = new ImageIcon("C:\\Users\\admin\\Downloads\\pup1.jpg");
        Image scaled = img.getImage().getScaledInstance(800, 750, Image.SCALE_SMOOTH);

        JLabel background = new JLabel(new ImageIcon(scaled));
        background.setLayout(null);
        setContentPane(background);

        // MAIN PANEL
        pnlPanel = new JPanel();
        pnlPanel.setLayout(null);
        pnlPanel.setBounds(120, 60, 560, 420);
        pnlPanel.setBackground(new Color(255, 255, 255, 180));
        background.add(pnlPanel);

        // TITLE
        lblTitle = new JLabel("Teacher Dashboard", SwingConstants.CENTER);
        lblTitle.setBounds(120, 20, 320, 40);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 24));
        lblTitle.setForeground(Color.decode("#312E81"));
        pnlPanel.add(lblTitle);

        // GRADES BUTTON
        btnGrades = new JButton("Grades");
        btnGrades.setBounds(70, 100, 220, 40);
        btnGrades.setFont(new Font("Arial", Font.BOLD, 18));
        btnGrades.setForeground(Color.decode("#1E1B4B"));
        btnGrades.setBackground(Color.decode("#BEE9FF"));
        pnlPanel.add(btnGrades);

        // ATTENDANCE BUTTON
        btnAttendance = new JButton("Attendance");
        btnAttendance.setBounds(310, 100, 220, 40);
        btnAttendance.setFont(new Font("Arial", Font.BOLD, 18));
        btnAttendance.setForeground(Color.decode("#1E1B4B"));
        btnAttendance.setBackground(Color.decode("#BEE9FF"));
        pnlPanel.add(btnAttendance);

        // STUDENT INFO BUTTON
        btnStudentInfo = new JButton("Student Info");
        btnStudentInfo.setBounds(190, 170, 180, 40);
        btnStudentInfo.setFont(new Font("Arial", Font.BOLD, 18));
        btnStudentInfo.setForeground(Color.decode("#1E1B4B"));
        btnStudentInfo.setBackground(Color.decode("#BEE9FF"));
        pnlPanel.add(btnStudentInfo);

        // PERSONAL PANEL
        pnlPersonal = new JPanel();
        pnlPersonal.setLayout(null);
        pnlPersonal.setBounds(70, 285, 420, 100);
        pnlPersonal.setBackground(new Color(240, 240, 240, 180));
        pnlPanel.add(pnlPersonal);

        // BACK BUTTON
        btnBack = new JButton("Back");
        btnBack.setBounds(650, 620, 100, 30);
        btnBack.setForeground(Color.decode("#1E1B4B"));
        btnBack.setBackground(Color.decode("#BEE9FF"));
        background.add(btnBack);

        // ACTION LISTENERS
        btnGrades.addActionListener(this);
        btnAttendance.addActionListener(this);
        btnStudentInfo.addActionListener(this);
        btnBack.addActionListener(this);

        // HOVER EFFECTS
        addHoverEffect(btnGrades);
        addHoverEffect(btnAttendance);
        addHoverEffect(btnStudentInfo);
        addHoverEffect(btnBack);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == btnAttendance) {

            dispose();
            JamesEarlAttendance sma = new JamesEarlAttendance();
            sma.setVisible(true);

        } else if (e.getSource() == btnGrades) {

            dispose();
            TeacherGrades tg = new TeacherGrades();
            tg.setVisible(true);

        } else if (e.getSource() == btnStudentInfo) {

            JTextField txtStudentID = new JTextField();
            JTextField txtName = new JTextField();
            JTextField txtAge = new JTextField();
            JTextField txtBirthday = new JTextField();

            JComboBox<String> cboGender =
                    new JComboBox<>(new String[]{"Male", "Female"});

            JPanel panel = new JPanel(new GridLayout(5, 2, 5, 5));

            panel.add(new JLabel("Student ID:"));
            panel.add(txtStudentID);

            panel.add(new JLabel("Name:"));
            panel.add(txtName);

            panel.add(new JLabel("Age:"));
            panel.add(txtAge);

            panel.add(new JLabel("Gender:"));
            panel.add(cboGender);

            panel.add(new JLabel("Birthday:"));
            panel.add(txtBirthday);

            int result = JOptionPane.showConfirmDialog(
                    this,
                    panel,
                    "Student Information",
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE
            );

            if (result == JOptionPane.OK_OPTION) {

                String studentID = txtStudentID.getText().trim();
                String name = txtName.getText().trim();
                String age = txtAge.getText().trim();
                String gender = cboGender.getSelectedItem().toString();
                String birthday = txtBirthday.getText().trim();

                JOptionPane.showMessageDialog(
                        this,
                        "Student Information Saved\n\n"
                        + "Student ID: " + studentID
                        + "\nName: " + name
                        + "\nAge: " + age
                        + "\nGender: " + gender
                        + "\nBirthday: " + birthday
                );
            }

        } else if (e.getSource() == btnBack) {

            dispose();
            TeacherLogIn tl = new TeacherLogIn();
            tl.setVisible(true);
        }
    }

    public void addHoverEffect(JButton button) {

        button.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {
                button.setForeground(Color.WHITE);
                button.setBackground(Color.decode("#312E81"));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setForeground(Color.decode("#1E1B4B"));
                button.setBackground(Color.decode("#BEE9FF"));
            }
        });
    }
}


