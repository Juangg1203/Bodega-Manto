<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt" %>
<!DOCTYPE html>
<html lang="es">
<head>
<title>Productos — La Bodega del Manto</title>
<jsp:include page="fragments/head.jsp" />
</head>
<body>
<div class="app">
  <jsp:include page="fragments/sidebar.jsp" />
  <div class="main">
    <div class="topbar">
      <div style="font-family:'Barlow Condensed';font-size:1.3rem;">Productos</div>
    </div>
    <div class="content">
      <div class="d-flex justify-content-between align-items-end mb-4 flex-wrap gap-2">
        <div>
          <div class="eyebrow">Catálogo</div>
          <h3 class="mb-0">Productos</h3>
        </div>
        <sec:authorize access="hasRole('ADMIN')">
          <div class="d-flex gap-2">
            <a href="/admin/productos/exportar" class="btn btn-outline-zinc"><i class="fa-solid fa-file-excel me-1"></i> Exportar Excel</a>
            <a href="/admin/productos/nuevo" class="btn btn-rojo"><i class="fa-solid fa-plus me-1"></i> Nuevo producto</a>
          </div>
        </sec:authorize>
      </div>

      <div class="row g-3">
        <c:forEach items="${productos}" var="p">
          <div class="col-md-4">
            <div class="producto-card">
              <img src="${p.imagenUrl}" alt="${p.nombre}" onerror="this.style.display='none'">
              <div class="p-3">
                <div class="marca-tag">${p.marca}</div>
                <strong>${p.nombre}</strong>
                <c:if test="${p.areaUtil > 0}">
                  <div class="mono" style="font-size:0.78rem;color:var(--zinc);">
                    Área útil: <fmt:formatNumber value="${p.areaUtil}" maxFractionDigits="3"/> m²
                  </div>
                </c:if>
                <div class="mt-2 d-flex justify-content-between align-items-center">
                  <span class="mono" style="font-size:1.05rem;">
                    $<fmt:formatNumber value="${p.precio}" maxFractionDigits="0"/>
                  </span>
                  <span style="font-size:0.75rem;color:${p.bajoStock ? 'var(--rojo)' : 'var(--zinc)'};">
                    Stock: ${p.stock}
                  </span>
                </div>
                <sec:authorize access="hasRole('ADMIN')">
                  <div class="d-flex gap-2 mt-2">
                    <a href="/admin/productos/editar/${p.id}" class="btn btn-outline-zinc btn-sm w-50">Editar</a>
                    <a href="/admin/productos/eliminar/${p.id}"
                       class="btn btn-outline-danger btn-sm w-50"
                       onclick="return confirm('¿Eliminar este producto?');">Eliminar</a>
                  </div>
                </sec:authorize>
              </div>
            </div>
          </div>
        </c:forEach>
      </div>
    </div>
  </div>
</div>
</body>
</html>
