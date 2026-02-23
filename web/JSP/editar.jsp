<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <link rel="shortcut icon" href="IMG/computador.png"/>
        <link rel="stylesheet" href="CSS/material-dashboard.css"/>
<script src="https://code.jquery.com/jquery-3.5.1.slim.min.js" integrity="sha384-DfXdz2htPH0lsSSs5nCTpuj/zy4C+OGpamoFVy38MVBnE+IbbVYUew+OrCXaRkfj" crossorigin="anonymous"></script>
        <script src="https://cdn.jsdelivr.net/npm/popper.js@1.16.0/dist/umd/popper.min.js" integrity="sha384-Q6E9RHvbIyZFJoft+2mJbHaEWldlvI9IOYy5n3zV9zzTtmI3UksdQRVvoxMfooAo" crossorigin="anonymous"></script>
        <script src="https://stackpath.bootstrapcdn.com/bootstrap/4.5.0/js/bootstrap.min.js" integrity="sha384-OgVRvuATP1z7JjHLkuOU7Xw704+h835Lr+6QL9UvYjZE3Ipu6Tp75j7Bh/kR0JKI" crossorigin="anonymous"></script>
        
        <title>EDITAR | MVC</title>
    </head>
    <body>
                <nav class="navbar navbar-dark bg-primary" style="margin-bottom: 15px">
            <a class="navbar-brand" href="#">Lista de datos de registro</a>
        </nav>
        <div class="container">
            <form method="get" action="Controlador_1">
            <div class="card">
                <div class="card-header card-header-tabs card-header-primary">
                  <div class="nav-tabs-navigation">
                      <div class="nav-tabs-wrapper" style="text-align: center; font-weight: bold; ">
                        Datos Básicos
                      </div>
                  </div>
                </div>
                <div class="card-body">
                  <div class="form-row">
                        <div class="col-md-6 mb-3">
                            <div class="form-group bmd-form-group">
                                <input placeholder="Nombre" type="text" class="form-control"  value="${Registro_ed.nombre}" name="txtNombre" required>
                            </div>
                        </div>
                        <div class="col-md-6 mb-3">
                            <div class="form-group bmd-form-group">
                                <input placeholder="Apellido" type="text" class="form-control" value="${Registro_ed.apellido}" name="txtApellido" required>
                            </div>
                        </div>
                    </div>
                    <div class="form-row">
                        <div class="col-md-3 mb-2">
                            <select class="form-control"  data-style="btn btn-primary btn-round"  name="txtTipoDoc" required="">
                                <option>${Registro_ed.tipoDoc}</option>
                                <option>Cedula de ciudadania</option>
                                <option>Cedula extranjeria</option>
                                <option>Tarjeta de identidad</option>
                            </select>
                        </div>
                        <div class="col-md-3 mb-2">
                            <div class="form-group bmd-form-group">
                                <input placeholder="Nº Documento" type="text" class="form-control" value="${Registro_ed.numDoc}" name="txtNumDoc" required>
                            </div>
                        </div>
                        <div class="col-md-3 mb-2" >
                            Fecha Nacimiento
                        </div>
                        <div class="col-md-3 mb-2">
                            <div class="form-group">
                                <label class="label-control">Fecha Nacimiento</label>
                                <input type="text" class="form-control datetimepicker" value="${Registro_ed.fecNacido}" />
                            </div>
                            
                        </div>
                    </div>
                    <div class="form-row">
                        <div class="col-md-3 mb-2">
                              <input type="radio" id="Masculino" name="radiogenero">
                              <label class="form-check-label" for="materialUnchecked">Masculino</label>
                        </div>
                        <div class="col-md-3 mb-2">
                            <input type="radio" id="Femenino" name="radiogenero">
                            <label class="form-check-label" for="materialUnchecked">Femenino</label>
                        </div>
                        <div class="col-md-3 mb-2">
                            
                        </div>
                        <div class="col-md-3 mb-2">
                            
                        </div>
                    </div>
                </div>
              </div>
            
            <div class="card">
                <div class="card-header card-header-tabs card-header-primary">
                  <div class="nav-tabs-navigation">
                      <div class="nav-tabs-wrapper" style="text-align: center; font-weight: bold; ">
                        Datos Complementarios
                      </div>
                  </div>
                </div>
                <div class="card-body">
                    <div class="form-row">
                        <div class="col-md-6 mb-3">
                            <div class="form-group bmd-form-group">
                                <label class="bmd-label-floating">Dirección</label>
                                <input placeholder="Direccion" type="text" class="form-control" name="txtDireccion" required value="${Registro_ed.direccion}">
                            </div>
                        </div>
                        <div class="col-md-6 mb-3">
                            <select class="form-control"  data-style="btn btn-primary btn-round" name="txtCiudad" required>
                                <option>${Registro_ed.ciudad}</option>
                                <option>ARAUCA / ARAUCA</option><option>ARMENIA / QUINDIO</option><option>BARRANQUILLA / ATLANTICO</option>
                                <option>BOGOTA / CUNDINAMARCA</option><option>BUCARAMANGA / SANTANDER</option><option>CALI / VALLE DEL CAUCA</option>
                                <option>CARTAGENA / BOLIVAR</option><option>CUCUTA / NORTE DE SANTANDER</option><option>FLORENCIA / CAQUETA</option>
                                <option>IBAGUE / TOLIMA</option><option>INIRIDA / GUAINIA</option><option>LETICIA / AMAZONAS</option>
                                <option>MANIZALES / CALDAS</option><option>MEDELLIN / ANTIOQUIA</option><option>MITU / VAUPES</option>
                                <option>MOCOA / PUTUMAYO</option><option>MONTERIA / CORDOBA</option><option>NEIVA / HUILA</option>
                                <option>PASTO / NARIÑO</option><option>PEREIRA / RISARALDA</option><option>POPAYAN / CAUCA</option>
                                <option>PUERTO CARREÑO / VICHADA</option><option>QUIBDO / CHOCO</option><option>RIOACHA / LA GUAJIRA</option>
                                <option>SAN ANDRES / SAN ANDRES Y PROVIDENCIA</option><option>SAN JOSE DEL GUAVIARE / GUAVIARE</option><option>SANTA MARTA / MAGDALENA</option>
                                <option>SINCELEJO / SUCRE</option><option>TUNJA / BOYACA</option><option>VALLEDUPAR / CESAR</option>
                                <option>VILLAVICENCIO / META</option><option>YOPAL / CASANARE</option>
                            </select>
                        </div>
                        
                    </div>
                    <div class="form-row">
                        <div class="col-md-6 mb-3">
                            <div class="form-group bmd-form-group">
                                <input placeholder="Correo Electronico" type="text" class="form-control"  value="${Registro_ed.email}" name="txtemail" required>
                            </div>
                        </div>
                        <div class="col-md-3 mb-2">
                           <div class="form-group bmd-form-group">
                                <input placeholder="Telefono" type="text" class="form-control" value="${Registro_ed.telefono}" name="txtTelefono" required>
                            </div> 
                        </div>
                        <div class="col-md-3 mb-2">
                            
                        </div>
                    </div>
                    <div class="form-row">
                        <div class="col-md-4 mb-3">
                            <div class="form-group bmd-form-group">
                                <input placeholder="EPS" type="text" class="form-control" value="${Registro_ed.EPS}" name="txteps" required>
                            </div>
                        </div>
                        <div class="col-md-4 mb-3">
                           <div class="form-group bmd-form-group">
                                <input placeholder="ARL" type="text" class="form-control" value="${Registro_ed.ARL}" name="txtarl" required>
                            </div> 
                        </div>
                        <div class="col-md-4 mb-3">
                            <div class="form-group bmd-form-group">
                                <input placeholder="Pensiones" type="text" class="form-control" value="${Registro_ed.pensiones}" name="txtpensiones" required>
                            </div> 
                        </div>
                    </div>
                </div>
              </div>
            <div class="card">
                <div class="card-header card-header-tabs card-header-primary">
                  <div class="nav-tabs-navigation">
                      <div class="nav-tabs-wrapper" style="text-align: center; font-weight: bold; ">
                        Contacto de Emergencia
                      </div>
                  </div>
                </div>
                <div class="card-body">
                    <label style="align-items: center">Datos Contacto 1</label>
                    <div class="form-row">
                        <div class="col-md-6 mb-3">
                            <div class="form-group bmd-form-group">
                                <input placeholder="Nombre" type="text" class="form-control" value="${Registro_ed.nomContUno}" name="txtNomContUno" required>
                            </div>
                        </div>
                        <div class="col-md-6 mb-3">
                            <div class="form-group bmd-form-group">
                                <input placeholder="Correo Electronico" type="text" class="form-control" name="" required>
                            </div>
                        </div>
                    </div>
                    <div class="form-row">
                        <div class="col-md-4 mb-3">
                            <div class="form-group bmd-form-group">
                                <input placeholder="Parentesco" type="text" class="form-control" name="parentescoUno" required>
                            </div>
                        </div>
                        <div class="col-md-4 mb-3">
                            <div class="form-group bmd-form-group">
                                <input placeholder="Telefono" type="text" class="form-control" value="${Registro_ed.telUnoContUno}" name="txtTelUnoContUno" required>
                            </div>
                        </div>
                        <div class="col-md-4 mb-3">
                            <div class="form-group bmd-form-group">
                                <input placeholder="Telefono 2" type="text" class="form-control" value="${Registro_ed.telDosContUno}" name="txtTelDosContUno" required>
                            </div>
                        </div>
                    </div>
                    <label style="align-items: center">Datos Contacto 2</label>
                     <div class="form-row">
                        <div class="col-md-6 mb-3">
                            <div class="form-group bmd-form-group">
                                <input placeholder="Nombre" type="text" class="form-control" value="${Registro_ed.nomContDos}" name="txtNomContDos" required>
                            </div>
                        </div>
                        <div class="col-md-6 mb-3">
                            <div class="form-group bmd-form-group">
                                <input placeholder="Correo Electronico" type="text" class="form-control" name="" required>
                            </div>
                        </div>
                    </div>
                    <div class="form-row">
                        <div class="col-md-4 mb-3">
                            <div class="form-group bmd-form-group">
                                <input placeholder="Parentesco" type="text" class="form-control" name="parentescoDos" required>
                            </div>
                        </div>
                        <div class="col-md-4 mb-3">
                            <div class="form-group bmd-form-group">
                                <input placeholder="Telefono" type="text" class="form-control" value="${Registro_ed.telUnoContDos}" name="txtTelUnoContDos" required>
                            </div>
                        </div>
                        <div class="col-md-4 mb-3">
                            <div class="form-group bmd-form-group">
                                <input placeholder="Telefono 2" type="text" class="form-control" value="${Registro_ed.telDosContDos}" name="txtTelDosContDos" required>
                            </div>
                        </div>
                    </div>
                </div>
              </div>
            <div>
                <input class="btn btn-primary" type="submit" name="btnActualizar" value="Actualizar"/>
            </div>
            </form>
        </div>
        </div>                
        <script src="JS/jquery.min.js"></script>
        <script src="JS/bootstrap.min.js"></script>
    </body>
</html>
