package stop.watch;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class Stop_Watch_App extends JFrame {
    private Container pane = getContentPane();
    private ImageIcon starticon = new ImageIcon("src\\Starticon.png");
    private ImageIcon stopicon = new ImageIcon("src\\Stopicon.png");
    private ImageIcon restarticon = new ImageIcon("src\\Restarticon.png");
    private JLabel startstoplabel = new JLabel();
    private JLabel restartlabel = new JLabel();
    private JLabel labelsecond = new JLabel("Seconds");
    private JLabel labelminute = new JLabel("Minutes");
    private JLabel labelhour = new JLabel("Hours");
    private JTextField hourtextfield = new JTextField(2);
    private JTextField minutetextfield = new JTextField(2);
    private JTextField secondstextfield = new JTextField(2);
    private JPanel labelpanel = new JPanel();
    private JPanel textfieldpanel = new JPanel();
    private GridBagLayout gridBagLayout;
    private GridBagConstraints gridBagConstraints;
    private Timer timer;
    private int second = 1;
    private int minute = 0;
    private int hour = 0;

    Stop_Watch_App() {
        gridBagLayout = new GridBagLayout();
        gridBagConstraints = new GridBagConstraints();

        pane.setLayout(new FlowLayout());
        pane.add(textfieldpanel);
        pane.add(labelpanel);

        textfieldpanel.setLayout(gridBagLayout);
        textfieldpanel.setBackground(Color.black);

        setLayoutOfTextFieldPanel(2, 1, 0, 15, 10, 10, labelsecond);
        setLayoutOfTextFieldPanel(1, 1, 0, 15, 10, 10, labelminute);
        setLayoutOfTextFieldPanel(0, 1, 0, 15, 10, 10, labelhour);
        setLayoutOfTextFieldPanel(0, 0, 10, 15, 10, 10, hourtextfield);
        setLayoutOfTextFieldPanel(1, 0, 10, 10, 10, 10, minutetextfield);
        setLayoutOfTextFieldPanel(2, 0, 10, 10, 10, 15, secondstextfield);

        designTextFields(hourtextfield);
        designTextFields(minutetextfield);
        designTextFields(secondstextfield);

        labelpanel.setBorder(BorderFactory.createTitledBorder("Start and Stop Panel"));
        labelpanel.setLayout(new FlowLayout());
        labelpanel.add(startstoplabel);
        labelpanel.add(restartlabel);

        startstoplabel.setIcon(starticon);
        restartlabel.setIcon(restarticon);

        startstoplabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (timer.isRunning()) {
                    timer.stop();
                    startstoplabel.setIcon(starticon);
                } else {
                    timer.start();
                    startstoplabel.setIcon(stopicon);
                }
            }
        });

        restartlabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                hourtextfield.setText("00");
                minutetextfield.setText("00");
                secondstextfield.setText("00");
                second = 0;
                minute = 0;
                hour = 0;
                timer.stop();
                startstoplabel.setIcon(starticon);
            }
        });

        timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (second >= 1 || second >= 0) {
                    secondstextfield.setText("" + second);
                    second++;
                }
                if (second > 60 || minute > 60) {
                    second = 1;
                    minute++;
                    minutetextfield.setText("" + minute);
                }
                if (minute > 60 || hour > 60) {
                    minute = 1;
                    hour++;
                    hourtextfield.setText("" + hour);
                }
            }
        });

        frameconstruct("Stop Watch", 400, 150, 270, 250, false);
    }

    public void frameconstruct(String a, int x, int y, int w, int h, Boolean resizable) {
        setTitle(a);
        setBounds(x, y, w, h);
        setResizable(resizable);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void setLayoutOfTextFieldPanel(int gridx, int gridy, int top, int left, int bottom, int right, JComponent component){
        gridBagConstraints.gridx = gridx;
        gridBagConstraints.gridy = gridy;
        gridBagConstraints.insets = new Insets(top, left, bottom, right);
        textfieldpanel.add(component, gridBagConstraints);
        labelsecond.setForeground(Color.green);
        labelminute.setForeground(Color.green);
        labelhour.setForeground(Color.green);
    }

    public void designTextFields(JTextField textField){
        textField.setText("00");
        textField.setEditable(false);
        textField.setForeground(Color.green);
        textField.setCaretColor(Color.black);
        textField.setBackground(Color.black);
        textField.setHorizontalAlignment(SwingConstants.CENTER);
    }

    public static void main(String[] args) {
        new Stop_Watch_App();
    }
}


