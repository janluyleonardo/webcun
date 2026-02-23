package modelo;

import java.io.*;
import static java.lang.System.out;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

/**
 *
 * @author leonardo moreno
 */
public class modeloRegistro {

    public List<Registro> getRegistro() throws Exception {
        List<Registro> reg = new ArrayList<>();

        Connection a = null;
        Statement s = null;
        ResultSet rs = null;
        conexion b = new conexion();
        a = b.Conectar();

        String sql = "SELECT * FROM registro";
        s = a.createStatement();
        rs = s.executeQuery(sql);

        while (rs.next()) {
            String id = rs.getString("ID");
            String nombre = rs.getString("NOMBRE");
            String apellido = rs.getString("APELLIDO");
            String tipoDoc = rs.getString("TIPO_DOC");
            String numDoc = rs.getString("NUM_DOC");
            String genero = rs.getString("GENERO");
            String fecNacido = rs.getString("FEC_NACIDO");
            String ciudad = rs.getString("CIUDAD");

            Registro p = new Registro(id, nombre, apellido, tipoDoc, numDoc, genero, fecNacido, ciudad, 
                                      null, null, null, null, null, null, null, null, null, null, null, 
                                      null, null,null);
            reg.add(p);
        }
        return reg;
    }

    public void insertarNuevo(Registro nuevoRegistro) {

        Connection a = null;
        conexion b = new conexion();
        a = b.Conectar();
        String sql = "INSERT INTO registro ("
                + "NOMBRE,APELLIDO,TIPO_DOC,NUM_DOC,GENERO,FEC_NACIDO,CIUDAD,DIRECCION,TELEFONO,"
                + "EMAIL,EPS,ARL,PENSIONES,NOM_CONT_UNO,TELUNO_CONTUNO, TELDOS_CONTUNO,PARENTESCO_UNO,NOM_CONT_DOS"
                + "TELUNO_CONTDOS, TELDOS_CONTDOS, PARENTESCO_DOS)"
                + "values "
                + "(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        try {
            PreparedStatement ps = a.prepareStatement(sql);
            ps.setString(1, nuevoRegistro.getNombre());
            ps.setString(2, nuevoRegistro.getApellido());
            ps.setString(3, nuevoRegistro.gettipoDoc());
            ps.setString(4, nuevoRegistro.getnumDoc());
            ps.setString(5, nuevoRegistro.getgenero());
            ps.setString(6, nuevoRegistro.getfecNacido());
            ps.setString(7, nuevoRegistro.getCiudad());
            ps.setString(8, nuevoRegistro.getDireccion());
            ps.setString(9, nuevoRegistro.getTelefono());
            ps.setString(10, nuevoRegistro.getEmail());
            ps.setString(11, nuevoRegistro.getEPS());
            ps.setString(12, nuevoRegistro.getARL());
            ps.setString(13, nuevoRegistro.getPensiones());
            ps.setString(14, nuevoRegistro.getNomContUno());
            ps.setString(15, nuevoRegistro.getTelUnoContUno());
            ps.setString(16, nuevoRegistro.getTelDosContUno());
            ps.setString(17, nuevoRegistro.getParentescoUno());
            ps.setString(18, nuevoRegistro.getNomContDos());
            ps.setString(18, nuevoRegistro.getTelUnoContDos());
            ps.setString(20, nuevoRegistro.getTelDosContDos());
            ps.setString(21, nuevoRegistro.getParentescoDos());

            ps.execute();
        } catch (SQLException ex) {
            Logger.getLogger(modeloRegistro.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public Registro getRegistro(String cod_ed) {

        String c = cod_ed;
        Registro r = null;
        Connection a = null;
        conexion b = new conexion();
        a = b.Conectar();
        String sql = "SELECT * FROM registro WHERE ID = ?";
        try {
            PreparedStatement ps = a.prepareStatement(sql);
            ps.setString(1, c);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                String codigo = rs.getString("ID");
                String nombre = rs.getString("NOMBRE");
                String apellido = rs.getString("APELLIDO");
                String tipoDoc = rs.getString("TIPO_DOC");
                String numDoc = rs.getString("NUM_DOC");
                String genero = rs.getString("GENERO");
                String fecNacido = rs.getString("FEC_NACIDO");
                String ciudad = rs.getString("CIUDAD");
                String direccion = rs.getString("DIRECCION");
                String telefono = rs.getString("TELEFONO");
                String email = rs.getString("EMAIL");
                String eps = rs.getString("EPS");
                String arl = rs.getString("ARL");
                String pensiones = rs.getString("PENSIONES");
                String nomContUno = rs.getString("NOM_CONT_UNO");
                String telUnoContUno = rs.getString("TELUNO_CONTUNO");
                String telDosContUno = rs.getString("TELDOS_CONTUNO");
                String parentescoUno = rs.getString("PARENTESCO_UNO");
                String nomContDos = rs.getString("NOM_CONT_DOS");
                String telUnoContDos = rs.getString("TELUNO_CONTDOS");
                String telDosContDos = rs.getString("TELDOS_CONTDOS");
                String parentescoDos = rs.getString("PARENTESCO_DOS");

                r = new Registro(codigo, nombre, apellido, tipoDoc, numDoc, genero,
                        fecNacido, ciudad, direccion, telefono, email, eps, arl, pensiones,
                        nomContUno, telUnoContUno,telDosContUno, parentescoUno, nomContDos,
                        telUnoContDos, telDosContDos, parentescoDos);
            } else {
                JOptionPane.showMessageDialog(null, "r vacio=>" + r);
            }
        } catch (SQLException ex) {
            Logger.getLogger(modeloRegistro.class.getName()).log(Level.SEVERE, null, ex);
        }
        return r;
    }

    public void actualizar(Registro act_reg) {
        Connection a = null;
        conexion b = new conexion();
        a = b.Conectar();
        String sql = "UPDATE registro SET "
                + "NOMBRE = ?, "
                + "APELLIDO = ?,"
                + "TIPO_DOC = ?, "
                + "NUM_DOC = ?, "
                + "GENERO = ?, "
                + "FEC_NACIDO = ?, "
                + "CIUDAD = ?,"
                + "DIRECCION = ?,"
                + "TELEFONO = ?,"
                + "EMAIL = ?,"
                + "EPS = ?,"
                + "ARL= ?,"
                + "PENSIONES= ?,"
                + "NOM_CONT_UNO = ?,"
                + "TELUNO_CONTUNO= ?,"
                + "TELDOS_CONTUNO=?,"
                + "PARENTESCO_UNO=?,"
                + "NOM_CONT_DOS = ?,"
                + "TELUNO_CONTDOS = ?,"
                + "TELDOS_CONTDOS = ?,"
                + "PARENTESCO_DOS = ?"
                + "WHERE ID = ?";
        try {
            PreparedStatement ps = a.prepareStatement(sql);
            ps.setString(1, act_reg.getNombre());
            ps.setString(2, act_reg.getApellido());
            ps.setString(3, act_reg.gettipoDoc());
            ps.setString(4, act_reg.getnumDoc());
            ps.setString(5, act_reg.getgenero());
            ps.setString(6, act_reg.getfecNacido());
            ps.setString(7, act_reg.getCiudad());
            ps.setString(8, act_reg.getDireccion());
            ps.setString(9, act_reg.getTelefono());
            ps.setString(10, act_reg.getEmail());
            ps.setString(11, act_reg.getEPS());
            ps.setString(12, act_reg.getARL());
            ps.setString(13, act_reg.getPensiones());
            ps.setString(14, act_reg.getNomContUno());
            ps.setString(15, act_reg.getTelUnoContUno());
            ps.setString(16, act_reg.getTelDosContUno());
            ps.setString(17, act_reg.getParentescoUno());
            ps.setString(18, act_reg.getNomContDos());
            ps.setString(19, act_reg.getTelUnoContDos());
            ps.setString(20, act_reg.getTelDosContDos());
            ps.setString(21, act_reg.getParentescoDos());

            ps.setString(22, act_reg.getCodigo());

            ps.execute();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex);
            Logger.getLogger(modeloRegistro.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void eliminar(String codigo) {
        Connection a = null;
        conexion b = new conexion();
        a = b.Conectar();
        String sql = "DELETE FROM registro WHERE ID = ?";
        try {
            PreparedStatement ps = a.prepareStatement(sql);
            ps.setString(1, codigo);
            ps.execute();
        } catch (SQLException ex) {
            Logger.getLogger(modeloRegistro.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
