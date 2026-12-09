<%-- 
    Document   : buscaMinas
    Created on : 7 dic 2026, 15:50:46
    Author     : Miguel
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
            <tr>
                <c:forEach begin="0" end="${c.index}" varStatus="columna">
                    <td>
                        <form id="f${fila}c${columna}">
                            <input type="hidden" name="fila" value="${fila}">
                            <input type="hidden" name="columna" value="${columna}">
                            <input class="d${numeroBombas}" type="submit" value="${valorCelda}" >
                        </form>
                    </td>
                </c:forEach>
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
            </tr>
            </c:forEach>
        </table>
        <div>
            <!--Aqui va el contador y las banderas aparte de el enlace de volver a la pagina de eleccion del BuscaMinas-->
            <h2>${banderas}/${banderasTotales}</h2>
            <h3>${segundos} s</h3>
            <a class="oculto" href="index.html">Volver a Inicio</a>
        </div>
    </body>
</html>
