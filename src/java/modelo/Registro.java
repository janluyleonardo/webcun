package modelo;

public class Registro {
    
    private String codigo;
    private String nombre;
    private String apellido;
    private String tipoDoc;
    private String numDoc;
    private String genero;
    private String fecNacido;
    private String ciudad;
    private String Direccion;
    private String Telefono;
    private String Email;
    private String EPS;
    private String ARL;
    private String Pensiones;
    private String nomContUno;
    private String telUnoContUno;
    private String telDosContUno;
    private String parentescoUno;
    private String nomContDos;
    private String telUnoContDos;
    private String telDosContDos;
    private String parentescoDos;
    
    
     public Registro(String codigo, String nombre, String apellido, String tipoDoc, 
        String numDoc, String genero, String fecNacido, String ciudad, String direccion,
        String telefono,String email, String eps, String arl, String pensiones, 
        String nomContUno,String telUnoContUno, String telDosContUno, String parentescoUno,
        String nomContDos, String telUnoContDos,String telDosContDos, String parentescoDos) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.apellido = apellido;
        this.tipoDoc = tipoDoc;
        this.numDoc = numDoc;
        this.genero = genero;
        this.fecNacido = fecNacido;
        this.ciudad = ciudad;
        this.Direccion = direccion;
        this.Telefono = telefono;
        this.Email = email;
        this.EPS = eps;
        this.ARL = arl;
        this.Pensiones = pensiones;
        this.nomContUno = nomContUno;
        this.telUnoContUno = telUnoContUno;
        this.telDosContUno = telDosContUno;
        this.parentescoUno = parentescoUno;
        this.nomContDos = nomContDos;
        this.telUnoContDos = telUnoContDos;
        this.telDosContDos = telDosContDos;
        this.parentescoDos = parentescoDos;
    }

    public Registro(String nombre, String apellido, String tipoDoc, String numDoc, 
        String genero, String fecNacido, String ciudad, String direccion,
        String telefono,String email, String eps, String arl, String pensiones, 
        String nomContUno, String telUnoContUno,String telDosContUno, String parentescoUno,
        String nomContDos, String telUnoContDos, String telDosContDos, String parentescoDos) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.tipoDoc = tipoDoc;
        this.numDoc = numDoc;
        this.genero = genero;
        this.fecNacido = fecNacido;
        this.ciudad = ciudad;
        this.Direccion = direccion;
        this.Telefono = telefono;
        this.Email = email;
        this.EPS = eps;
        this.ARL = arl;
        this.Pensiones = pensiones;
        this.nomContUno = nomContUno;
        this.telUnoContUno = telUnoContUno;
        this.telDosContUno = telDosContUno;
        this.parentescoUno = parentescoUno;
        this.nomContDos = nomContDos;
        this.telUnoContDos = telUnoContDos;
        this.telDosContDos = telDosContDos;
        this.parentescoDos = parentescoDos;
    }

    public String getCodigo() {
        return codigo;
    }
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getApellido() {
        return apellido;
    }
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
    public String gettipoDoc() {
        return tipoDoc;
    }
    public void settipoDoc(String tipoDoc) {
        this.tipoDoc = tipoDoc;
    }
    public String getnumDoc() {
        return numDoc;
    }
    public void setnumDoc(String numDoc) {
        this.numDoc = numDoc;
    }
    public String getgenero() {
        return genero;
    }
    public void setgenero(String genero) {
        this.genero = genero;
    }
    public String getfecNacido() {
        return fecNacido;
    }
    public void setfecNacido(String fecNacido) {
        this.fecNacido = fecNacido;
    }
    public String getCiudad() {
        return ciudad;
    }
    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }
    public String getDireccion() {
        return Direccion;
    }
    public void setDireccion(String Direccion) {
        this.Direccion = Direccion;
    }
    public String getTelefono() {
        return Telefono;
    }
    public void setTelefono(String Telefono) {
        this.Telefono = Telefono;
    }
    public String getEmail() {
        return Email;
    }
    public void setEmail(String Email) {
        this.Email = Email;
    }
    public String getEPS() {
        return EPS;
    }
    public void setEPS(String EPS) {
        this.EPS = EPS;
    }
    public String getARL() {
        return ARL;
    }
    public void setARL(String ARL) {
        this.ARL = ARL;
    }
    public String getPensiones() {
        return Pensiones;
    }
    public void setPensiones(String Pensiones) {
        this.Pensiones = Pensiones;
    }
    public String getNomContUno() {
        return nomContUno;
    }
    public void setNomContUno(String nomContUno) {
        this.nomContUno = nomContUno;
    }
    public String getTelUnoContUno() {
        return telUnoContUno;
    }
    public void setTelUnoContUno(String telUnoContUno) {
        this.telUnoContUno = telUnoContUno;
    }
    public String getTelDosContUno() {
        return telDosContUno;
    }
    public void setTelDosContUno(String telDosContUno) {
        this.telDosContUno = telDosContUno;
    }
    public String getParentescoUno() {
        return parentescoUno;
    }
    public void setParentescoUno(String parentescoUno) {
        this.parentescoUno = parentescoUno;
    }
    public String getNomContDos() {
        return nomContDos;
    }
    public void setNomContDos(String nomContDos) {
        this.nomContDos = nomContDos;
    }
    public String getTelUnoContDos() {
        return telUnoContDos;
    }
    public void setTelUnoContDos(String telUnoContDos) {
        this.telUnoContDos = telUnoContDos;
    }
    public String getTelDosContDos() {
        return telDosContDos;
    }
    public void setTelDosContDos(String telDosContDos) {
        this.telDosContDos = telDosContDos;
    }
    public String getParentescoDos() {
        return parentescoDos;
    }
    public void setParentescoDos(String parentescoDos) {
        this.parentescoDos = parentescoDos;
    }
    
    
    @Override
    public String toString() {
        return "registro{" + "codigo=" + codigo + ","
                + "nombre=" + nombre + ", "
                + "apellido=" + apellido + ","
                + "tipoDoc=" + tipoDoc + ","
                + "numDoc=" + numDoc +","
                + "genero=" + genero +","
                + "fecNacido=" + fecNacido +","
                + "ciudad=" + ciudad +","
                + "direccion=" + Direccion+","                
                + "telefono=" + Telefono+","
                + "email=" + Email+","
                + "eps=" + EPS+","
                + "arl=" + ARL+","
                + "pensiones=" + Pensiones+","
                + "nomContUno=" + nomContUno+","
                + "telUnoContUno" + telUnoContUno+","
                + "telDosContUno" + telDosContUno+","
                + "parentescoUno" + parentescoUno+","
                + "nomContDos" + nomContDos+","
                + "telUnoContDos" + telUnoContDos+","
                + "telDosContDos" + telDosContDos+","
                + "parentescoDos" + parentescoDos+
                '}';
    }
}
