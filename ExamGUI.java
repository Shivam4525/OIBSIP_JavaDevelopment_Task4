package exammodel;

import javax.swing.*;
import java.awt.*;

public class ExamGUI extends JFrame {
	
	private static final long serialVersionUID = 1L;

    private User user;
    private Question[] questions;

    private CardLayout cardLayout = new CardLayout();
    private JPanel mainPanel = new JPanel(cardLayout);

    // Login
    
    private JTextField userField;
    private JPasswordField passField;

    // Profile
    
    private JTextField newUserField;
    private JPasswordField newPassField;

    // Exam
    
    private JLabel timerLabel, scoreLabel;
    private JTextArea questionArea;
    private JRadioButton op1, op2, op3, op4;
    private ButtonGroup group;
    private JButton nextBtn, submitBtn, logoutBtn;

    private int currentQ = 0;
    private int score = 0;
    private int timeLeft = 10;

    private Timer timer;

    public ExamGUI(User user) {
        this.user = user;
        this.questions = ExamData.getQuestions();

        setTitle("Online Examination System - Task 4 (Swing)");
        setSize(750, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        mainPanel.add(loginPanel(), "LOGIN");
        mainPanel.add(profilePanel(), "PROFILE");
        mainPanel.add(startPanel(), "START");
        mainPanel.add(examPanel(), "EXAM");

        add(mainPanel);
        cardLayout.show(mainPanel, "LOGIN");

        setVisible(true);
    }

    // LOGIN PANEL
    
    private JPanel loginPanel() {
        JPanel panel = new JPanel(new GridLayout(6, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 60, 30, 60));

        JLabel title = new JLabel("Online Exam Login", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));

        userField = new JTextField();
        passField = new JPasswordField();

        JButton loginBtn = new JButton("Login");
        JButton profileBtn = new JButton("Update Profile");
        
        loginBtn.setPreferredSize(new Dimension(160, 40));
        profileBtn.setPreferredSize(new Dimension(160, 40));

        loginBtn.setFont(new Font("Arial", Font.BOLD, 15));
        profileBtn.setFont(new Font("Arial", Font.BOLD, 15));


        loginBtn.addActionListener(e -> doLogin());
        profileBtn.addActionListener(e -> cardLayout.show(mainPanel, "PROFILE"));

        panel.add(title);
        panel.add(new JLabel("Username:"));
        panel.add(userField);
        panel.add(new JLabel("Password:"));
        panel.add(passField);

        JPanel btnPanel = new JPanel();
        btnPanel.add(loginBtn);
        btnPanel.add(profileBtn);

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.add(panel, BorderLayout.CENTER);
        wrapper.add(btnPanel, BorderLayout.SOUTH);

        return wrapper;
    }

    private void doLogin() {
        String u = userField.getText().trim();
        String p = new String(passField.getPassword()).trim();

        if (user.login(u, p)) {
            JOptionPane.showMessageDialog(this, "Login Successful !!");
            cardLayout.show(mainPanel, "START");
        } else {
            JOptionPane.showMessageDialog(this, "Invalid Login ❌");
        }
    }

    // PROFILE PANEL 
    
    private JPanel profilePanel() {
        JPanel panel = new JPanel(new GridLayout(6, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 60, 30, 60));

        JLabel title = new JLabel("Update Profile & Password", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));

        newUserField = new JTextField();
        newPassField = new JPasswordField();

        JButton updateBtn = new JButton("Update");
        JButton backBtn = new JButton("Back");

        updateBtn.addActionListener(e -> updateProfile());
        backBtn.addActionListener(e -> cardLayout.show(mainPanel, "LOGIN"));

        panel.add(title);
        panel.add(new JLabel("New Username:"));
        panel.add(newUserField);
        panel.add(new JLabel("New Password:"));
        panel.add(newPassField);

        JPanel btnPanel = new JPanel();
        btnPanel.add(updateBtn);
        btnPanel.add(backBtn);

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.add(panel, BorderLayout.CENTER);
        wrapper.add(btnPanel, BorderLayout.SOUTH);

        return wrapper;
    }

    private void updateProfile() {
        String nu = newUserField.getText().trim();
        String np = new String(newPassField.getPassword()).trim();

        if (nu.isEmpty() || np.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Fields cannot be empty ❌");
            return;
        }

        user.updateProfile(nu, np);
        JOptionPane.showMessageDialog(this, "Profile Updated Successfully ");
        cardLayout.show(mainPanel, "LOGIN");
    }

    // START PANEL 
    
    private JPanel startPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

        JLabel welcome = new JLabel("Welcome " + user.getUsername() + " ", JLabel.CENTER);
        welcome.setFont(new Font("Arial", Font.BOLD, 24));

        JLabel note = new JLabel("Each Question = 10 Seconds | Auto Next | Auto Submit", JLabel.CENTER);
        note.setFont(new Font("Arial", Font.PLAIN, 16));

        JButton startBtn = new JButton("Start Exam");
        startBtn.setPreferredSize(new Dimension(180, 45));
        startBtn.setFont(new Font("Arial", Font.BOLD, 18));

        startBtn.addActionListener(e -> {
            startExam();
            cardLayout.show(mainPanel, "EXAM");
        });

        JPanel center = new JPanel(new GridLayout(2, 1, 10, 10));
        center.add(welcome);
        center.add(note);

        JPanel btnPanel = new JPanel();
        btnPanel.add(startBtn);

        panel.add(center, BorderLayout.CENTER);
        panel.add(btnPanel, BorderLayout.SOUTH);

        return panel;
    }

    // EXAM PANEL 
    
    private JPanel examPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        timerLabel = new JLabel("Time Left: 10", JLabel.CENTER);
        timerLabel.setFont(new Font("Arial", Font.BOLD, 16));

        scoreLabel = new JLabel("Score: 0", JLabel.CENTER);
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 16));

        JPanel topPanel = new JPanel(new GridLayout(1, 2));
        topPanel.add(timerLabel);
        topPanel.add(scoreLabel);

        questionArea = new JTextArea();
        questionArea.setFont(new Font("Arial", Font.BOLD, 18));
        questionArea.setLineWrap(true);
        questionArea.setWrapStyleWord(true);
        questionArea.setEditable(false);
        questionArea.setOpaque(false);
        questionArea.setFocusable(false);

        JScrollPane questionScroll = new JScrollPane(questionArea);
        questionScroll.setPreferredSize(new Dimension(700, 120));

        op1 = new JRadioButton();
        op2 = new JRadioButton();
        op3 = new JRadioButton();
        op4 = new JRadioButton();

        group = new ButtonGroup();
        group.add(op1);
        group.add(op2);
        group.add(op3);
        group.add(op4);

        JPanel optionsPanel = new JPanel(new GridLayout(4, 1));
        optionsPanel.add(op1);
        optionsPanel.add(op2);
        optionsPanel.add(op3);
        optionsPanel.add(op4);

        nextBtn = new JButton("Next");
        submitBtn = new JButton("Submit");
        logoutBtn = new JButton("Logout");
        
        nextBtn.setPreferredSize(new Dimension(120, 40));
        submitBtn.setPreferredSize(new Dimension(120, 40));
        logoutBtn.setPreferredSize(new Dimension(120, 40));

        nextBtn.setFont(new Font("Arial", Font.BOLD, 15));
        submitBtn.setFont(new Font("Arial", Font.BOLD, 15));
        logoutBtn.setFont(new Font("Arial", Font.BOLD, 15));


        nextBtn.addActionListener(e -> nextQuestion());
        submitBtn.addActionListener(e -> submitExam());
        logoutBtn.addActionListener(e -> logout());

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(nextBtn);
        bottomPanel.add(submitBtn);
        bottomPanel.add(logoutBtn);

        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        centerPanel.add(questionScroll, BorderLayout.NORTH);
        centerPanel.add(optionsPanel, BorderLayout.CENTER);

        panel.add(topPanel, BorderLayout.NORTH);
        panel.add(centerPanel, BorderLayout.CENTER);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        return panel;
    }

    //  LOGIC 
    
    private void startExam() {
        currentQ = 0;
        score = 0;
        scoreLabel.setText("Score: 0");
        loadQuestion();
        startTimer();
    }

    private void loadQuestion() {
        group.clearSelection();

        Question q = questions[currentQ];
        questionArea.setText(q.getQuestion());

        op1.setText(q.getOptions()[0]);
        op2.setText(q.getOptions()[1]);
        op3.setText(q.getOptions()[2]);
        op4.setText(q.getOptions()[3]);

        timeLeft = 10;
        timerLabel.setText("Time Left: " + timeLeft);
    }

    private void startTimer() {
        if (timer != null) timer.stop();

        timer = new Timer(1000, e -> {
            timeLeft--;
            timerLabel.setText("Time Left: " + timeLeft);

            if (timeLeft <= 0) {
                nextQuestion(); 
            }
        });
        timer.start();
    }

    private void nextQuestion() {
        checkAnswer();
        currentQ++;

        if (currentQ < questions.length) {
            loadQuestion();
            startTimer();
        } else {
            submitExam(); 
        }
    }

    private void checkAnswer() {
        int selected = -1;

        if (op1.isSelected()) selected = 0;
        else if (op2.isSelected()) selected = 1;
        else if (op3.isSelected()) selected = 2;
        else if (op4.isSelected()) selected = 3;

        if (selected == questions[currentQ].getCorrectIndex()) {
            score += 1;
        }

        scoreLabel.setText("Score: " + score);
    }

    private void submitExam() {
        if (timer != null) timer.stop();

        JOptionPane.showMessageDialog(this,
                "Exam Submitted \nFinal Score: " + score + "/" + questions.length);

        cardLayout.show(mainPanel, "LOGIN");
    }

    private void logout() {
        if (timer != null) timer.stop();

        currentQ = 0;
        score = 0;

        JOptionPane.showMessageDialog(this, "Logged Out Successfully");
        cardLayout.show(mainPanel, "LOGIN");
    }
}
