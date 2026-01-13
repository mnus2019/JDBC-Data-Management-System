
package JDBCWondersJava;

import java.awt.Color;
import java.awt.Image;
import java.awt.Toolkit;
import java.io.File;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.UIManager;


/**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
 * <pre>
 * Class        CountryDetails.java
 * Description  A class representing the GUI used in a World Wonder database 
 *              application.
 * Project      World Wonders database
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
public class WonderDetails extends javax.swing.JDialog {
  WorldWonder wonder;  // initialize the world wonders object
    
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * <pre>
     * Constructor  WondersDetails()-default constructor
     * Description  Create an instance of the GUI form, set the default
     *              JButton to be submitJButton, set icon image, center form,
     *              display wonder details from database.
     * Date         5/22/2025   
     * @author      <i>Minassie Ghebremicael</i>
     * @param       wonder WorldWonder
     * </pre>
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public WonderDetails(WorldWonder wonder) {
        initComponents();
          // set the display JButton as the default key as ENTER
        this.getRootPane().setDefaultButton(closeJButton);
        this.setLocationRelativeTo(null);
        this.wonder = wonder;
          //set icon
        this.setIconImage(Toolkit.getDefaultToolkit().
                 getImage("src/UtilityImages/Wonders Icon.jpg"));
          //add color the addJButton
        closeJButton.setBackground(Color.YELLOW);
        displayWonderDetails();
        this.setModal(true);
        //sets title for the window
        this.setTitle("wonder Details--" + wonder.getName()); 
        setIcon();  
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * <pre>
     * Constructor  displayWonderDetails() 
     * Description  Display the contents of World Wonder data that is read 
     *              from database.
     * Date         5/22/2025   
     * @author      <i>Minassie Ghebremicael</i>
     * </pre>
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void displayWonderDetails() 
     {  
            //crate StringBuilder Object to append the data      
            StringBuilder outputBuffer = new StringBuilder("");

            outputBuffer.append(wonder.getDescription() + "\n" 
               + "\nWorldWonder: " + wonder.getName()
               + "\nCountry: " + wonder.getCountry() + "\n"
               + "Population: " + String.format("%.2f", 
                    wonder.getPopulation()) + " million/s" + "\n"
               + "Capital: " + wonder.getCapital() + "\n"
               + "Area: " + wonder.getArea() + " sq.miles" + "\n"
               + "Currency: " + wonder.getCurrency());
            
            //Display the WorldWonder DB data to JTextArea
            wonderDetailsJTextArea.setText(outputBuffer.toString());
            wonderDetailsJTextArea.setCaretPosition(0);
            wonderDetailsJTextArea.setCaretPosition(0);      
     }
     /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * <pre>
     * Constructor  setIcon() 
     * Description  Set icon for the wonder details title and its window.
     * Date         5/22/2025   
     * @author      <i>Minassie Ghebremicael</i>
     * </pre>
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void setIcon()
     {
         String iconPath = "";
         try
         {
             iconPath = "src/WondersImages/" + wonder.getName() + ".jpg";
              //set a icon picture on the title
             File file = new File(iconPath);
             if (file.exists()) 
             {
                 //set icon
                 this.setIconImage(Toolkit.getDefaultToolkit().
                 getImage("src/UtilityImages/Wonders Icon.jpg"));
                 ImageIcon icon = new ImageIcon(iconPath);
                 //scale the image icon to fit the JLAbel
                 Image scaledImage = icon.getImage().getScaledInstance(476,
                        382, Image.SCALE_SMOOTH);

                 // display it in the JlLabel
                 worldWonderImageJLabel.setIcon(new ImageIcon(
                         scaledImage));
                 // just for visibility
                 wondersTitleJLabel.setText("  " +wonder.getName() +
                         " Details");  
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

        wondersTitleJLabel = new javax.swing.JLabel();
        wondersDetailJScrollPane = new javax.swing.JScrollPane();
        wonderDetailsJTextArea = new javax.swing.JTextArea();
        closeJButton = new javax.swing.JButton();
        worldWonderImageJLabel = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Wonder Details");
        setResizable(false);

        wondersTitleJLabel.setFont(new java.awt.Font("Tempus Sans ITC", 2, 36)); // NOI18N
        wondersTitleJLabel.setForeground(new java.awt.Color(0, 102, 102));
        wondersTitleJLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        wondersTitleJLabel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/UtilityImages/wonders Icon.jpg"))); // NOI18N
        wondersTitleJLabel.setText("    ");
        wondersTitleJLabel.setToolTipText("county details title");
        wondersTitleJLabel.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);

        wonderDetailsJTextArea.setEditable(false);
        wonderDetailsJTextArea.setColumns(20);
        wonderDetailsJTextArea.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        wonderDetailsJTextArea.setLineWrap(true);
        wonderDetailsJTextArea.setRows(5);
        wonderDetailsJTextArea.setToolTipText("information about the world wonders details");
        wonderDetailsJTextArea.setWrapStyleWord(true);
        wondersDetailJScrollPane.setViewportView(wonderDetailsJTextArea);

        closeJButton.setBackground(new java.awt.Color(255, 255, 102));
        closeJButton.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        closeJButton.setMnemonic('S');
        closeJButton.setText("Close");
        closeJButton.setToolTipText("closes the country details");
        closeJButton.setMinimumSize(new java.awt.Dimension(57, 45));
        closeJButton.setPreferredSize(new java.awt.Dimension(57, 35));
        closeJButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                closeJButtonActionPerformed(evt);
            }
        });

        worldWonderImageJLabel.setToolTipText("world wonder image");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(worldWonderImageJLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 470, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(wondersDetailJScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 519, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(closeJButton, javax.swing.GroupLayout.PREFERRED_SIZE, 176, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(386, 386, 386))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(wondersTitleJLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 711, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(186, 186, 186))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(11, 11, 11)
                .addComponent(wondersTitleJLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(worldWonderImageJLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 382, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(wondersDetailJScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 383, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(closeJButton, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(11, Short.MAX_VALUE))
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
        this.dispose(); //close the countriesDetails Window
    }//GEN-LAST:event_closeJButtonActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton closeJButton;
    private javax.swing.JTextArea wonderDetailsJTextArea;
    private javax.swing.JScrollPane wondersDetailJScrollPane;
    private javax.swing.JLabel wondersTitleJLabel;
    private javax.swing.JLabel worldWonderImageJLabel;
    // End of variables declaration//GEN-END:variables
}
