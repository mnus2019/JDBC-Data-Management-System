
package JDBCWondersJava;
/**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
 *<pre>
 * Interface    MSQLConnection.java
 * Description  An interface representing the connections constants needed for
 *              the Address Book Application.
 * Platform     JDK 20; NetBeans IDE 17; PC Windows 11
 * Course       CS 143
 * Hour         3 hr and 22 minutes
 * Date         5/22/2025
 * @author	<i>Minassie Ghebremicael</i>
 * @version 	%1% %2%
 * @see     	javax.swing.JFrame
 * @see         java.awt.Toolkit 
 *</pre>
 *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
public interface MySQLConnection 
{
    public static final String DB_URL = "jdbc:mysql://localhost:3306/wonders";
    public static final String USER = "root";
    public static final String PASS = "minassie";    
    public static final String MYSQL_DRIVER = "com.mysql.cj.jdbc.Driver";    
}
    


