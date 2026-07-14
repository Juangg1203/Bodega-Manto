<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt" %>
<!DOCTYPE html>
<html lang="es">
<head>
<title>Ventas — La Bodega del Manto</title>
<jsp:include page="fragments/head.jsp" />
</head>
<body>
<div class="app">
  <jsp:include page="fragments/sidebar.jsp" />
  <div class="main">
    <div class="topbar">
      <div style="font-family:'Barlow Condensed';font-size:1.3rem;">Ventas</div>
    </div>
    <div class="content">
      <div class="row g-3">
        <div class="col-lg-5">
          <div class="card-industrial">
            <div class="card-body">
              <h5>Registrar venta</h5>
              <form method="post" action="/admin/ventas/guardar">
                <div class="mb-2">
                  <label class="form-label" style="font-size:0.8rem;color:var(--zinc);">Producto</label>
                  <select name="productoId" class="form-select form-select-industrial" required>
                    <c:forEach items="${productos}" var="p">
                      <option value="${p.id}">${p.nombre} — $<fmt:formatNumber value="${p.precio}" maxFractionDigits="0"/></option>
                    </c:forEach>
                  </select>
                </div>
                <div class="mb-2">
                  <label class="form-label" style="font-size:0.8rem;color:var(--zinc);">Cliente</label>
                  <input name="clienteNombre" class="form-control form-control-industrial" required>
                </div>
                <div class="mb-3">
                  <label class="form-label" style="font-size:0.8rem;color:var(--zinc);">Cantidad</label>
                  <input type="number" name="cantidad" min="1" class="form-control form-control-industrial" required>
                </div>
                <button type="submit" class="btn btn-rojo">Registrar venta</button>
              </form>
            </div>
          </div>
        </div>
        <div class="col-lg-7">
          <div class="card-industrial">
            <div class="card-body">
              <h5>Historial</h5>
              <table class="table mb-0" style="color:var(--hueso);">
                <thead style="color:var(--zinc);font-size:0.72rem;text-transform:uppercase;">
                  <tr><th>Fecha</th><th>Producto</th><th>Cliente</th><th>Cant.</th><th>Total</th></tr>
                </thead>
                <tbody class="mono" style="font-size:0.85rem;">
                  <c:forEach items="${ventas}" var="v">
                    <tr style="border-top:1px solid var(--linea);">
                      <td>${v.fechaFormateada}</td>
                      <td>${v.productoNombre}</td>
                      <td>${v.clienteNombre}</td>
                      <td>${v.cantidad}</td>
                      <td>$<fmt:formatNumber value="${v.total}" maxFractionDigits="0"/></td>
                    </tr>
                  </c:forEach>
                </tbody>
              </table>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</div>
</body>
</html>
