<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html lang="es">
<head>
<title>Recuperar contraseña — La Bodega del Manto</title>
<jsp:include page="fragments/head.jsp" />
</head>
<body>
<div class="login-wrap">
  <div class="login-card">
    <img src="/img/logo-bodega-manto.png" alt="La Bodega del Manto" style="max-width:120px;margin-bottom:14px;">
    <h2 class="mb-0" style="font-size:1.5rem;">Recuperar contraseña</h2>
    <div class="eyebrow mb-4">Te enviaremos un enlace por correo</div>

    <c:if test="${not empty mensaje}">
      <div class="alert alert-success py-2" style="font-size:0.85rem;">${mensaje}</div>
    </c:if>

    <form method="post" action="/forgot-password">
      <div class="mb-4">
        <label class="form-label" style="font-size:0.8rem;color:var(--zinc);">Correo electrónico</label>
        <input type="email" name="correo" class="form-control form-control-industrial" required>
      </div>
      <button type="submit" class="btn btn-rojo w-100 py-2">Enviar enlace</button>
    </form>
    <div class="text-center mt-3" style="font-size:0.8rem;color:var(--zinc);">
      <a href="/login" style="color:var(--rojo);text-decoration:none;">Volver a iniciar sesión</a>
    </div>
  </div>
</div>
</body>
</html>
