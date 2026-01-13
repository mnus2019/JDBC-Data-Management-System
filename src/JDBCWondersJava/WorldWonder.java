
package JDBCWondersJava;

import java.io.Serializable;
import java.util.Objects;

/**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
 * <pre>
 * Class        WorldWonder.java
 * Description  A class representing the WOrlwWonder object with name and 
 *              country in it and implements comparable interface.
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
public class WorldWonder implements Serializable, Comparable 
{
    //World Wonder object has a name, country, population, capital, area and 
    // description fields
    private String name;
    private String country;
    private double population;
    private String capital;
    private double area;
    private String currency;
    private String description;
    
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * <pre>
     * Constructor  WorldWonder()-default constructor
     * Description  Initialize the fields with default value.
     * Date         5/22/2025   
     * @author      <i>Minassie Ghebremicael</i>
     * </pre>
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public WorldWonder()
    {
        this(null, null, 0, null, 0, 
                null, null);
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * <pre>
     * Constructor  WorldWonder()
     * Description  create an instance of worldWonder. set the default values 
     *              for all fields.
     * Date         5/22/2025 
     * @param       name--String
     * @param       country--String
     * @param       population--double
     * @param       capital--String
     * @param       area--String
     * @param       currency--String
     * @param       description--String
     * @author      <i>Minassie Ghebremicael</i>
     * </pre>
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public WorldWonder(String name, String country, double population, 
            String capital, double area, String currency, String description)
    {
        this.name = name;
        this.country = country;
        this.population = population;
        this.capital = capital;
        this.area = area;
        this.currency = currency;
        this.description = description;
    }
     /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * <pre>
     * Method       getCountry
     * Description  Get the country of the World Wonder.
     * Date         5/22/2025  
     * @return      String country
     * @author      <i>Minassie Ghebremicael</i>
     * </pre>
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public String getCountry() 
    {
        return country;
    }
     /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * <pre>
     * Method       setCountry
     * Description  set the country of the World Wonder.
     * Date         5/22/2025  
     * @param       country String
     * @author      <i>Minassie Ghebremicael</i>
     * </pre>
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public void setCountry(String country)
    {
        this.country = country;
    }
    
     /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * <pre>
     * Method       getName
     * Description  Get the name of the WorldWonder object.
     * Date         5/22/2025  
     * @return      String
     * @author      <i>Minassie Ghebremicael</i>
     * </pre>
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public String getName() 
    {
        return name;
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * <pre>
     * Method       setName
     * Description  Set the name of the WorldWonder object.
     * Date         5/22/2025  
     * @param       name String
     * @author      <i>Minassie Ghebremicael</i>
     * </pre>
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public void setName(String name) 
    {
        this.name = name;
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * <pre>
     * Method       getPopulation
     * Description  Get the population of the WorldWonder object.
     * Date         5/22/2025  
     * @return      double
     * @author      <i>Minassie Ghebremicael</i>
     * </pre>
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public double getPopulation() {
        return population;
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * <pre>
     * Method       setPopulation
     * Description  Set the population of the WorldWonder object.
     * Date         5/22/2025  
     * @param       population--double
     * @author      <i>Minassie Ghebremicael</i>
     * </pre>
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public void setPopulation(double population) {
        this.population = population;
    }
     /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * <pre>
     * Method       getCapital
     * Description  Get the capital of the WorldWonder object.
     * Date         5/22/2025  
     * @return      String
     * @author      <i>Minassie Ghebremicael</i>
     * </pre>
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public String getCapital() {
        return capital;
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * <pre>
     * Method       setCapital
     * Description  Set the capital of the WorldWonder object.
     * Date         5/22/2025  
     * @param       capital--String
     * @author      <i>Minassie Ghebremicael</i>
     * </pre>
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public void setCapital(String capital) {
        this.capital = capital;
    }
     /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * <pre>
     * Method       getArea
     * Description  Get the area of the WorldWonder object.
     * Date         5/22/2025  
     * @return      String
     * @author      <i>Minassie Ghebremicael</i>
     * </pre>
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public double getArea() {
        return area;
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * <pre>
     * Method       setArea
     * Description  Set the area of the WorldWonder object.
     * Date         5/22/2025  
     * @param       area--double
     * @author      <i>Minassie Ghebremicael</i>
     * </pre>
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public void setArea(double area) {
        this.area = area;
    }
     /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * <pre>
     * Method       getCurrency
     * Description  Get the currency of the WorldWonder object.
     * Date         5/22/2025  
     * @return      String
     * @author      <i>Minassie Ghebremicael</i>
     * </pre>
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public String getCurrency() {
        return currency;
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * <pre>
     * Method       setCurrency
     * Description  Set the currency of the WorldWonder object.
     * Date         5/22/2025  
     * @param       currency--String
     * @author      <i>Minassie Ghebremicael</i>
     * </pre>
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public void setCurrency(String currency) {
        this.currency = currency;
    }
     /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * <pre>
     * Method       getDescription
     * Description  Get the description of the WorldWonder object.
     * Date         5/22/2025  
     * @return      String
     * @author      <i>Minassie Ghebremicael</i>
     * </pre>
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public String getDescription() {
        return description;
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * <pre>
     * Method       setDescription
     * Description  Set the description of the WorldWonder object.
     * Date         5/22/2025  
     * @param       description--String
     * @author      <i>Minassie Ghebremicael</i>
     * </pre>
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public void setDescription(String description) {
        this.description = description;
    }    
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * <pre>
     * Method       hashCode
     * Description  Overridden method to hash code for the WorldWonder object. 
     * Date         5/22/2025  
     * @return      int
     * @author      <i>Minassie Ghebremicael</i>
     * </pre>
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    @Override
    public int hashCode() {
        int hash = 5;
        hash = 41 * hash + Objects.hashCode(this.name);
        hash = 41 * hash + Objects.hashCode(this.country);
        return hash;
    }
     /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * <pre>
     * Method       equals
     * Description  Overridden method to check equality between WorldWOnder's..
     * Date         5/22/2025  
     * @return      Boolean
     * @param       obj Object
     * @author      <i>Minassie Ghebremicael</i>
     * </pre>
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final WorldWonder other = (WorldWonder) obj;
        if (!Objects.equals(this.name, other.name)) {
            return false;
        }
        return Objects.equals(this.country, other.country);
    } 
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * Method       toString
     * Description  Returns the WorldWonder's String representation of the name,
     *              country, population, capital, area, currency and 
     *              description.  
     * Date         5/22/2025
     * @author      <i>Minassie Ghebremicael</i>
     * @return      String
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    @Override
    public String toString() {
        return "WorldWonder{" + "wonderName = " + name + ", country = " +
        country + ", population = " + population + ", capital = " + capital +
                ", area = " + area + ", currency = " + currency +
                ", description = " + description + '}';
    }    
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     * <pre>
     * Method       compareTo
     * Description  Method compares the names of other world Wonder with this 
     *              Object. Two wonders can't have same name.
     * Date         5/22/2025  
     * @param       obj Object
     * @return      int
     * @author      <i>Minassie Ghebremicael</i>
     * </pre>
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    @Override    
    public int compareTo(Object obj)
    {
        return this.getName().compareToIgnoreCase(((WorldWonder)obj).
                getName());
    }

}
