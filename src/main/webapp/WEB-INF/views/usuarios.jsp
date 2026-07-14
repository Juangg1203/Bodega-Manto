<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html lang="es">
<head>
<title>Usuarios — La Bodega del Manto</title>
<jsp:include page="fragments/head.jsp" />
</head>
<body>
<div class="app">
  <jsp:include page="fragments/sidebar.jsp" />
  <div class="main">
    <div class="topbar">
      <div style="font-family:'Barlow Condensed';font-size:1.3rem;">Usuarios</div>
    </div>
    <div class="content">
      <div class="d-flex justify-content-between align-items-end mb-4 flex-wrap gap-2">
        <div>
          <div class="eyebrow">Administración</div>
          <h3 class="mb-0">Usuarios del sistema</h3>
        </div>
        <a href="/admin/usuarios/nuevo" class="btn btn-rojo"><i class="fa-solid fa-plus me-1"></i> Nuevo usuario</a>
      </div>

      <div class="card-industrial">
        <div class="card-body">
          <table class="table mb-0" style="color:var(--hueso);">
            <thead style="color:var(--zinc);font-size:0.75rem;text-transform:uppercase;">
              <tr><th>Nombre</th><th>Correo</th><th>Rol</th><th>Estado</th><th></th></tr>
            </thead>
            <tbody style="font-size:0.9rem;">
              <c:forEach items="${usuarios}" var="u">
                <tr style="border-top:1px solid var(--linea);">
                  <td>${u.nombre}</td>
                  <td class="mono">${u.correo}</td>
                  <td>
                    <c:choose>
                      <c:when test="${u.rol == 'ADMIN'}">
                        <span class="badge" style="background:var(--rojo);">ADMIN</span>
                      </c:when>
                      <c:when test="${u.rol == 'CLIENTE'}">
                        <span class="badge" style="background:var(--pizarra);border:1px solid var(--linea);">CLIENTE</span>
                      </c:when>
                      <c:otherwise>
                        <span class="badge" style="border:1px solid var(--linea);color:var(--zinc);">USUARIO</span>
                      </c:otherwise>
                    </c:choose>
                  </td>
                  <td style="color:${u.activo ? '#5cb85c' : 'var(--rojo)'};">
                    ${u.activo ? 'Activo' : 'Inactivo'}
                  </td>
                  <td class="text-end">
                    <a href="/admin/usuarios/editar/${u.id}" class="btn btn-outline-zinc btn-sm">Editar</a>
                    <a href="/admin/usuarios/eliminar/${u.id}" class="btn btn-outline-danger btn-sm"
                       onclick="return confirm('¿Eliminar este usuario?');">Eliminar</a>
                  </td>
                </tr>
              </c:forEach>
            </tbody>
          </table>
        </div>
      </div>
    </div>
  </div>
</div>
</body>
</html>
