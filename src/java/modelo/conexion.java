package modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.time.Clock;
import javax.swing.JOptionPane;
/**
 *
 * @author leonardo moreno
 */
public class conexion {
    public String database = "ingweb";
    public String url ="jdbc:mysql://localhost:3306/"+database;
    public String usuario ="root";
    public String passwd ="";
    
    public conexion(){
        
    }
    
    public Connection Conectar(){
        
        Connection link= null;
        try {
            Class.forName("org.gjt.mm.mysql.Driver");
            link = (Connection)DriverManager.getConnection(url,usuario,passwd);
            System.out.println(link);
        } catch (Exception e) {
            JOptionPane.showConfirmDialog(null, e);
        }
        return link;
    }
}
