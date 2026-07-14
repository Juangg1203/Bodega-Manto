<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt" %>
<!DOCTYPE html>
<html lang="es">
<head>
<title>Dashboard — La Bodega del Manto</title>
<jsp:include page="fragments/head.jsp" />
</head>
<body>
<div class="app">
  <jsp:include page="fragments/sidebar.jsp" />
  <div class="main">
    <div class="topbar">
      <div>
        <div style="font-family:'Barlow Condensed';font-size:1.3rem;line-height:1;">Dashboard</div>
        <div style="font-size:0.75rem;color:var(--zinc);">Bucaramanga, Santander</div>
      </div>
      <div style="font-size:0.85rem;color:var(--zinc);">
        <sec:authentication property="name" /> ·
        <sec:authorize access="hasRole('ADMIN')">Administrador</sec:authorize>
        <sec:authorize access="hasRole('CLIENTE')">Cliente</sec:authorize>
        <sec:authorize access="hasRole('USUARIO')">Usuario</sec:authorize>
      </div>
    </div>

    <div class="content">
      <div class="eyebrow">Resumen</div>
      <h3 class="mb-4">Estado general del negocio</h3>

      <div class="row g-3 mb-4">
        <div class="col-6 col-lg-3">
          <div class="stat">
            <div class="num mono">$<fmt:formatNumber value="${ventasMesActual}" maxFractionDigits="0"/></div>
            <div class="label">Ventas del mes</div>
          </div>
        </div>
        <div class="col-6 col-lg-3">
          <div class="stat">
            <div class="num mono">${totalProductos}</div>
            <div class="label">Productos en catálogo</div>
          </div>
        </div>
        <div class="col-6 col-lg-3">
          <div class="stat">
            <div class="num mono">${productosBajoStock.size()}</div>
            <div class="label">Productos con bajo stock</div>
          </div>
        </div>
        <div class="col-6 col-lg-3">
          <div class="stat">
            <div class="num mono">${asesoriasPendientes.size()}</div>
            <div class="label">Asesorías pendientes</div>
          </div>
        </div>
      </div>

      <sec:authorize access="hasRole('ADMIN')">
      <div class="card-industrial mb-4">
        <div class="card-body">
          <div class="eyebrow">Últimos 6 meses</div>
          <h5 class="mt-1 mb-3">Ventas</h5>
          <canvas id="graficaVentas" height="90"></canvas>
        </div>
      </div>
      </sec:authorize>

      <sec:authorize access="hasRole('ADMIN')">
      <div class="card-industrial">
        <div class="card-body">
          <div class="eyebrow">Inventario crítico</div>
          <h5 class="mt-1 mb-3">Productos con bajo stock</h5>
          <c:choose>
            <c:when test="${empty productosBajoStock}">
              <div style="color:var(--zinc);font-size:0.9rem;">No hay productos con bajo stock por ahora.</div>
            </c:when>
            <c:otherwise>
              <table class="table table-borderless mb-0" style="color:var(--hueso);">
                <tbody style="font-size:0.9rem;">
                  <c:forEach items="${productosBajoStock}" var="p">
                    <tr style="border-bottom:1px solid var(--linea);">
                      <td>${p.nombre}</td>
                      <td class="mono" style="color:var(--rojo);">${p.stock} unidades</td>
                    </tr>
                  </c:forEach>
                </tbody>
              </table>
            </c:otherwise>
          </c:choose>
        </div>
      </div>
      </sec:authorize>
    </div>
  </div>
</div>

<sec:authorize access="hasRole('ADMIN')">
<script src="https://cdn.jsdelivr.net/npm/chart.js@4.4.4/dist/chart.umd.min.js"></script>
<script>
const ctx = document.getElementById('graficaVentas');
new Chart(ctx, {
  type: 'bar',
  data: {
    labels: [<c:forEach items="${ventasMesesLabels}" var="l" varStatus="st">'${l}'<c:if test="${!st.last}">,</c:if></c:forEach>],
    datasets: [{
      label: 'Ventas ($)',
      data: [<c:forEach items="${ventasMesesValores}" var="v" varStatus="st">${v}<c:if test="${!st.last}">,</c:if></c:forEach>],
      backgroundColor: '#C0272D',
      borderRadius: 4
    }]
  },
  options: {
    plugins: { legend: { display: false } },
    scales: {
      x: { ticks: { color: '#8C8C8C' }, grid: { color: '#3d3d40' } },
      y: { ticks: { color: '#8C8C8C' }, grid: { color: '#3d3d40' } }
    }
  }
});
</script>
</sec:authorize>
</body>
</html>
