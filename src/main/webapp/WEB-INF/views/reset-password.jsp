<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html lang="es">
<head>
<title>Nueva contraseña — La Bodega del Manto</title>
<jsp:include page="fragments/head.jsp" />
</head>
<body>
<div class="login-wrap">
  <div class="login-card">
    <img src="/img/logo-bodega-manto.png" alt="La Bodega del Manto" style="max-width:120px;margin-bottom:14px;">

    <c:choose>
      <c:when test="${tokenInvalido == true}">
        <h2 class="mb-0" style="font-size:1.5rem;">Enlace inválido</h2>
        <div class="eyebrow mb-4">Expiró o ya fue usado</div>
        <div class="alert alert-danger py-2" style="font-size:0.85rem;">
          Este enlace ya no es válido. Solicita uno nuevo.
        </div>
        <a href="/forgot-password" class="btn btn-rojo w-100 py-2">Solicitar nuevo enlace</a>
      </c:when>
      <c:otherwise>
        <h2 class="mb-0" style="font-size:1.5rem;">Nueva contraseña</h2>
        <div class="eyebrow mb-4">Escribe tu nueva contraseña</div>
        <form method="post" action="/reset-password">
          <input type="hidden" name="token" value="${token}">
          <div class="mb-4">
            <label class="form-label" style="font-size:0.8rem;color:var(--zinc);">Contraseña nueva</label>
            <input type="password" name="password" class="form-control form-control-industrial" required minlength="6">
          </div>
          <button type="submit" class="btn btn-rojo w-100 py-2">Actualizar contraseña</button>
        </form>
      </c:otherwise>
    </c:choose>
  </div>
</div>
</body>
</html>
