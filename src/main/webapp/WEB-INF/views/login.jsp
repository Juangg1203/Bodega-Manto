<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html lang="es">
<head>
<title>Ingresar — La Bodega del Manto</title>
<jsp:include page="fragments/head.jsp" />
</head>
<body>
<div class="login-wrap">
  <div class="login-card">
    <img src="/img/logo-bodega-manto.png" alt="La Bodega del Manto" style="max-width:120px;margin-bottom:14px;">
    <h2 class="mb-0" style="font-size:1.7rem;">La Bodega del Manto</h2>
    <div class="eyebrow mb-4">Acceso al sistema</div>

    <c:if test="${param.error != null}">
      <div class="alert alert-danger py-2" style="font-size:0.85rem;">Correo o contraseña incorrectos.</div>
    </c:if>
    <c:if test="${param.logout != null}">
      <div class="alert alert-success py-2" style="font-size:0.85rem;">Sesión cerrada correctamente.</div>
    </c:if>
    <c:if test="${param.registrado != null}">
      <div class="alert alert-success py-2" style="font-size:0.85rem;">Cuenta creada. Ya puedes iniciar sesión.</div>
    </c:if>
    <c:if test="${param.passwordActualizada != null}">
      <div class="alert alert-success py-2" style="font-size:0.85rem;">Contraseña actualizada. Ya puedes iniciar sesión.</div>
    </c:if>

    <form method="post" action="/login">
      <div class="mb-3">
        <label class="form-label" style="font-size:0.8rem;color:var(--zinc);">Correo electrónico</label>
        <input type="email" name="correo" class="form-control form-control-industrial" placeholder="usuario@correo.com" required>
      </div>
      <div class="mb-4">
        <label class="form-label" style="font-size:0.8rem;color:var(--zinc);">Contraseña</label>
        <input type="password" name="password" class="form-control form-control-industrial" placeholder="••••••••" required>
        <div class="text-end mt-1">
          <a href="/forgot-password" style="font-size:0.75rem;color:var(--zinc);text-decoration:none;">¿Olvidaste tu contraseña?</a>
        </div>
      </div>
      <button type="submit" class="btn btn-rojo w-100 py-2">Ingresar</button>
    </form>
    <div class="text-center mt-3" style="font-size:0.8rem;color:var(--zinc);">
      ¿Sin cuenta? <a href="/registro" style="color:var(--rojo);text-decoration:none;">Regístrate como cliente</a>
    </div>
  </div>
</div>
</body>
</html>
