<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt" %>
<!DOCTYPE html>
<html lang="es">
<head>
<title>Calculadora — La Bodega del Manto</title>
<jsp:include page="fragments/head.jsp" />
</head>
<body>
<div class="app">
  <jsp:include page="fragments/sidebar.jsp" />
  <div class="main">
    <div class="topbar">
      <div style="font-family:'Barlow Condensed';font-size:1.3rem;">Calculadora</div>
    </div>
    <div class="content">
      <div class="eyebrow">Herramienta</div>
      <h3 class="mb-4">Calculadora de área</h3>

      <div class="row g-4">
        <div class="col-lg-5">
          <div class="card-industrial mb-3">
            <div class="card-body">
              <label class="form-label" style="font-size:0.8rem;color:var(--zinc);">Área del techo a cubrir (m²)</label>
              <input type="number" id="areaInput" class="form-control form-control-industrial mono" placeholder="Ej: 85" step="0.01">
            </div>
          </div>
          <div class="eyebrow mb-2">Selecciona el producto</div>
          <div class="d-flex flex-column gap-2" id="listaProductos">
            <c:forEach items="${productos}" var="p">
              <c:if test="${p.areaUtil > 0}">
                <div class="calc-tile-option" data-id="${p.id}" onclick="seleccionar(this)">
                  <strong>${p.nombre}</strong>
                  <div class="dims">
                    <fmt:formatNumber value="${p.largoUtil}" maxFractionDigits="2"/> ×
                    <fmt:formatNumber value="${p.anchoUtil}" maxFractionDigits="2"/> m útil →
                    <fmt:formatNumber value="${p.areaUtil}" maxFractionDigits="3"/> m²
                  </div>
                </div>
              </c:if>
            </c:forEach>
          </div>
        </div>

        <div class="col-lg-7">
          <div class="result-box">
            <div class="eyebrow" style="color:rgba(255,255,255,0.75);">Resultado</div>
            <div class="big mono" id="resultUnidades">—</div>
            <div style="font-size:0.95rem;">unidades necesarias (incluye redondeo por desperdicio)</div>
            <hr style="border-color:rgba(255,255,255,0.25);">
            <div class="d-flex justify-content-between mono" style="font-size:0.9rem;">
              <span>Área útil por pieza</span><span id="resultAreaPieza">—</span>
            </div>
            <div class="d-flex justify-content-between mono" style="font-size:0.9rem;">
              <span>Área total cubierta</span><span id="resultAreaTotal">—</span>
            </div>
            <div class="d-flex justify-content-between mono" style="font-size:0.9rem;">
              <span>Costo estimado</span><span id="resultCosto">—</span>
            </div>
          </div>
          <div class="card-industrial mt-3">
            <div class="card-body" style="font-size:0.85rem;color:var(--zinc);">
              <i class="fa-solid fa-circle-info me-1" style="color:var(--rojo);"></i>
              El cálculo ya descuenta el traslape real de cada producto.
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</div>

<script>
let productoSeleccionado = null;

function seleccionar(el){
  document.querySelectorAll('.calc-tile-option').forEach(o=>o.classList.remove('selected'));
  el.classList.add('selected');
  productoSeleccionado = el.dataset.id;
  calcular();
}

async function calcular(){
  const area = parseFloat(document.getElementById('areaInput').value);
  if(!productoSeleccionado || !area || area <= 0) return;

  try{
    const resp = await fetch('/api/calculadora?productoId=' + productoSeleccionado + '&area=' + area);
    const data = await resp.json();
    if(!resp.ok){
      document.getElementById('resultUnidades').innerText = 'Error';
      return;
    }
    document.getElementById('resultUnidades').innerText = data.unidadesNecesarias;
    document.getElementById('resultAreaPieza').innerText = data.areaUtilPorPieza.toFixed(3) + ' m²';
    document.getElementById('resultAreaTotal').innerText = data.areaTotalCubierta.toFixed(2) + ' m²';
    document.getElementById('resultCosto').innerText = '$' + data.costoEstimado.toLocaleString('es-CO');
  }catch(e){
    console.error(e);
  }
}

document.getElementById('areaInput').addEventListener('input', calcular);
</script>
</body>
</html>
