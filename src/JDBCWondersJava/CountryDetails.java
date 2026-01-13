
package JDBCWondersJava;


import java.awt.Color;
import java.awt.Image;
import java.awt.Toolkit;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

/**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
 * <pre>
 * Class        WondersDetails.java
 * Description  A class representing the GUI used in a World Wonder database 
 *              application.
 * Project      World Wonders Database
 * Platform     JDK 20; NetBeans IDE 17; PC Windows 10
 * Course       CS 143
 * Hours        3 hours and 22 minutes
 * Date         5/22/2025
 * @author	<i>Minassie Ghebremicael</i>
 * @version 	1% 2%
 * @see     	javax.swing.JFrame
 * @see         java.awt.Toolkit 
 * </pre>
 *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
public class CountryDetails extends javax.swing.JDialog {
    WorldWonder country;  // initialize the world wonders object
    
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * <pre>
     * Constructor  WondersDetails()-default constructor
     * Description  Create an instance of the GUI form, set the default
     *              JButton to be submitJButton, set icon image, center form,
     *              display country details from database.
     * Date         5/22/2025   
     * @author      <i>Minassie Ghebremicael</i>
     * @param       country WorldWonder
     * </pre>
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public CountryDetails(WorldWonder country)
    {
        initComponents();
          // set the display JButton as the default key as ENTER
        this.getRootPane().setDefaultButton(closeJButton);
        this.setLocationRelativeTo(null);
        this.country = country;
        displayWonderDetails();
        this.setModal(true);
        //sets title for the window
        this.setTitle("Country Details--" + country.getCountry()); 
        //add color the addJButton
        closeJButton.setBackground(Color.yellow);
        setIcon();       
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * <pre>
     * Constructor  displayWonderDetails() 
     * Description  Display the contents of World Wonder data that is read 
     *              from database and country details fron txt files.
     * Date         5/22/2025   
     * @author      <i>Minassie Ghebremicael</i>
     * </pre>
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void displayWonderDetails() 
     {    
          // open the file with that file name 
         String fileName = "src/CountriesData/" + country.getCountry()
                  +".txt";
         try
         { 
            //crate StringBuilder Object to append the data      
            StringBuilder outputBuffer = new StringBuilder("");
            Scanner scanner = new Scanner(new File(fileName));
               //loops as long as there is scanner line
                while(scanner.hasNextLine())  
                {
                    String line = scanner.nextLine();// read next line
                    //append the country description
                    outputBuffer.append(line); 
               }
         
         outputBuffer.append("WorldWonder: " + country.getName() + "\n"
            + "\nCountry: " + country.getCountry() + "\n"
            + "Population: " + String.format("%.2f", 
                    country.getPopulation()) + " million/s" + "\n"
            + "Capital: " + country.getCapital() + "\n"
            + "Area: " + country.getArea() + " sq.miles" + "\n"
            + "Currency: " + country.getCurrency() + "\n"
            + "\n" + country.getDescription());
            
            //Display the WorldWonder content from DB to JTextArea
            countryDetailsJTextArea.setText(outputBuffer.toString());
            countryDetailsJTextArea.setCaretPosition(0);
            countryDetailsJTextArea.setCaretPosition(0);  
        }
        catch(FileNotFoundException exp)
        {
           // show error message on a dialog box  
          JOptionPane.showMessageDialog(null,
         "Unable to read from file  " ,"File Input Error ",
           JOptionPane.ERROR_MESSAGE);             
        } 
     }
     /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * <pre>
     * Method       setIcon() 
     * Description  Set icon for the country details title and its window.
     * Date         5/22/2025   
     * @author      <i>Minassie Ghebremicael</i>
     * </pre>
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void setIcon()
     {
         String iconPath = "";
         try
         {
             iconPath = "src/FlagImages/" + country.getCountry() + ".png";
              //set a icon picture on the title
             File file = new File(iconPath);
             if (file.exists()) 
             { 
                 //set icon
                 this.setIconImage(Toolkit.getDefaultToolkit().
                 getImage("src/UtilityImages/Wonders Icon.jpg"));
                 ImageIcon icon = new ImageIcon(iconPath);
                 //scale the image icon to fit the JLAbel
                 Image scaledImage = icon.getImage().getScaledInstance(50,
                        40, Image.SCALE_SMOOTH);
                 // display it in the JlLabel
                 countryTitleJLabel.setIcon(new ImageIcon(scaledImage));
                 // just for visibility of world wonder name 
                 countryTitleJLabel.setText("  " +country.getName() + " from "
                       + country.getCountry()); 
            }

         }
         catch(Exception exp)
        {
               // show error message on a dialog box  
          JOptionPane.showMessageDialog(null,
         "Unable to find icon" ,"File Input Error ",
           JOptionPane.ERROR_MESSAGE);             
        }
     }        
         
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        countryTitleJLabel = new javax.swing.JLabel();
        countryDetailsJScrollPane = new javax.swing.JScrollPane();
        countryDetailsJTextArea = new javax.swing.JTextArea();
        closeJButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Country Details");
        setResizable(false);

        countryTitleJLabel.setFont(new java.awt.Font("Tempus Sans ITC", 2, 36)); // NOI18N
        countryTitleJLabel.setForeground(new java.awt.Color(0, 102, 102));
        countryTitleJLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        countryTitleJLabel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/UtilityImages/wonders Icon.jpg"))); // NOI18N
        countryTitleJLabel.setLabelFor(countryTitleJLabel);
        countryTitleJLabel.setText("    ");
        countryTitleJLabel.setToolTipText("world details title");

        countryDetailsJTextArea.setEditable(false);
        countryDetailsJTextArea.setColumns(20);
        countryDetailsJTextArea.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        countryDetailsJTextArea.setLineWrap(true);
        countryDetailsJTextArea.setRows(5);
        countryDetailsJTextArea.setToolTipText("information about the world wonders details");
        countryDetailsJTextArea.setWrapStyleWord(true);
        countryDetailsJScrollPane.setViewportView(countryDetailsJTextArea);

        closeJButton.setBackground(new java.awt.Color(255, 255, 102));
        closeJButton.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        closeJButton.setMnemonic('S');
        closeJButton.setText("Close");
        closeJButton.setToolTipText("closes the wonders details");
        closeJButton.setMinimumSize(new java.awt.Dimension(57, 45));
        closeJButton.setPreferredSize(new java.awt.Dimension(57, 35));
        closeJButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                closeJButtonActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(282, 282, 282)
                        .addComponent(closeJButton, javax.swing.GroupLayout.PREFERRED_SIZE, 181, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(countryTitleJLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 710, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(countryDetailsJScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 710, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(33, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addComponent(countryTitleJLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(countryDetailsJScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addComponent(closeJButton, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * <pre>
     * Method       closeJButtonActionPerformed
     * Description  Event handler that Closes application. 
     * Date         5/22/2025  
     * @param       evt ActionEvent
     * @author      <i>Minassie Ghebremicael</i>
     * </pre>
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void closeJButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_closeJButtonActionPerformed
        this.dispose();  // close the window
    }//GEN-LAST:event_closeJButtonActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton closeJButton;
    private javax.swing.JScrollPane countryDetailsJScrollPane;
    private javax.swing.JTextArea countryDetailsJTextArea;
    private javax.swing.JLabel countryTitleJLabel;
    // End of variables declaration//GEN-END:variables
}
