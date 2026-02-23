package controlador;

import modelo.modeloRegistro;
import modelo.conexion;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.util.List;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.swing.JOptionPane;
import modelo.Registro;


/**
 *
 * @author leonardo moreno
 */
@WebServlet(name = "Controlador_1", urlPatterns = {"/Controlador_1"})
public class Controlador_1 extends HttpServlet {
    
    
    private modeloRegistro mr ;
    conexion a = new conexion();
    Connection b = a.Conectar();

    @Override
    public void init() throws ServletException {
        super.init(); 
        try {
            mr = new modeloRegistro();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e+" error en try catch del init()");
        }
    }
    
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet Controlador_1</title>");            
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet Controlador_1 at </h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String parametro = request.getParameter("evento");
        
        if(parametro == null) parametro ="datos";
            
        switch (parametro){
            case "datos":
                mostrar(request,response);
                break;
            
            case "guardar":
                insertar(request,response);
                break;
            
            case "editar":
                editar(request,response);
                break;  
                
            case "act_reg":
                actualizar(request,response);
                break;
                
            case "eliminar":
                eliminar(request,response);
                break;    
            default:
                mostrar(request,response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

    private void mostrar(HttpServletRequest request, HttpServletResponse response) {
            
        List<Registro> reg;
        try {
            reg = mr.getRegistro();
            request.setAttribute("ListaRegistro", reg);
            RequestDispatcher rd = request.getRequestDispatcher("JSP/vista.jsp");
            rd.forward(request, response);
            
        } catch (Exception e) {
            JOptionPane.showConfirmDialog(null, e+" error en try catch List<Registro>");
        }
    }

    private void insertar(HttpServletRequest request, HttpServletResponse response) {
        
        String nombre = request.getParameter("txtNombre");
        String apellido = request.getParameter("txtApellido");
        String tipoDoc = request.getParameter("txtTipoDoc");
        String numDoc = request.getParameter("txtNumDoc");
        String genero = request.getParameter("txtGenero");
        String fecNacido = request.getParameter("txtFecNacido");
        String ciudad = request.getParameter("txtCiudad");
        String direccion = request.getParameter("txtDireccion");
        String telefono = request.getParameter("txtTelefono");
        String email = request.getParameter("txtemail");
        String eps = request.getParameter("txteps");
        String arl = request.getParameter("txtarl");
        String pension = request.getParameter("txtpensiones");
        String nomContUno = request.getParameter("txtNomContUno");
        String telUnoContUno = request.getParameter("txtTelUnoContUno");
        String telDosContUno = request.getParameter("txtTelDosContUno");
        String parentescoUno = request.getParameter("parentescoUno");
        String nomContDos = request.getParameter("txtNomContDos");
        String telUnoContDos = request.getParameter("txtTelUnoContDos");
        String telDosContDos = request.getParameter("txtTelDosContDos");
        String parentescoDos = request.getParameter("parentescoDos");

        Registro nuevoRegistro = new Registro(nombre,apellido,tipoDoc,numDoc,genero,
                fecNacido, ciudad,direccion,telefono,email,eps,arl,pension,nomContUno,
                telUnoContUno,telDosContUno,parentescoUno,nomContDos,telUnoContDos,
                telDosContDos,parentescoDos);
        mr.insertarNuevo(nuevoRegistro);
        mostrar(request, response);
    }

    private void editar(HttpServletRequest request, HttpServletResponse response) {
        
        try {
            String cod_ed = request.getParameter("codigo");
            Registro Ed_Reg = mr.getRegistro(cod_ed);
            request.setAttribute("Registro_ed", Ed_Reg);
            RequestDispatcher rd = request.getRequestDispatcher("JSP/editar.jsp");
            rd.forward(request, response);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,"error en editar() "+e);
        }
        
    }

    private void actualizar(HttpServletRequest request, HttpServletResponse response) {
        
        String codigo = request.getParameter("codigo");
        String nombre = request.getParameter("txtNombre");
        String apellido = request.getParameter("txtApellido");
        String tipoDoc = request.getParameter("txtTipoDoc");
        String numDoc = request.getParameter("txtNumDoc");
        String genero = request.getParameter("txtGenero");
        String fecNacido = request.getParameter("txtFecNacido");
        String ciudad = request.getParameter("txtCiudad");
        String direccion = request.getParameter("txtDireccion");
        String telefono = request.getParameter("txtTelefono");
        String email = request.getParameter("txtemail");
        String eps = request.getParameter("txteps");
        String arl = request.getParameter("txtarl");
        String pension = request.getParameter("txtpensiones");
        String nomContUno = request.getParameter("txtNomContUno");
        String telUnoContUno = request.getParameter("txtTelUnoContUno");
        String telDosContUno = request.getParameter("txtTelDosContUno");
        String parentescoUno = request.getParameter("parentescoUno");
        String txtNomContDos = request.getParameter("txtNomContDos");
        String telUnoContDos = request.getParameter("txtTelUnoContDos");
        String telDosContDos = request.getParameter("txtTelDosContDos");
        String parentescoDos = request.getParameter("parentescoDos");
        
        Registro act_reg = new Registro(codigo, nombre, apellido, tipoDoc, numDoc, 
                genero,fecNacido, ciudad, direccion,telefono,email,eps,arl,pension,
                nomContUno, telUnoContUno, telDosContUno, parentescoUno,txtNomContDos,
                telUnoContDos,telDosContDos,parentescoDos);
        mr.actualizar(act_reg);
        mostrar(request, response);
    }

    private void eliminar(HttpServletRequest request, HttpServletResponse response) {
        String codigo = request.getParameter("codigo");
        mr.eliminar(codigo);
        mostrar(request, response);
    }

}
