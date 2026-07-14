<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html lang="es">
<head>
<title>Crear cuenta — La Bodega del Manto</title>
<jsp:include page="fragments/head.jsp" />
</head>
<body>
<div class="login-wrap">
  <div class="login-card">
    <img src="/img/logo-bodega-manto.png" alt="La Bodega del Manto" style="max-width:120px;margin-bottom:14px;">
    <h2 class="mb-0" style="font-size:1.7rem;">Crear cuenta</h2>
    <div class="eyebrow mb-4">Regístrate como cliente</div>

    <c:if test="${not empty errorCorreo}">
      <div class="alert alert-danger py-2" style="font-size:0.85rem;">${errorCorreo}</div>
    </c:if>

    <form method="post" action="/registro">
      <div class="mb-3">
        <label class="form-label" style="font-size:0.8rem;color:var(--zinc);">Nombre completo</label>
        <input type="text" name="nombre" class="form-control form-control-industrial" required>
      </div>
      <div class="mb-3">
        <label class="form-label" style="font-size:0.8rem;color:var(--zinc);">Correo electrónico</label>
        <input type="email" name="correo" class="form-control form-control-industrial" required>
      </div>
      <div class="mb-4">
        <label class="form-label" style="font-size:0.8rem;color:var(--zinc);">Contraseña</label>
        <input type="password" name="password" class="form-control form-control-industrial" required minlength="6">
      </div>
      <button type="submit" class="btn btn-rojo w-100 py-2">Crear cuenta</button>
    </form>
    <div class="text-center mt-3" style="font-size:0.8rem;color:var(--zinc);">
      ¿Ya tienes cuenta? <a href="/login" style="color:var(--rojo);text-decoration:none;">Inicia sesión</a>
    </div>
  </div>
</div>
</body>
</html>
