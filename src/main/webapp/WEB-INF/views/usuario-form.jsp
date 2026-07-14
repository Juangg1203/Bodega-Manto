<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html lang="es">
<head>
<title>Usuario — La Bodega del Manto</title>
<jsp:include page="fragments/head.jsp" />
</head>
<body>
<div class="app">
  <jsp:include page="fragments/sidebar.jsp" />
  <div class="main">
    <div class="topbar">
      <div style="font-family:'Barlow Condensed';font-size:1.3rem;">
        ${esNuevo ? 'Nuevo usuario' : 'Editar usuario'}
      </div>
    </div>
    <div class="content">
      <div class="card-industrial" style="max-width:520px;">
        <div class="card-body">
          <form method="post" action="/admin/usuarios/guardar">
            <input type="hidden" name="id" value="${usuario.id}">

            <div class="mb-3">
              <label class="form-label" style="font-size:0.8rem;color:var(--zinc);">Nombre</label>
              <input name="nombre" class="form-control form-control-industrial" value="${usuario.nombre}" required>
            </div>
            <div class="mb-3">
              <label class="form-label" style="font-size:0.8rem;color:var(--zinc);">Correo electrónico</label>
              <input type="email" name="correo" class="form-control form-control-industrial" value="${usuario.correo}" required>
            </div>
            <div class="mb-3">
              <label class="form-label" style="font-size:0.8rem;color:var(--zinc);">
                Contraseña
                <c:if test="${!esNuevo}"> (déjala en blanco para no cambiarla)</c:if>
              </label>
              <input type="password" name="password" class="form-control form-control-industrial"
                     ${esNuevo ? 'required' : ''} minlength="6">
            </div>
            <div class="mb-4">
              <label class="form-label" style="font-size:0.8rem;color:var(--zinc);">Rol</label>
              <select name="rol" class="form-select form-select-industrial">
                <option value="ADMIN" ${usuario.rol == 'ADMIN' ? 'selected' : ''}>Administrador</option>
                <option value="CLIENTE" ${usuario.rol == 'CLIENTE' ? 'selected' : ''}>Cliente</option>
                <option value="USUARIO" ${usuario.rol == 'USUARIO' ? 'selected' : ''}>Usuario (solo ver)</option>
              </select>
            </div>
            <button type="submit" class="btn btn-rojo">Guardar usuario</button>
          </form>
        </div>
      </div>
    </div>
  </div>
</div>
</body>
</html>
