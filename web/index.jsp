<%@page import="modelo.Registro"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1">
        
        <link rel="shortcut icon" href="IMG/computador.png"/>
        <link rel="stylesheet" href="CSS/bootstrap.min.css"/>
        <link rel="stylesheet" href="CSS/estilos_propios.css"/>
        <title>INDEX | MVC</title>
    </head>
    <body>
        <nav class="nabvar navbar-default navbar-form" id="navbarfijo">
            <div class="container-fluid">
                <div class="navbar-header">
                    <button type="button" class="navbar-toggle collapsed" data-toggle="collapse" 
                            data-target="#navbar" aria-expanded="true" aria-controls="navbar">
                        <span class="sr-only"></span><!--Este boton despliega la barra de navegacion-->                  
                        <span class="icon-bar"></span><!--estos son los iconos que-->
                        <span class="icon-bar"></span>
                        <span class="icon-bar"></span>
                        <span class="icon-bar"></span><!-- estan dentro del boton cuando se minimiza la pagina-->
                    </button>
                    <a class="navbar-brand" href="#">Lista de datos de registro</a>
                </div>
                <div id="navbar" class="navbar-collapse collapse">
                    <ul class="nav navbar-nav">
                        <li><a href="portatiles.jsp"></a></li>                        
                        <li><a href="escritorios"></a></li>                        
                        <li><a href="../index.html"></a></li>                        
                        <li><a href="accesorios.jsp"></a></li>
                    </ul>
                    <ul class="nav navbar-nav navbar-right">
                        <li><a href="login.jsp"></a></li>
                        <li><a></a></li>
                    </ul>
                </div>
            </div>
        </nav>
        <div class="container">
            <div class="row">
                <div class="col-md-1"></div>
                <div class="col-md-10">
                    <div class="jumbotron">
                        <table border="1" width="100%">
                            <thead><center><font size="5">BIENVENIDO</font></center></thead>
                            
                        </table>
                        <br>
                        <div>
                            <center>
                                <input type="button" value="Ingreso" onclick="window.location.href='Controlador_1'"/>
                            </center>
                        </div>
                    </div>
                </div>
                <div class="col-md-1"></div>
            </div>
        </div>
        <div class="footer">
            <div class="footerInterno">
                <marquee behavior="Alternate">
                    <b>POWERED BY MORJAN2</b>
                </marquee>
            </div>
        </div>                
        <script src="JS/jquery.min.js"></script>
        <script src="JS/bootstrap.min.js"></script>
    </body>
</html>
