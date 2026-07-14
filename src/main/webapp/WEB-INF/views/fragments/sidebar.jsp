<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<div class="sidebar">
  <div class="brand">
    <img src="/img/logo-bodega-manto.png" alt="La Bodega del Manto">
    <div class="sub">GESTIÓN &amp; VENTAS</div>
  </div>
  <div class="corrugado"></div>
  <div class="nav-section-label">General</div>
  <a class="nav-item" href="/dashboard"><i class="fa-solid fa-gauge-high"></i> Dashboard</a>
  <a class="nav-item" href="/productos"><i class="fa-solid fa-boxes-stacked"></i> Productos</a>
  <a class="nav-item" href="/calculadora"><i class="fa-solid fa-ruler-combined"></i> Calculadora</a>
  <sec:authorize access="hasAnyRole('ADMIN','CLIENTE')">
    <a class="nav-item" href="/asesorias"><i class="fa-solid fa-comments"></i> Asesorías</a>
  </sec:authorize>

  <sec:authorize access="hasRole('ADMIN')">
    <div class="nav-section-label">Administración</div>
    <a class="nav-item" href="/admin/productos/nuevo"><i class="fa-solid fa-plus"></i> Nuevo producto</a>
    <a class="nav-item" href="/admin/ventas"><i class="fa-solid fa-cash-register"></i> Ventas</a>
    <a class="nav-item" href="/admin/usuarios"><i class="fa-solid fa-users-gear"></i> Usuarios</a>
  </sec:authorize>

  <div class="mt-auto"></div>
  <div class="corrugado"></div>
  <a class="nav-item" href="/perfil"><i class="fa-solid fa-user"></i> Mi perfil</a>
  <form action="/logout" method="post" style="margin:0;">
    <button type="submit" class="nav-item" style="background:none;border:none;width:100%;text-align:left;">
      <i class="fa-solid fa-arrow-right-from-bracket"></i> Cerrar sesión
    </button>
  </form>
</div>
