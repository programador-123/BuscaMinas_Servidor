<%-- 
    Document   : buscaMinas
    Created on : 9 dic 2026, 9:18:46
    Author     : daw2
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="jakarta.tags.core" prefix="c"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Busca Minas</title>
        <link rel="stylesheet" href="../css/style.css"/>
    </head>
    <body>
        <h2>Busca Minas</h2>
        <table>
            <c:forEach begin="0" end="${f.index}" varStatus="fila">
                <c:forEach begin="0" end="${c.index}" varStatus="columna">
                    <form id="f${fila}c${columna}">
                        <label>${tablero[fila][columna]}</label>
                        <input type="submit">
                    </form>
                    <script>
                        elemento = document.getElementById('f${f.index}c${c.index}');

                        elemento.addEventListener('contextmenu', (event) => {
                            event.preventDefault(); // Evita que se abra el menú contextual del navegador
                            //console.log('Clic derecho en:', event.clientX, event.clientY);
                            input = document.createElement("input");
                            input.type = "hidden";
                            input.name = "bandera";
                            elemento = document.getElementById('f${f.index}c${c.index}');
                            elemento.appendChild(input);
                            elemento.submit();
                            });
                    </script>
                </c:forEach>
            </c:forEach>
        </table>
        <div>
            <!--Aqui va el contador y las banderas aparte de el enlace de volver a la pagina de eleccion del BuscaMinas-->
        </div>
    </body>
</html>
