<%@page import="modelo.Registro"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <link rel="stylesheet" href="CSS/material-dashboard.css"/>
        <link rel="shortcut icon" href="IMG/computador.png"/>
        <link rel="stylesheet" href="CSS/estilos_propios.css"/>
        <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.0/css/bootstrap.min.css" integrity="sha384-9aIt2nRpC12Uk9gS9baDl411NQApFmC26EwAOH8WgZl5MYYxFfc+NcPb1dKGj7Sk" crossorigin="anonymous">
        <script src="https://code.jquery.com/jquery-3.5.1.slim.min.js" integrity="sha384-DfXdz2htPH0lsSSs5nCTpuj/zy4C+OGpamoFVy38MVBnE+IbbVYUew+OrCXaRkfj" crossorigin="anonymous"></script>
        <script src="https://cdn.jsdelivr.net/npm/popper.js@1.16.0/dist/umd/popper.min.js" integrity="sha384-Q6E9RHvbIyZFJoft+2mJbHaEWldlvI9IOYy5n3zV9zzTtmI3UksdQRVvoxMfooAo" crossorigin="anonymous"></script>
        <script src="https://stackpath.bootstrapcdn.com/bootstrap/4.5.0/js/bootstrap.min.js" integrity="sha384-OgVRvuATP1z7JjHLkuOU7Xw704+h835Lr+6QL9UvYjZE3Ipu6Tp75j7Bh/kR0JKI" crossorigin="anonymous"></script>
        <title>VISTA | MVC</title>
    </head>
    <body>
        <nav class="navbar navbar-dark bg-primary" style="margin-bottom: 15px">
            <a class="navbar-brand" href="#">Lista Estudiantes</a>
        </nav>
        <div class="container">
            <div class="row">
                
                <div class="col-md-12">
                    <div class="card">
                        <table class="tables table table-hover ">
                            <thead>
                                <td>ID</td>
                                <td>NOMBRE</td>
                                <td>APELLIDO</td>
                                <td>TIPO_DOC</td>
                                <td>NUM_DOC</td>
                                <td>GENERO</td>
                                <td>FEC_NACIDO</td>
                                <td>CIUDAD</td> 
                                <td></td>
                                <td></td>
                            </thead>
                            <tr>
                            <c:forEach var="reg" items="${ListaRegistro}">
                                <c:url var="linkEditar" value="Controlador_1">
                                    <c:param name="evento" value="editar"></c:param>
                                    <c:param name="codigo" value="${reg.codigo}"></c:param>
                                </c:url>
                                <c:url var="linkEliminar" value="Controlador_1">
                                    <c:param name="evento" value="eliminar"></c:param>
                                    <c:param name="codigo" value="${reg.codigo}"></c:param>
                                </c:url>
                            </tr>
                            <tr>
                                <td>${reg.codigo}</td>
                                <td>${reg.nombre}</td>
                                <td>${reg.apellido}</td>
                                <td>${reg.tipoDoc}</td>
                                <td>${reg.numDoc}</td>
                                <td>${reg.genero}</td>
                                <td>${reg.fecNacido}</td>
                                <td>${reg.ciudad}</td>
                                <td>
                                    <a href="${linkEditar}"><img class="iconos" src="IMG/lapiz.png"></a>
                                </td>
                                <td>
                                   <a href="${linkEliminar}"><img class="iconos" src="IMG/cruz-entrecruzada.png"></a> 
                                </td>
                            </tr>
                            
                            </c:forEach>
                        </table>
                        <br>
                        <div>
                            <center>
                                <input type="image" src="IMG/anadir.png" class="iconos" onclick="window.location.href='JSP/insertar.jsp'"/>
                            </center>
                        </div>
                    </div>
                </div>
                
            </div>
        </div>              
        <script src="JS/jquery.min.js"></script>
        <script src="JS/bootstrap.min.js"></script>
    </body>
</html>
