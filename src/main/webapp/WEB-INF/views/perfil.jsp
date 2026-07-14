<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html lang="es">
<head>
<title>Mi perfil — La Bodega del Manto</title>
<jsp:include page="fragments/head.jsp" />
</head>
<body>
<div class="app">
  <jsp:include page="fragments/sidebar.jsp" />
  <div class="main">
    <div class="topbar">
      <div style="font-family:'Barlow Condensed';font-size:1.3rem;">Mi perfil</div>
    </div>
    <div class="content">
      <c:if test="${param.guardado != null}">
        <div class="alert alert-success py-2" style="font-size:0.85rem;max-width:520px;">Datos actualizados.</div>
      </c:if>
      <div class="card-industrial" style="max-width:520px;">
        <div class="card-body">
          <form method="post" action="/perfil/guardar">
            <div class="mb-3">
              <label class="form-label" style="font-size:0.8rem;color:var(--zinc);">Nombre</label>
              <input name="nombre" class="form-control form-control-industrial" value="${usuario.nombre}" required>
            </div>
            <div class="mb-2">
              <label class="form-label" style="font-size:0.8rem;color:var(--zinc);">Correo</label>
              <input class="form-control form-control-industrial" value="${usuario.correo}" disabled>
            </div>
            <div class="mb-4">
              <label class="form-label" style="font-size:0.8rem;color:var(--zinc);">
                Chat de Telegram (opcional)
              </label>
              <input name="telegramChatId" class="form-control form-control-industrial mono"
                     value="${usuario.telegramChatId}" placeholder="Ej: 123456789">
              <div style="font-size:0.75rem;color:var(--zinc);margin-top:4px;">
                Escríbele a <strong>@userinfobot</strong> en Telegram para obtener tu chat ID.
                Si lo configuras, te avisaremos ahí cuando cambie el estado de tus asesorías.
              </div>
            </div>
            <button type="submit" class="btn btn-rojo">Guardar cambios</button>
          </form>
        </div>
      </div>
    </div>
  </div>
</div>
</body>
</html>
