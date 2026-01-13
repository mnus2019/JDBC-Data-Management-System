
package JDBCWondersJava;
//
//import static Lab5.MySQLConnection.DB_URL;
//import static Lab5.MySQLConnection.PASS;
//import static Lab5.MySQLConnection.USER;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.StringTokenizer;
import javax.swing.JOptionPane;

/**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
*<pre>
 * Class        CreateAddressBookDB.java
 * Description  A class representing 
 * Platform     JDK 20; NetBeans IDE 17; PC Windows 11
 * Course       CS 143
 * Hourse       3 hours and 17 minutes
 * Date         5/22/2025
 * @author	<i>Minassie Ghebremicael</i>
 * @version 	%1% %2%
 * @see     	javax.swing.JFrame
 * @see         java.awt.Toolkit 
 *</pre>
 *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
public class CreateWondersDB implements MySQLConnection
{
    private static  final String WONDERS_TEXT_FILE = "src/WondersData/"
            + "Wonders2.txt";
    private static final ArrayList<WorldWonder> wonder = new 
        ArrayList<WorldWonder>();
    private WorldWonder myWonder = new WorldWonder();
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    *<pre>
     * Method       main()
     * Description  Reads data from external file, creates the AddressBook 
     *              table.
     * @param       args are the command line strings
     * @author      <i>Minassie Ghebremicael</i>
     * Date         5/22/2025
     *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public static void main(String[] args) 
    {
         try
        { 
            String tableName = "Wonders2";
            //read from text file and fill ArrayList
            readFromTextFile(WONDERS_TEXT_FILE);
            String url = DB_URL;    //"jdbc:mysql://localhost/test";
            String user = USER;   //"root"
            String password = PASS;  //"admin"
            //make connection to MySQL DB
            Connection con = DriverManager.getConnection(url, user, password);
            Statement stmt = con.createStatement(ResultSet.
                     TYPE_SCROLL_INSENSITIVE,ResultSet.
                             CONCUR_READ_ONLY); 
            DatabaseMetaData dbm = con.getMetaData();
            ResultSet table;
            //check to see if the Labels already exist
            table = dbm.getTables(null, null, 
                    tableName, null);
            if(table.next())
            {
                //the table exists so kill it to re-make 
                stmt.executeUpdate("DROP TABLE " + tableName);
            }
            //create table wonders             
            stmt.executeUpdate("CREATE TABLE " + tableName + " (Name"
            + " VARCHAR(40), Country VARCHAR(40), Population DECIMAL(6, 2),"
            + " Capital VARCHAR(50), Area DECIMAL(12, 1), Currency VARCHAR(50),"
            + " Description VARCHAR(4000), PRIMARY KEY (Name))");
            
            for(int i = 0; i < wonder.size(); i++)
            {
                stmt.executeUpdate(
                "INSERT INTO " + tableName + " VALUES("
                + "'" + wonder.get(i).getName() + "',"
                + "'" + wonder.get(i).getCountry() + "',"
                + wonder.get(i).getPopulation() + ","
                + "'" + wonder.get(i).getCapital() + "',"
                + wonder.get(i).getArea() + ", "        
                + "'" + wonder.get(i).getCurrency() + "',"
                + "'" + wonder.get(i).getDescription() + "')");
            }
            stmt.close();
        }
        catch(SQLException exp)
        {
            JOptionPane.showMessageDialog(null, 
                    "SQL error","SQL Error!",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
     
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       readFromTextFile()
     * Description  Reads text file and creates an arraylist with persons.
     * Date:        5/22/2025
     * @author      <i>Minassie Ghebremicael</i>
     * @param       textFile String
     *</pre>
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private static void readFromTextFile(String textFile)
    {
         try
        { 
            FileReader fReader = new FileReader(textFile);
            BufferedReader input = new  BufferedReader(fReader);
            String line = input.readLine();  //read the  first line
            while(line != null)
            {
                WorldWonder tempWorldWonder = new WorldWonder();
                StringTokenizer token = new StringTokenizer(line, "|");
                while(token.hasMoreElements())
                {
                    tempWorldWonder.setName(token.nextToken());
                    tempWorldWonder.setCountry(token.nextToken());
                    tempWorldWonder.setPopulation(Float.parseFloat(
                            token.nextToken()));
                    tempWorldWonder.setCapital(token.nextToken());
                    tempWorldWonder.setArea(Float.parseFloat(
                            token.nextToken()));
                    tempWorldWonder.setCurrency(token.nextToken());
                    tempWorldWonder.setDescription(token.nextToken());
                }
                //add WorldWonder to the arrayList
                wonder.add(tempWorldWonder);  
                line = input.readLine();
            }
            input.close();    //close the BufferedReader
        }
        catch(FileNotFoundException fnfexp)
        {
            JOptionPane.showMessageDialog(null, 
                    "Input error -- File not found.",
                    "File Not Found Error!", 
                    JOptionPane.ERROR_MESSAGE);
        }
        catch(IOException | NumberFormatException exp)
        {
            JOptionPane.showMessageDialog(null, 
                    "Input error -- File could not be read.",
                    "File Read Error!", 
                    JOptionPane.ERROR_MESSAGE);
        }
    }
  }
    


