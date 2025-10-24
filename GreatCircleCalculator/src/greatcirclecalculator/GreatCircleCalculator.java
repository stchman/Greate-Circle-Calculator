package greatcirclecalculator;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.JTextField;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

/**
 *
 * @author Bob Nelson
 */
public class GreatCircleCalculator implements ActionListener {
    private final double degreesToRadians = Math.PI / 180.0;
    private final double radiansToDegrees = 180.0 / Math.PI;    
    private final String version = "V2.0";

    // first tab Great Circle
    private JLabel latPointOne;
    private JTextField latOneValue;
    private JLabel lonPointOne;
    private JTextField lonOneValue;
    private JLabel latPointTwo;
    private JTextField latTwoValue;
    private JLabel lonPointTwo;
    private JTextField lonTwoValue;

    // Create Clear and Go buttons
    private JButton clearButton;
    private JButton calcButton;

    // range
    private JLabel rangeResult;
    private JTextField rangeValue;

    // bearing
    private JLabel bearingResult;
    private JTextField bearingValue;

    // second tab range bearing
    private JLabel latPoint;
    private JTextField latValue;
    private JLabel lonPoint;
    private JTextField lonValue;
    private JLabel rangeLabel;
    private JTextField rangeRBValue;
    private JLabel bearingLabel;
    private JTextField bearingRBValue;
    private JButton clearRBButton;
    private JButton calcRBButton;
    private JLabel latResult;
    private JTextField latRBValue;
    private JLabel lonResult;
    private JTextField lonRBValue;

    // calculation variables
    private double startLat = 0.0;
    private double startLon = 0.0;
    private double endLat = 0.0;
    private double endLon = 0.0;
    private double range = 0.0;
    private double bearing = 0.0;

    public static void main(String[] args) {
        GreatCircleCalculator m = new GreatCircleCalculator();
        m.greatCircleCalculator();
    }

    private void greatCircleCalculator() {
        setLookAndFeel();
        createAndShowGUI();
    }

    private void setLookAndFeel() {
        try {
            //UIManager.setLookAndFeel( UIManager.getSystemLookAndFeelClassName() );
            //UIManager.setLookAndFeel( "com.sun.java.swing.plaf.windows.WindowsLookAndFeel" );
            //UIManager.setLookAndFeel( "com.sun.java.swing.plaf.gtk.GTKLookAndFeel" );
            //UIManager.setLookAndFeel( "javax.swing.plaf.metal.MetalLookAndFeel" );
            //UIManager.setLookAndFeel( "com.sun.java.swing.plaf.motif.MotifLookAndFeel" );
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
            //SwingUtilities.updateComponentTreeUI(frame);
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | UnsupportedLookAndFeelException allEx) {
            allEx.printStackTrace();
        }
    }

    // method to create and show the GUI
    private void createAndShowGUI() {
        //Create and set up the window.
        JFrame frame = new JFrame("Great Circle Calculator " + version);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();

        JTabbedPane tabbedPane = new JTabbedPane();

        // create the Great Circle panel
        JComponent panelOne = greatCirclePanel();
        tabbedPane.addTab("Great Circle", panelOne);
        tabbedPane.setMnemonicAt(0, KeyEvent.VK_1);

        // create the range-bearing panel
        JComponent panelTwo = rangebearingPanel();
        tabbedPane.addTab("Range - Bearing", panelTwo);
        tabbedPane.setMnemonicAt(1, KeyEvent.VK_2);

        // Add the tabbed pane to this panel
        panel.add(tabbedPane);

        // give the ContentPane a layout
        frame.add(panel);

        // the window will self size and not be allowed to be resized
        frame.pack();
        frame.setResizable(false);

        // this command will tell the JFrame to center itself in the middle of the screen and make visible
        frame.setLocationRelativeTo(frame.getRootPane());
        frame.setVisible(true);
    }

    private JComponent greatCirclePanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(7, 2));

        latPointOne = new JLabel();
        latPointOne.setHorizontalAlignment(JLabel.RIGHT);
        latPointOne.setText("Latitude Point 1 (deg): ");

        latOneValue = new JTextField();

        lonPointOne = new JLabel();
        lonPointOne.setHorizontalAlignment(JLabel.RIGHT);
        lonPointOne.setText("Longitude Point 1 (deg): ");

        lonOneValue = new JTextField();

        latPointTwo = new JLabel();
        latPointTwo.setHorizontalAlignment(JLabel.RIGHT);
        latPointTwo.setText("Latitude Point 2 (deg): ");

        latTwoValue = new JTextField();

        lonPointTwo = new JLabel();
        lonPointTwo.setHorizontalAlignment(JLabel.RIGHT);
        lonPointTwo.setText("Longitude Point 2 (deg): ");

        lonTwoValue = new JTextField();

        // Make Clear Button and add listener
        clearButton = new JButton("Clear");
        clearButton.addActionListener(this);

        // Make Clear Button and add listener
        calcButton = new JButton("Calculate Range - Bearing");
        calcButton.addActionListener(this);

        rangeResult = new JLabel();
        rangeResult.setHorizontalAlignment(JLabel.CENTER);
        rangeResult.setText("Range From Point 1 to Point 2");

        rangeValue = new JTextField();
        rangeValue.setEditable(false);

        bearingResult = new JLabel();
        bearingResult.setHorizontalAlignment(JLabel.CENTER);
        bearingResult.setText("Bearing From Point 1 to Point 2");

        bearingValue = new JTextField();
        bearingValue.setEditable(false);

        // add all components to the panel
        panel.add(latPointOne);
        panel.add(latOneValue);
        panel.add(lonPointOne);
        panel.add(lonOneValue);
        panel.add(latPointTwo);
        panel.add(latTwoValue);
        panel.add(lonPointTwo);
        panel.add(lonTwoValue);
        panel.add(clearButton);
        panel.add(calcButton);
        panel.add(rangeResult);
        panel.add(bearingResult);
        panel.add(rangeValue);
        panel.add(bearingValue);

        return panel;
    }

    // method to setup the range - bearing panel
    private JComponent rangebearingPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(7, 2));

        latPoint = new JLabel();
        latPoint.setHorizontalAlignment(JLabel.RIGHT);
        latPoint.setText("Latitude Point 1 (deg): ");

        latValue = new JTextField();

        lonPoint = new JLabel();
        lonPoint.setHorizontalAlignment(JLabel.RIGHT);
        lonPoint.setText("Longitude Point 1 (deg): ");

        lonValue = new JTextField();

        rangeLabel = new JLabel();
        rangeLabel.setHorizontalAlignment(JLabel.RIGHT);
        rangeLabel.setText("Range From Point 1 (Naut Miles): ");

        rangeRBValue = new JTextField();

        bearingLabel = new JLabel();
        bearingLabel.setHorizontalAlignment(JLabel.RIGHT);
        bearingLabel.setText("Bearing From True North (deg): ");

        bearingRBValue = new JTextField();

        // Make Clear Button and add listener
        clearRBButton = new JButton("Clear");
        clearRBButton.addActionListener(this);

        // Make Clear Button and add listener
        calcRBButton = new JButton("Calculate Lat/Lon");
        calcRBButton.addActionListener(this);

        latResult = new JLabel();
        latResult.setHorizontalAlignment(JLabel.CENTER);
        latResult.setText("Latitude Point 2");

        latRBValue = new JTextField();
        latRBValue.setEditable(false);

        lonResult = new JLabel();
        lonResult.setHorizontalAlignment(JLabel.CENTER);
        lonResult.setText("Longitude Point 2");

        lonRBValue = new JTextField();
        lonRBValue.setEditable(false);

        // add all conponents to the panel
        panel.add(latPoint);
        panel.add(latValue);
        panel.add(lonPoint);
        panel.add(lonValue);
        panel.add(rangeLabel);
        panel.add(rangeRBValue);
        panel.add(bearingLabel);
        panel.add(bearingRBValue);
        panel.add(clearRBButton);
        panel.add(calcRBButton);
        panel.add(latResult);
        panel.add(lonResult);
        panel.add(latRBValue);
        panel.add(lonRBValue);

        return panel;
    }

    // method to handle when clear and calculate buttons are pressed
    @Override
    public void actionPerformed(ActionEvent e) {
        // if Clear button is pressed, clear all text fields
        if (e.getActionCommand().equals("Clear") == true) {
            clearAllTextBoxes();
        }

        // If Calculate range/bearing button is pressed
        if (e.getActionCommand().equals("Calculate Range - Bearing") == true) {
            calculateRangeBearing();
        }

        // if Calculate Lat/Lon button is pressed
        if (e.getActionCommand().equals("Calculate Lat/Lon") == true) {
            calculateLatLon();
        }
    }

    private void clearAllTextBoxes() {
        latOneValue.setText("");
        lonOneValue.setText("");
        latTwoValue.setText("");
        lonTwoValue.setText("");
        rangeValue.setText("");
        bearingValue.setText("");
        latValue.setText("");
        lonValue.setText("");
        rangeRBValue.setText("");
        bearingRBValue.setText("");
        latRBValue.setText("");
        lonRBValue.setText("");
    }

    private void calculateRangeBearing() {
        // get values from text boxes, if they are blank fill with 0.0
        if (latOneValue.getText().equals("") == true) {
            startLat = 0.0;
            latOneValue.setText("0.0");
        } else {
            try {
                startLat = Double.parseDouble(latOneValue.getText()) * degreesToRadians;
            } catch (NumberFormatException nfe) {
                showErrorDialog(String.format("Latitude Point 1 = %s is an invalid number.", latOneValue.getText()));
            }
        }

        if (lonOneValue.getText().equals("") == true) {
            startLon = 0.0;
            lonOneValue.setText("0.0");
        } else {
            try {
                startLon = Double.parseDouble(lonOneValue.getText()) * degreesToRadians;
            } catch (NumberFormatException nfe) {
                showErrorDialog(String.format("Longitude Point 1 = %s is an invalid number.", lonOneValue.getText()));
            }
        }

        // get values from text boxes, if they are blank fill with 0.0
        if (latTwoValue.getText().equals("") == true) {
            endLat = 0.0;
            latTwoValue.setText("0.0");
        } else {
            try {
                endLat = Double.parseDouble(latTwoValue.getText()) * degreesToRadians;
            } catch (NumberFormatException nfe) {
                showErrorDialog(String.format("Latitude Point 2 = %s is an invalid number.", latTwoValue.getText()));
            }
            
        }

        if (lonTwoValue.getText().equals("") == true) {
            endLon = 0.0;
            lonTwoValue.setText("0.0");
        } else {
            try {
                endLon = Double.parseDouble(lonTwoValue.getText()) * degreesToRadians;
            } catch (NumberFormatException nfe) {
                showErrorDialog(String.format("Longitude Point 2 = %s is an invalid number.", lonTwoValue.getText()));
            }
        }

        // compute range
        range = Math.acos(Math.sin(startLat) * Math.sin(endLat) + Math.cos(startLat) * Math.cos(endLat) * Math.cos(Math.abs(startLon - endLon)));

        // compute bearing
        bearing = Math.acos((Math.sin(endLat) - Math.sin(startLat) * Math.cos(range)) / (Math.cos(startLat) * Math.sin(range)));

        // print range value in Nautical Miles back to the GUI
        rangeValue.setText(String.format("%.4f Nautical Miles", range * radiansToDegrees * 60.01));

        // check to see direction of bearing			
        if (endLon > startLon) {
            bearingValue.setText(String.format("%.4f degrees", bearing * radiansToDegrees));
        }

        // bearing is negative
        if (startLon > endLon) {
            bearingValue.setText(String.format("%.4f degrees", bearing * radiansToDegrees * -1.0));
        }

        // division by zero error will result in this instance
        if (startLon == endLon) {
            // means that the end lat is south of the starting lat
            if (startLat > endLat) {
                bearingValue.setText("180.0 deg");
            }

            // means that that start lat is south of ending lat
            if (endLat > startLat) {
                bearingValue.setText("0.0 deg");
            }

            if (startLat == endLat) {
                bearingValue.setText("0.0 deg");
            }
        }
    }

    private void calculateLatLon() {
        // get values from text boxes, if they are blank fill with 0.0
        if (latValue.getText().equals("") == true) {
            startLat = 0.0;
            latValue.setText("0.0");
        } else {
            try {
                startLat = Double.parseDouble(latValue.getText()) * degreesToRadians;
            } catch (NumberFormatException nfe) {
                showErrorDialog(String.format("Starting Latitude = %s is an invalid number.", latValue.getText()));
            }
        }

        if (lonValue.getText().equals("") == true) {
            startLon = 0.0;
            lonValue.setText("0.0");
        } else {
            try {
                startLon = Double.parseDouble(lonValue.getText()) * degreesToRadians;
            } catch (NumberFormatException nfe) {
                showErrorDialog(String.format("Starting Longitude = %s is an invalid number.", lonValue.getText()));
            }
        }

        // get values from text boxes, if they are blank fill with 0.0
        if (rangeRBValue.getText().equals("") == true) {
            range = 0.0;
            rangeRBValue.setText("0.0");
        } else {
            // get the range from the text box, always take the absolute value of the range in case a negative number is entered
            try {
                range = Math.abs(Double.parseDouble(rangeRBValue.getText()));
            } catch (NumberFormatException nfe) {
                showErrorDialog(String.format("Range = %s is an invalid number.", rangeRBValue.getText()));
            }
        }

        if (bearingRBValue.getText().equals("") == true) {
            bearing = 0.0;
            bearingRBValue.setText("0.0");
        } else {
            try {
                bearing = Double.parseDouble(bearingRBValue.getText()) * degreesToRadians;
            } catch (NumberFormatException nfe) {
                showErrorDialog(String.format("Bearing = %s is an invalid number.", bearingRBValue.getText()));
            }
        }

        // compute the range in radians, 1 deg of range is 60.01 Naut Miles
        double rangeRad = (range / 60.01) * degreesToRadians;

        // calculate end lat
        endLat = Math.asin((Math.sin(startLat) * Math.cos(rangeRad)) + (Math.cos(startLat) * Math.sin(rangeRad * Math.cos(bearing))));

        // calculate end lon
        endLon = Math.acos((Math.cos(rangeRad) - Math.sin(startLat) * Math.sin(endLat)) / (Math.cos(startLat) * Math.cos(endLat)));

        // place calc Lat value in GUI text box			
        latRBValue.setText(String.format("%.4f degrees", endLat * radiansToDegrees));

        // place calc Lon value in GUI text box but must first test
        if (bearing < 0.0) {
            lonRBValue.setText(String.format("%.4f degrees", (startLon - endLon) * radiansToDegrees));
        } else {
            lonRBValue.setText(String.format("%.4f degrees", (startLon + endLon) * radiansToDegrees));
        }
    }

    private void showErrorDialog(String message) {
        JOptionPane.showMessageDialog(null, message, "ERROR!!!!", JOptionPane.ERROR_MESSAGE);
    }
}
