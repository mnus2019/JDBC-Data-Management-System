
package JDBCWondersJava;

import java.awt.Color;
import java.awt.Toolkit;
import java.awt.print.PrinterException;
import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DecimalFormat;
import javax.swing.DefaultListModel;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;
import javax.swing.filechooser.FileNameExtensionFilter;

/**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
*<pre>
 * Class        WorldWonderGUI.java
 * Description  A class representing the GUI in a maintainig world wonders
 *              database.
 * Project      World Wonders Database
 * Platform     JDK 20; NetBeans IDE 17; PC Windows 11
 * Course       CS 143
 * Hour         3 hours and 22 minutes
 * Date         5/22/2025
 * @author	<i>Minassie Ghebremicael</i>
 * @version 	%1% %2%
 * @see     	javax.swing.JFrame
 * @see         java.awt.Toolkit 
 * @see         java.util.ArrayList
 * @see         java.text.DecimalFormat
 *</pre>
 *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
public class WorldWonderGUI extends javax.swing.JFrame implements
        MySQLConnection 
{    
    private WorldWonder myWonder = null;
    public String tableName = "Wonders1"; // name of the current table
    private DecimalFormat number = new DecimalFormat("#,##0");
    public DefaultListModel wondersModel = new DefaultListModel();
    
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * <pre>
     * Constructor  WorldWondersGUI2()-default constructor
     * Description  Create an instance of the GUI form, set the default
     *              JButton to be addJButton, set icon image, center form,
     *              display name in JList, and display information of selected 
     *              wonder.
     * Date         5/22/2025   
     * @author      <i>Minassie Ghebremicael</i>
     * </pre>
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public WorldWonderGUI() {
        initComponents();
         //to add names in wondersJList
        wondersJList.setModel(wondersModel); 
        // set the display JButton as the default key as ENTER
        this.getRootPane().setDefaultButton(addJButton);
        //set icon on the form title
        this.setIconImage(Toolkit.getDefaultToolkit().
                getImage("src/UtilityImages/Wonders Icon.jpg"));
        this.setLocationRelativeTo(null); 
        this.getContentPane().setBackground (new Color(242,242,242));
        //add color the addJButton
        addJButton.setBackground(Color.yellow);
        displayWorldWonder();
        
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       displayWorldWonder()
     * Description  Display wonder in JList sorted by name or population.
     * @author      <i>Minassie Ghebremicael</i>
     * Date         5/22/2025     
    *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void displayWorldWonder()
    {
        wondersModel = new DefaultListModel();  //reset countries wondersJList
        try
        {
            String url = DB_URL;    //"jdbc:mysql://localhost/test";
            String user = USER;   //"root"
            String password = PASS;  //"admin"
            //make connection to DB
            Connection con = DriverManager.getConnection(url, user, password);
            Statement stmt = con.createStatement(ResultSet.
                    TYPE_SCROLL_INSENSITIVE,ResultSet.
                            CONCUR_READ_ONLY);
            String query = "";
            //get index of the next wonder
            int location = wondersJList.getSelectedIndex();
            if(location < 0)
                 wondersJList.setSelectedIndex(0);  //select first wonder
            else
                 wondersJList.setSelectedIndex(location);
            if(nameJRadioButtonMenuItem.isSelected())
            {
                query = "SELECT * FROM " + tableName + " ORDER BY NAME";
                ResultSet rs = stmt.executeQuery(query);
                while(rs.next())
                {
                    wondersModel.addElement(rs.getString(
                 "Name"));                  
                }
            }
            else  //sort by population
            {
                query = "SELECT * FROM " + tableName + " ORDER BY POPULATION"
                        + " DESC";
                ResultSet rs = stmt.executeQuery(query);
                
                while(rs.next())
                {
                    wondersModel.addElement(rs.getString(
                 "Name") + ", " + rs.getString(
                         "population"));                  
                }              
            }
            wondersJList.setModel(wondersModel);  //populate JList
            wondersJList.setSelectedIndex(0);
            con.close();             
        }
        catch(SQLException exp)
        {
            JOptionPane.showMessageDialog(null, 
            "Error displaying WorldWonder while searching in "
            + "database.","Display Error",
           JOptionPane.ERROR_MESSAGE); 
        }
    }                         
                                                        
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       searchWonder()
     * Description  Search WorldWOnder in DB by name.
     * Date:        5/22/2025
     * @author      <i>Minassie Ghebremicael</i>
     * @param       name String
     * @return      myWonder WorldWonder
     *</pre>
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/ 
    private WorldWonder searchWorldWonder(String name)
    {
        try
        { 
            String url = DB_URL;    //"jdbc:mysql://localhost/test";
            String user = USER;   //"root"
            String password = PASS;  //"admin"
            //make connection
            Connection conn = DriverManager.getConnection(url, user, password);
            myWonder = new WorldWonder();
            if(name.contains(","))
                name = name.substring(0, name.indexOf(
                        ","));
            //set prepared statemetn query to search the wonder by name
            String query = "SELECT * FROM " + tableName + " WHERE Name LIKE ?";
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1,"%" + name + "%");
            ResultSet results = pstmt.executeQuery();
            if(results.next())
            {
                
            myWonder.setName(results.getString(1));
            myWonder.setCountry(results.getString(2));
            myWonder.setPopulation(results.getFloat(3));
            myWonder.setCapital(results.getString(4));
            myWonder.setArea(results.getFloat(5));
            myWonder.setCurrency(results.getString(6));
            myWonder.setDescription(results.getString(7));
                
            }            
            results.close();
            pstmt.close();
            conn.close();
            return myWonder; //returns the wonder with the given name
        }
        catch(SQLException exp)
        {
            JOptionPane.showMessageDialog(null, 
                    "Error searching database for WorldWonder", 
                    "Search Error", JOptionPane.ERROR_MESSAGE);
            return new WorldWonder();  //returns wonders object          
        }        
   }
  
    private void display(WorldWonder myWonder)
    {
        DecimalFormat oneDigit = new DecimalFormat("#,##0.0");
        worldWonderJTextField.setText(myWonder.getName());
        countryJTextField.setText(myWonder.getCountry());
        populationJTextField.setText(oneDigit.format(myWonder.
                getPopulation()));
        capitalJTextField.setText(myWonder.getCapital());
        areaJTextField.setText(oneDigit.format(myWonder.getArea()));
        currencyJTextField.setText(myWonder.getCurrency());
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       exitJMenuItemActionPerformed()
     * Description  Event handler to end the application. Calls the exitJButton
     *              doClick event handler,
     * @author      <i>Minassie Ghebremicael</i>
     * Date         5/22/2025    
    *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void exitJMenuItemActionPerformed(java.awt.event.ActionEvent evt)                                              
    {                                                  
       exitJButton.doClick();
    }                                             
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       exists()
     * Description  Check if parameter-given person exists in the DB. 
     * @param       myWonder Person
     * @author      <i>Minassie Ghebremicael</i>
     * @return      boolean
     * Date         5/22/2025
    *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private boolean exists(WorldWonder myWonder)
    {
        boolean found = false;
        try
        {
            String url = DB_URL;    //"jdbc:mysql://localhost/test";
            String user = USER;   //"root"
            String password = PASS;  //"admin"
            //make connection
            Connection conn = DriverManager.getConnection(url, user, password);
            
            String query = "SELECT COUNT(*) FROM " + tableName + " WHERE " +
                       "Name = ? AND Country = ? AND Population = ? AND " +
                       "Capital = ? AND Area = ? AND Description = ?";
        
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1, myWonder.getName());
            pstmt.setString(2, myWonder.getCountry());
            pstmt.setDouble(3, myWonder.getPopulation());
            pstmt.setString(4, myWonder.getCapital());
            pstmt.setDouble(5, myWonder.getArea());
            pstmt.setString(6, myWonder.getDescription());

            ResultSet rs = pstmt.executeQuery();
            if (rs.next() && rs.getInt(1) > 0) {
                found = true;
            }
        }
        catch(SQLException exp)
        {
            JOptionPane.showMessageDialog(null, 
                    "Error in data Database doesn't exist.", 
                    "Error!", JOptionPane.ERROR_MESSAGE);
        }
        return found;
    }
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        radioButtonGroup = new javax.swing.ButtonGroup();
        wonderQuizHeadingJLabel = new javax.swing.JLabel();
        gameProceedJPanel = new javax.swing.JPanel();
        addJButton = new javax.swing.JButton();
        editJButton = new javax.swing.JButton();
        deleteJButton = new javax.swing.JButton();
        exitJButton = new javax.swing.JButton();
        displayJPanel = new javax.swing.JPanel();
        worldWonderJLabel = new javax.swing.JLabel();
        worldWonderJTextField = new javax.swing.JTextField();
        countryJLabel = new javax.swing.JLabel();
        countryJTextField = new javax.swing.JTextField();
        populationJLabel = new javax.swing.JLabel();
        populationJTextField = new javax.swing.JTextField();
        capitalJLabel = new javax.swing.JLabel();
        capitalJTextField = new javax.swing.JTextField();
        areaJLabel = new javax.swing.JLabel();
        areaJTextField = new javax.swing.JTextField();
        currencyJLabel = new javax.swing.JLabel();
        currencyJTextField = new javax.swing.JTextField();
        worldWonderJScrollPane = new javax.swing.JScrollPane();
        wondersJList = new javax.swing.JList<>();
        wondersJMenuBar = new javax.swing.JMenuBar();
        fileJMenu = new javax.swing.JMenu();
        newJMenuItem = new javax.swing.JMenuItem();
        PrintFormJMenuItem = new javax.swing.JMenuItem();
        printJMenuItem = new javax.swing.JMenuItem();
        fileJSeparator = new javax.swing.JPopupMenu.Separator();
        exitJMenuItem = new javax.swing.JMenuItem();
        sortJMenu = new javax.swing.JMenu();
        nameJRadioButtonMenuItem = new javax.swing.JRadioButtonMenuItem();
        populationJRadioButtonMenuItem = new javax.swing.JRadioButtonMenuItem();
        dataJMenu = new javax.swing.JMenu();
        addJMenuItem = new javax.swing.JMenuItem();
        editJMenuItem = new javax.swing.JMenuItem();
        deleteJMenuItem = new javax.swing.JMenuItem();
        searchJMenuItem = new javax.swing.JMenuItem();
        countryDetailsJMenuItem = new javax.swing.JMenuItem();
        wonderDetailsJMenuItem = new javax.swing.JMenuItem();
        helpJMenu = new javax.swing.JMenu();
        aboutJMenuItem = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("World Wonder");
        setResizable(false);

        wonderQuizHeadingJLabel.setFont(new java.awt.Font("Tempus Sans ITC", 0, 36)); // NOI18N
        wonderQuizHeadingJLabel.setForeground(new java.awt.Color(0, 102, 102));
        wonderQuizHeadingJLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        wonderQuizHeadingJLabel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/UtilityImages/wonders Icon.jpg"))); // NOI18N
        wonderQuizHeadingJLabel.setText("World Wonders");
        wonderQuizHeadingJLabel.setToolTipText("The heading/ icon of the world wonders quiz");

        gameProceedJPanel.setForeground(new java.awt.Color(255, 255, 0));
        gameProceedJPanel.setLayout(new java.awt.GridLayout(1, 4, 0, 2));

        addJButton.setBackground(new java.awt.Color(255, 255, 153));
        addJButton.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        addJButton.setMnemonic('A');
        addJButton.setText("Add");
        addJButton.setToolTipText("Add a wonder");
        addJButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addJButtonActionPerformed(evt);
            }
        });
        gameProceedJPanel.add(addJButton);

        editJButton.setBackground(new java.awt.Color(255, 255, 102));
        editJButton.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        editJButton.setMnemonic('E');
        editJButton.setText("Edit");
        editJButton.setToolTipText("Edit a wonder");
        editJButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                editJButtonActionPerformed(evt);
            }
        });
        gameProceedJPanel.add(editJButton);

        deleteJButton.setBackground(new java.awt.Color(255, 255, 102));
        deleteJButton.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        deleteJButton.setMnemonic('D');
        deleteJButton.setText("Delete");
        deleteJButton.setToolTipText("Deletes a wonder");
        deleteJButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteJButtonActionPerformed(evt);
            }
        });
        gameProceedJPanel.add(deleteJButton);

        exitJButton.setBackground(new java.awt.Color(255, 255, 102));
        exitJButton.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        exitJButton.setMnemonic('E');
        exitJButton.setText("Exit");
        exitJButton.setToolTipText("quit the application");
        exitJButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                exitJButtonActionPerformed(evt);
            }
        });
        gameProceedJPanel.add(exitJButton);

        displayJPanel.setBackground(new java.awt.Color(240, 240, 240));
        displayJPanel.setBorder(javax.swing.BorderFactory.createCompoundBorder());
        displayJPanel.setPreferredSize(new java.awt.Dimension(50, 50));
        displayJPanel.setLayout(new java.awt.GridLayout(6, 2, 5, 5));

        worldWonderJLabel.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        worldWonderJLabel.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        worldWonderJLabel.setText("World Wonder:");
        worldWonderJLabel.setToolTipText("Name of world wonder");
        displayJPanel.add(worldWonderJLabel);

        worldWonderJTextField.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        worldWonderJTextField.setToolTipText("WorldWonder name");
        displayJPanel.add(worldWonderJTextField);

        countryJLabel.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        countryJLabel.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        countryJLabel.setText("Country:");
        countryJLabel.setToolTipText("name of country");
        displayJPanel.add(countryJLabel);

        countryJTextField.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        countryJTextField.setToolTipText("WorldWonder country");
        displayJPanel.add(countryJTextField);

        populationJLabel.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        populationJLabel.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        populationJLabel.setText("Population:");
        populationJLabel.setToolTipText("pupulation of the country");
        displayJPanel.add(populationJLabel);

        populationJTextField.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        populationJTextField.setToolTipText("population size in millions");
        displayJPanel.add(populationJTextField);

        capitalJLabel.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        capitalJLabel.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        capitalJLabel.setText("Capital:");
        capitalJLabel.setToolTipText("capital city of the country");
        displayJPanel.add(capitalJLabel);

        capitalJTextField.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        capitalJTextField.setToolTipText("WorldWonder capital city");
        displayJPanel.add(capitalJTextField);

        areaJLabel.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        areaJLabel.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        areaJLabel.setText("Area:");
        areaJLabel.setToolTipText("area accumulated");
        displayJPanel.add(areaJLabel);

        areaJTextField.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        areaJTextField.setToolTipText("area of the country in square miles");
        displayJPanel.add(areaJTextField);

        currencyJLabel.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        currencyJLabel.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        currencyJLabel.setText("Currency:");
        currencyJLabel.setToolTipText("the currency of the world wonder country");
        displayJPanel.add(currencyJLabel);

        currencyJTextField.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        currencyJTextField.setToolTipText("currency of the country");
        displayJPanel.add(currencyJTextField);

        wondersJList.setToolTipText("Wonders incredibles places names");
        wondersJList.addListSelectionListener(new javax.swing.event.ListSelectionListener() {
            public void valueChanged(javax.swing.event.ListSelectionEvent evt) {
                wondersJListValueChanged(evt);
            }
        });
        worldWonderJScrollPane.setViewportView(wondersJList);

        fileJMenu.setMnemonic('F');
        fileJMenu.setText("File");
        fileJMenu.setToolTipText("file menu containing (New: will open a new file, clear: will reset the form, print: will print the GUI, Exit: will exit the application)");

        newJMenuItem.setMnemonic('N');
        newJMenuItem.setText("New");
        newJMenuItem.setToolTipText("Open a new set of wonder file ");
        newJMenuItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                newJMenuItemActionPerformed(evt);
            }
        });
        fileJMenu.add(newJMenuItem);

        PrintFormJMenuItem.setText("Print");
        PrintFormJMenuItem.setToolTipText("print parts of the GUI form such as TextFields");
        PrintFormJMenuItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PrintMenuItemActionPerformed(evt);
            }
        });
        fileJMenu.add(PrintFormJMenuItem);

        printJMenuItem.setMnemonic('P');
        printJMenuItem.setText("PrintForm");
        printJMenuItem.setToolTipText("Print Form as GUI");
        printJMenuItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                printFormJMenuItemActionPerformed(evt);
            }
        });
        fileJMenu.add(printJMenuItem);
        fileJMenu.add(fileJSeparator);

        exitJMenuItem.setMnemonic('X');
        exitJMenuItem.setText("Exit");
        exitJMenuItem.setToolTipText("This will end the application");
        fileJMenu.add(exitJMenuItem);

        wondersJMenuBar.add(fileJMenu);

        sortJMenu.setMnemonic('S');
        sortJMenu.setText("Sort");
        sortJMenu.setToolTipText("sorts by the wonder or number of wonder population");

        radioButtonGroup.add(nameJRadioButtonMenuItem);
        nameJRadioButtonMenuItem.setMnemonic('N');
        nameJRadioButtonMenuItem.setSelected(true);
        nameJRadioButtonMenuItem.setText("By Wonder");
        nameJRadioButtonMenuItem.setToolTipText("sorts wonders by name");
        nameJRadioButtonMenuItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nameJRadioButtonMenuItemActionPerformed(evt);
            }
        });
        sortJMenu.add(nameJRadioButtonMenuItem);

        radioButtonGroup.add(populationJRadioButtonMenuItem);
        populationJRadioButtonMenuItem.setMnemonic('P');
        populationJRadioButtonMenuItem.setText("By Population");
        populationJRadioButtonMenuItem.setToolTipText("sorts worldWonder by population");
        populationJRadioButtonMenuItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                populationJRadioButtonMenuItemActionPerformed(evt);
            }
        });
        sortJMenu.add(populationJRadioButtonMenuItem);

        wondersJMenuBar.add(sortJMenu);

        dataJMenu.setMnemonic('D');
        dataJMenu.setText("Database management");
        dataJMenu.setToolTipText("This includes (Add, Edit, Delete, Search, Country Details and Wonders Details)");

        addJMenuItem.setMnemonic('A');
        addJMenuItem.setText("Add");
        addJMenuItem.setToolTipText("Add new  world wonder");
        addJMenuItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addJMenuItemActionPerformed(evt);
            }
        });
        dataJMenu.add(addJMenuItem);

        editJMenuItem.setMnemonic('E');
        editJMenuItem.setText("Edit");
        editJMenuItem.setToolTipText("Edit current world wonder");
        editJMenuItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                editJMenuItemActionPerformed(evt);
            }
        });
        dataJMenu.add(editJMenuItem);

        deleteJMenuItem.setMnemonic('t');
        deleteJMenuItem.setText("Delete");
        deleteJMenuItem.setToolTipText("Delete selected world wonder");
        deleteJMenuItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteJMenuItemActionPerformed(evt);
            }
        });
        dataJMenu.add(deleteJMenuItem);

        searchJMenuItem.setMnemonic('r');
        searchJMenuItem.setText("Search");
        searchJMenuItem.setToolTipText("Search for world wonder");
        searchJMenuItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchJMenuItemActionPerformed(evt);
            }
        });
        dataJMenu.add(searchJMenuItem);

        countryDetailsJMenuItem.setMnemonic('r');
        countryDetailsJMenuItem.setText("WonderDetails");
        countryDetailsJMenuItem.setToolTipText("Shows the wonder details");
        countryDetailsJMenuItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                countryDetailsJMenuItemActionPerformed(evt);
            }
        });
        dataJMenu.add(countryDetailsJMenuItem);

        wonderDetailsJMenuItem.setMnemonic('r');
        wonderDetailsJMenuItem.setText("CountryDetails");
        wonderDetailsJMenuItem.setToolTipText("Shows the country details");
        wonderDetailsJMenuItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                wonderDetailsJMenuItemActionPerformed(evt);
            }
        });
        dataJMenu.add(wonderDetailsJMenuItem);

        wondersJMenuBar.add(dataJMenu);

        helpJMenu.setMnemonic('H');
        helpJMenu.setText("Help");
        helpJMenu.setToolTipText("help contains(about: information to user about the world wonder)");

        aboutJMenuItem.setMnemonic('A');
        aboutJMenuItem.setText("About");
        aboutJMenuItem.setToolTipText("This will redirect user to the world wonder about form");
        aboutJMenuItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                aboutJMenuItemActionPerformed(evt);
            }
        });
        helpJMenu.add(aboutJMenuItem);

        wondersJMenuBar.add(helpJMenu);

        setJMenuBar(wondersJMenuBar);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(167, Short.MAX_VALUE)
                .addComponent(wonderQuizHeadingJLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 425, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(131, 131, 131))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(19, 19, 19)
                    .addComponent(gameProceedJPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 679, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(25, Short.MAX_VALUE)))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(296, 296, 296)
                    .addComponent(displayJPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 402, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(25, Short.MAX_VALUE)))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(worldWonderJScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 266, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(439, Short.MAX_VALUE)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(wonderQuizHeadingJLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(455, Short.MAX_VALUE))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                    .addContainerGap(446, Short.MAX_VALUE)
                    .addComponent(gameProceedJPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(16, 16, 16)))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(78, 78, 78)
                    .addComponent(displayJPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 342, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(99, Short.MAX_VALUE)))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(79, 79, 79)
                    .addComponent(worldWonderJScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 342, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(98, Short.MAX_VALUE)))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents
    
         
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       printFormJMenuItemActionPerformed()
     * Description  Event handler to print the for as a GUI. Calls the
     *              PrintUtilities class printComponent method.
     * @author      <i>Minassie Ghebremicael</i>
     * Date         5/22/2025
    *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void printFormJMenuItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_printFormJMenuItemActionPerformed
    
        PrintUtilities.printComponent(this);
    }//GEN-LAST:event_printFormJMenuItemActionPerformed
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * <pre>
     * Method       nameJRadioButtonMenuItemActionPerformed
     * Description  Call the displayWorldWOnder method to display wonder by
     *              name.
     * Date         5/22/2025  
     * @author      <i>Minassie Ghebremicael</i>
     * @param       evt java.awt.event.ActionEvent 
     * </pre>
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void nameJRadioButtonMenuItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nameJRadioButtonMenuItemActionPerformed
        //display wonder separated by name
        nameJRadioButtonMenuItem.setSelected(true);
        displayWorldWonder();
    }//GEN-LAST:event_nameJRadioButtonMenuItemActionPerformed
     /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * <pre>
     * Method       populationJRadioButtonMenuItemActionPerformed
     * Description  Call the displayWorldWOnder method to display country by
     *              population.
     * Date         5/22/2025  
     * @author      <i>Minassie Ghebremicael</i>
     * @param       evt java.awt.event.ActionEvent 
     * </pre>
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void populationJRadioButtonMenuItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_populationJRadioButtonMenuItemActionPerformed
        //display wonder separated by population
        populationJRadioButtonMenuItem.setSelected(true);
        displayWorldWonder();
    }//GEN-LAST:event_populationJRadioButtonMenuItemActionPerformed
     /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       addJMenuItemActionPerformed()
     * Description  Call addJMenuItemActionPerformed to add a new Wonder. 
     * @param       evt java.awt.event.ActionEvent
     * @author      <i>Minassie Ghebremicael</i>
     * Date         5/22/2025
    *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void addJMenuItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addJMenuItemActionPerformed
        //call the add JButton event handler to add wonders
        addJButtonActionPerformed(evt);
    }//GEN-LAST:event_addJMenuItemActionPerformed
      /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       editJMenuItemActionPerformed()
     * Description  Call editJMenuItemActionPerformed to edit a new Wonder. 
     * @param       evt java.awt.event.ActionEvent
     * @author      <i>Minassie Ghebremicael</i>
     * Date         5/22/2025
    *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void editJMenuItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_editJMenuItemActionPerformed
        //call the edit JButton event handler to edit wonders
        editJButtonActionPerformed(evt);
    }//GEN-LAST:event_editJMenuItemActionPerformed
     /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       deleteJMenuItemActionPerformed()
     * Description  Call deleteJMenuItemActionPerformed to delete a new Wonder. 
     * @param       evt java.awt.event.ActionEvent
     * @author      <i>Minassie Ghebremicael</i>
     * Date         5/22/2025
    *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void deleteJMenuItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteJMenuItemActionPerformed
        //call the delete JButton event handler to delete wonders
        deleteJButtonActionPerformed(evt);
    }//GEN-LAST:event_deleteJMenuItemActionPerformed
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    * <pre>
    * Method       searchJMenuItemActionPerformed()
    * Description  Event handler to search Player by first and last name and
    *              to display it. Calls searchPerson() to do the searching by
    *              sending the table primary key of personID. 
    * Date         5/22/2025  
    * @param       evt java.awt.event.ActionEvent
    * @author      <i>Minassie Ghebremicael</i>
    * </pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/              
    private void searchJMenuItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchJMenuItemActionPerformed
        String message = "Search Wonder Failed.";
        try
        {
            //input dialogue to retrieve partial wonder name
            String searchName = JOptionPane.showInputDialog(null, 
             "Please enter the name of the wonder", "Search"
             + " WorldWonder",JOptionPane.INFORMATION_MESSAGE);
            
            if((searchName != null) && (searchName.length() > 0))
            {
                WorldWonder foundDbWonder = searchWorldWonder(searchName); 
                if(foundDbWonder != null)
               {
                   display(foundDbWonder);
                    //initially the index of the wonder is set to -1
                    int wonderIndex = -1;
                    //get the size of the wonderJList
                    int size = wondersJList.getModel().getSize();
                     //loop to max wonderJLst size
                    for (int i = 0; i < size; i++) {
                        //get wonder
                        String wonder = wondersJList.getModel().getElementAt(
                                i);
                        //JList name is found in the database then set index
                        if (wonder.equalsIgnoreCase(foundDbWonder.
                                getName())) {
                            wonderIndex = i;
                            break;  //loop ends
                        }
                    }

                    if (wonderIndex != -1)
                    {
                        //set index in WondersJList
                        wondersJList.setSelectedIndex(wonderIndex);
                        wondersJList.ensureIndexIsVisible(wonderIndex);
                    }
                }
                else
                {   //if not found
                   JOptionPane.showMessageDialog(null,"Error:" +
                   searchName + " is not in the database !"); 
                }
            }
        }
         catch(Exception exp)
        {
            //catch errors
            JOptionPane.showMessageDialog(null, message + "\n"
                    + "There is error in executing the input!", 
                    "Input Error",
                    JOptionPane.WARNING_MESSAGE);            
        }
    }//GEN-LAST:event_searchJMenuItemActionPerformed
     /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
      * <pre>
     * Method       countryDetailsJMenuItemActionPerformed()
     * Description  Print the contents of the wonder and coutry in GUI form.
     * Date         5/22/2025
     * @param       evt java.awt.event.ActionEvent
     * @author      <i>Minassie Ghebremicael</i>
     * </pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void countryDetailsJMenuItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_countryDetailsJMenuItemActionPerformed
         int index = wondersJList.getSelectedIndex();
         if(index >= 0)
         {
              String wonderName = wondersJList.getSelectedValue();
              WorldWonder wonder = searchWorldWonder(wonderName);
             WonderDetails playerDetailsGUI = new WonderDetails(
                      wonder);
              playerDetailsGUI.setVisible(true);       
         }
    }//GEN-LAST:event_countryDetailsJMenuItemActionPerformed
     /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
      * <pre>
     * Method       wonderDetailsJMenuItemActionPerformed()
     * Description  Print the contents of the wonder in GUI form.
     * Date         5/22/2025
     * @param       evt java.awt.event.ActionEvent
     * @author      <i>Minassie Ghebremicael</i>
     * </pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void wonderDetailsJMenuItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_wonderDetailsJMenuItemActionPerformed
         int index = wondersJList.getSelectedIndex();
         if(index >= 0)
         {
              String wonderName = wondersJList.getSelectedValue();
              WorldWonder wonder = searchWorldWonder(wonderName);
              CountryDetails playerDetailsGUI = new CountryDetails(
                      wonder);
              playerDetailsGUI.setVisible(true);       
         }
    }//GEN-LAST:event_wonderDetailsJMenuItemActionPerformed
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       editJButtonActionPerformed()
     * Description  Edit the displayed wonder. 
     * @param       evt java.awt.event.ActionEvent
     * @author      <i>Minassie Ghebremicael</i>
     * Date         5/22/2025
    *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void editJButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_editJButtonActionPerformed
        String message = "WorldWonder not edited.";  //error message
        try
        {   
            //get the name from the TextField
            String name = worldWonderJTextField.getText(); 
            myWonder = searchWorldWonder(name); //check name for database

            //use the same form for editing
            Edit myEditForm = new Edit(myWonder);
            myEditForm.setVisible(true);
            
            //get WorldWonder Object
            WorldWonder editWonder = myEditForm.getEditWonder();

            if(editWonder != null && !exists(editWonder))
            {
                //update edited Wonders to DB
                myWonder.setName(editWonder.getName());
                myWonder.setCountry(editWonder.getCountry());
                myWonder.setPopulation(editWonder.getPopulation());
                myWonder.setCapital(editWonder.getCapital());
                myWonder.setArea(editWonder.getArea());
                myWonder.setCurrency(editWonder.getCurrency());
                myWonder.setDescription(editWonder.getDescription());

                //Make connections to AddressBook DB
                String url = DB_URL;      //"jdbc:mysql://localhost/test"
                String user = USER;       //"root"
                String password = PASS;   //"admin"
                Connection con = DriverManager.getConnection(url, user,
                    password);
                String updateSQL = "UPDATE " + tableName + " SET " +
                "Name = ?, Country = ?, Population = ?, Capital = ?, Area = ?,"
                + " Currency = ?, Description = ? WHERE Name = ?";
                PreparedStatement pstmt = con.prepareStatement(updateSQL);

                pstmt.setString(1, myWonder.getName());
                pstmt.setString(2, myWonder.getCountry());
                pstmt.setDouble(3, myWonder.getPopulation());
                pstmt.setString(4, myWonder.getCapital());
                pstmt.setDouble(5, myWonder.getArea());
                pstmt.setString(6, myWonder.getCurrency());
                pstmt.setString(7, myWonder.getDescription());
                // original name as identifier
                pstmt.setString(8, name);  
                System.out.println("mywonder1 :" + myWonder.getName());
                String newWonder = myWonder.getName();

                int rowsUpdated = pstmt.executeUpdate();
                if (rowsUpdated > 0)
                {
                   displayWorldWonder();
                   display(myWonder);
                   //initially the index of the wonder is set to -1
                   int wonderIndex = -1;
                   //ListModel<WorldWonder> model = wondersJList.getModel();
                   //get the size of the wonderJList
                   int size = wondersJList.getModel().getSize();
                     //loop to max wonderJLst size
                   for (int i = 0; i < size; i++) 
                   {
                       //get wonder
                       String wonder = wondersJList.getModel().getElementAt(
                                i);
                       //JList name is found in the database then set index
                       if (wonder.equalsIgnoreCase(newWonder)) 
                       {
                           wonderIndex = i;
                           break;  //loop ends
                        }
                    }
                    if (wonderIndex != -1)
                    {
                        //set index in WondersJList
                        wondersJList.setSelectedIndex(wonderIndex);
                        wondersJList.ensureIndexIsVisible(wonderIndex);
                    }
                     
                }
                pstmt.close();
                con.close();
            }
            else
            {
                // show error message
                JOptionPane.showMessageDialog(null, message,
                    "Error!", JOptionPane.ERROR_MESSAGE);
            }
        }
        catch(SQLException exp)
        {
            // show error message
            JOptionPane.showMessageDialog(null, message,
                "Error!", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_editJButtonActionPerformed
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       deleteJButtonActionPerformed()
     * Description  Delete the displayed wonder. 
     * @param       evt java.awt.event.ActionEvent
     * @author      <i>Minassie Ghebremicael</i>
     * Date         5/22/2025
    *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void deleteJButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteJButtonActionPerformed
        //Get the deleted wonder
        String name = worldWonderJTextField.getText();
        //check if it is in the database
        WorldWonder wonderToDelete = searchWorldWonder(name);
        //determine if the user still wants to delete the dancer
        int result = JOptionPane.showConfirmDialog(null, "Are you"
            + " sure want to delete " + wonderToDelete.getName()
            + " " + wonderToDelete.getCountry() + "?", "delete wonder",
            JOptionPane.YES_NO_CANCEL_OPTION);
        if(result == JOptionPane.YES_OPTION)
        {
            //remove the wonder from the DB & update DB
            try
            {
                String url = DB_URL;    //"jdbc:mysql://localhost/test";
                String user = USER;   //"root"
                String password = PASS;  //"admin"
                //make connection to MySQL
                Connection conn = DriverManager.getConnection(url, user,
                    password);

                //set the wonder information
                String query = "DELETE FROM " + tableName + " WHERE name = ?";
                PreparedStatement pstmt = conn.prepareStatement(query);
                
                //set the the wonder name for deletion 
                pstmt.setString(1, name);
                //execute the preparedStatement
                 int rowsToDeleted = pstmt.executeUpdate(); 

                if (rowsToDeleted > 0)   //if rows are affected then delete
                {
                    JOptionPane.showMessageDialog(null, 
                            "Wonder deleted successfully.");
                } else {
                    JOptionPane.showMessageDialog(null, 
                            "Wonder not found with that name.");
                }
                displayWorldWonder();
                pstmt.close();
                conn.close();
            }
            catch(SQLException exp)
            {
                // error message
                JOptionPane.showMessageDialog(null, "Error"
                    + " deleting", "Error",
                    JOptionPane.WARNING_MESSAGE);
            }
        }
    }//GEN-LAST:event_deleteJButtonActionPerformed
                                                                  
     /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * <pre>
     * Method       wondersJListValueChanged
     * Description  It fires everytime a new wonder is selected in JList. calls
     *              showWorldWonders method with found index 
     * Date         5/22/2025  
     * @author      <i>Minassie Ghebremicael</i>
     * @param       evt java.awt.event.ActionEvent 
     * </pre>
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void wondersJListValueChanged(javax.swing.event.ListSelectionEvent evt) {//GEN-FIRST:event_wondersJListValueChanged
         try
        {
            int index = wondersJList.getSelectedIndex();
            if(index == -1) //nothing selected
            {
                index = 0; //select first
            }
            wondersJList.setSelectedIndex(index);
            String name = wondersJList.getSelectedValue().toString();
            if(name != null || name != "")
            {
                WorldWonder selectedWorldWonder = searchWorldWonder(name);
                display(selectedWorldWonder);
            }
        }
        catch(Exception exp)
        {            
            // show error message
            JOptionPane.showMessageDialog(null, "Error in"
            + "selecting the wondersJList","Error!",
            JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_wondersJListValueChanged
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       addJButtonActionPerformed()
     * Description  Add a new Wonder. 
     * @param       evt java.awt.event.ActionEvent
     * @author      <i>Minassie Ghebremicael</i>
     * Date         5/22/2025
    *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void addJButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addJButtonActionPerformed
        String message = "Wonder not added.";   //error message
        try
        {  
            //instatiate AddWorldWonder
           Add myAddForm = new Add(this, true);
           myAddForm.setVisible(true);
           //Get the new WorldWonder           
           WorldWonder newWonder = myAddForm.getAddWonder();
           if(newWonder != null && !exists(newWonder))
           {
               //add new WorldWonder to arrayllist and DB
                String url = DB_URL;
                String user = USER;
                String password = PASS;
                Connection con = DriverManager.getConnection(url, user,
                        password); 
                String insertData = "INSERT INTO " + tableName + " (name,"
                + " country, population, capital, area, currency, description)"
                        + " VALUES (?, ?, ?, ?, ?, ?, ?)";
                PreparedStatement pstmt = con.prepareStatement(insertData);
                pstmt.setString(1, newWonder.getName());
                pstmt.setString(2, newWonder.getCountry());
                pstmt.setDouble(3, newWonder.getPopulation());
                pstmt.setString(4, newWonder.getCapital());
                pstmt.setDouble(5, newWonder.getArea());
                 pstmt.setString(6, newWonder.getCurrency());
                pstmt.setString(7, newWonder.getDescription());
                pstmt.executeUpdate();
                
                displayWorldWonder();
                display(newWonder);
                 //initially the index of the wonder is set to -1
                int wonderIndex = -1;
                //get the size of the wonderJList
                int size = wondersJList.getModel().getSize();
                //loop to max wonderJList size
                for (int i = 0; i < size; i++)
                {
                    //get wonder
                    String wonder = wondersJList.getModel().getElementAt(
                               i);
                    //JList name is found in the database then set index
                    if (wonder.equalsIgnoreCase(newWonder.
                             getName()))
                    {
                        wonderIndex = i;
                        break;  //loop ends
                    }
                }

                if (wonderIndex != -1)
                {
                    //set index in WondersJList
                    wondersJList.setSelectedIndex(wonderIndex);
                    wondersJList.ensureIndexIsVisible(wonderIndex);
                }
                pstmt.close();
                con.close();
           }
           else
           {
               message = "Wonder not added";
               display(newWonder);
               throw new NullPointerException(); 
           }
           
        }
        catch(NullPointerException exp)
        {
            JOptionPane.showMessageDialog(null, message, 
                    "Input Error",
                    JOptionPane.WARNING_MESSAGE);            
        }
        catch(SQLException exp)
        {
            JOptionPane.showMessageDialog(null, 
                    "Error updating to database", 
                    "Error!", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_addJButtonActionPerformed
    
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       aboutJMenuItemActionPerformed()
     * Description  Create an About form and show it. 
     * @param       evt java.awt.event.KeyEvent
     * @author      <i>Minassie Ghebremicael</i>
     * Date         5/22/2025
    *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void aboutJMenuItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_aboutJMenuItemActionPerformed
         About aboutWindow = new About(this, true);
         aboutWindow.setVisible(true);
    }//GEN-LAST:event_aboutJMenuItemActionPerformed
     /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       exitJButtonActionPerformed()
     * Description  Event handler to end the application.
     * @author      <i>Minassie Ghebremicael</i>
     * Date         5/22/2025    
    *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void exitJButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exitJButtonActionPerformed
        System.exit(0); //quit the application
    }//GEN-LAST:event_exitJButtonActionPerformed
     /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    * <pre>
    * Method       newJMenuItemActionPerformed
    * Description  Event handler to chose a separate file of Players.
    * Date         5/22/2025
    * @param       evt java.awt.event.ActionEvent
    * @author      <i>Minassie Ghebremicael</i>
    * </pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void newJMenuItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_newJMenuItemActionPerformed
       JFileChooser fileJFileChooser = new JFileChooser(
               "src/WondersData");
       FileNameExtensionFilter filter = new FileNameExtensionFilter(
               "Txt Files", "txt"); 
       fileJFileChooser.setFileFilter(filter);
       int returnVal = fileJFileChooser.showOpenDialog(this);
       if (returnVal == JFileChooser.APPROVE_OPTION)
       {
           File file = fileJFileChooser.getSelectedFile();
           String fileName = file.getName().toLowerCase();
           tableName = fileName.substring(0, fileName.
                   lastIndexOf("."));
           displayWorldWonder(); //redisplay wonder
       }
       else
       {
          System.out.println("File access cancelled by the user"); 
       }
    }//GEN-LAST:event_newJMenuItemActionPerformed
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * <pre>
     * Method       printJMenuActionPerformed()
     * Description  Print details of wonder in the JTextFields.
     * Date         5/22/2025  
     * @param       evt java.awt.event.ActionEvent
     * @author      <i>Minassie Ghebremicael</i>
     * </pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void PrintMenuItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PrintMenuItemActionPerformed
         // print content of the JTextArea
        JTextArea wonderInfo = new JTextArea();
        String wonderName = worldWonderJTextField.getText();
        String country = countryJTextField.getText();
        String population = populationJTextField.getText();
        String capital = capitalJTextField.getText();
        String area = areaJTextField.getText();
        String currency = currencyJTextField.getText();
        StringBuffer output = new StringBuffer();
        output.append("\nWonderName: " + wonderName + "\n"
                + "Country: " + country + "\n"
                + "Population in millions: " + population + "\n"
                + "Capital: " + capital + "\n"
                + "Area in square miles: " + area + "\n"
                + "Currency: " + currency + "\n"
        );
        wonderInfo.setText(output.toString());
       try 
       {
           wonderInfo.print();
       }
       catch(PrinterException ex)
       {
               // show error message on a dialog box  
          JOptionPane.showMessageDialog(null,
         "World Wonder can not be printed" ,"Print Error",
           JOptionPane.ERROR_MESSAGE);   
       }
    }//GEN-LAST:event_PrintMenuItemActionPerformed
    
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    *<pre>
     * Method       main()
     * Description  Displays splash screen and the main Address Book DB GUI 
     *              form.
     * @param       args are the command line strings
     * @author      <i>Minassie Ghebremicael</i>
     * Date         5/22/2025
     *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public static void main(String args[]) {
        // Show splash screen
        Splash mySplash = new Splash(4000);     // duration = 4 seconds
        mySplash.showSplash();                  // show splash screen   
        /* Create and display the form */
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
            java.util.logging.Logger.getLogger(WorldWonderGUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(WorldWonderGUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(WorldWonderGUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(WorldWonderGUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
    
         
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new WorldWonderGUI().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuItem PrintFormJMenuItem;
    private javax.swing.JMenuItem aboutJMenuItem;
    private javax.swing.JButton addJButton;
    private javax.swing.JMenuItem addJMenuItem;
    private javax.swing.JLabel areaJLabel;
    private javax.swing.JTextField areaJTextField;
    private javax.swing.JLabel capitalJLabel;
    private javax.swing.JTextField capitalJTextField;
    private javax.swing.JMenuItem countryDetailsJMenuItem;
    private javax.swing.JLabel countryJLabel;
    private javax.swing.JTextField countryJTextField;
    private javax.swing.JLabel currencyJLabel;
    private javax.swing.JTextField currencyJTextField;
    private javax.swing.JMenu dataJMenu;
    private javax.swing.JButton deleteJButton;
    private javax.swing.JMenuItem deleteJMenuItem;
    private javax.swing.JPanel displayJPanel;
    private javax.swing.JButton editJButton;
    private javax.swing.JMenuItem editJMenuItem;
    private javax.swing.JButton exitJButton;
    private javax.swing.JMenuItem exitJMenuItem;
    private javax.swing.JMenu fileJMenu;
    private javax.swing.JPopupMenu.Separator fileJSeparator;
    private javax.swing.JPanel gameProceedJPanel;
    private javax.swing.JMenu helpJMenu;
    private javax.swing.JRadioButtonMenuItem nameJRadioButtonMenuItem;
    private javax.swing.JMenuItem newJMenuItem;
    private javax.swing.JLabel populationJLabel;
    private javax.swing.JRadioButtonMenuItem populationJRadioButtonMenuItem;
    private javax.swing.JTextField populationJTextField;
    private javax.swing.JMenuItem printJMenuItem;
    private javax.swing.ButtonGroup radioButtonGroup;
    private javax.swing.JMenuItem searchJMenuItem;
    private javax.swing.JMenu sortJMenu;
    private javax.swing.JMenuItem wonderDetailsJMenuItem;
    private javax.swing.JLabel wonderQuizHeadingJLabel;
    private javax.swing.JList<String> wondersJList;
    private javax.swing.JMenuBar wondersJMenuBar;
    private javax.swing.JLabel worldWonderJLabel;
    private javax.swing.JScrollPane worldWonderJScrollPane;
    private javax.swing.JTextField worldWonderJTextField;
    // End of variables declaration//GEN-END:variables
}
