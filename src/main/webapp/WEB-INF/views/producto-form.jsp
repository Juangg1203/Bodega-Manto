<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="es">
<head>
<title>Nuevo producto — La Bodega del Manto</title>
<jsp:include page="fragments/head.jsp" />
</head>
<body>
<div class="app">
  <jsp:include page="fragments/sidebar.jsp" />
  <div class="main">
    <div class="topbar">
      <div style="font-family:'Barlow Condensed';font-size:1.3rem;">Nuevo producto</div>
    </div>
    <div class="content">
      <div class="card-industrial" style="max-width:560px;">
        <div class="card-body">
          <form method="post" action="/admin/productos/guardar">
            <input type="hidden" name="id" value="${producto.id}">
            <div class="mb-3">
              <label class="form-label" style="font-size:0.8rem;color:var(--zinc);">Nombre</label>
              <input name="nombre" class="form-control form-control-industrial" value="${producto.nombre}" required>
            </div>
            <div class="mb-3">
              <label class="form-label" style="font-size:0.8rem;color:var(--zinc);">Marca / proveedor</label>
              <input name="marca" class="form-control form-control-industrial" value="${producto.marca}" placeholder="Sika, Texsa, Isover, IPA, EDIL...">
            </div>
            <div class="mb-3">
              <label class="form-label" style="font-size:0.8rem;color:var(--zinc);">Categoría</label>
              <select name="categoria" class="form-select form-select-industrial">
                <option value="TEJA_COLONIAL_CORTA" ${producto.categoria == 'TEJA_COLONIAL_CORTA' ? 'selected' : ''}>Teja Colonial — corta</option>
                <option value="TEJA_COLONIAL_LARGA" ${producto.categoria == 'TEJA_COLONIAL_LARGA' ? 'selected' : ''}>Teja Colonial — larga</option>
                <option value="TEJA_TRAPEZOIDAL_CORTA" ${producto.categoria == 'TEJA_TRAPEZOIDAL_CORTA' ? 'selected' : ''}>Teja Trapezoidal — corta</option>
                <option value="TEJA_TRAPEZOIDAL_LARGA" ${producto.categoria == 'TEJA_TRAPEZOIDAL_LARGA' ? 'selected' : ''}>Teja Trapezoidal — larga</option>
                <option value="MANTO_IMPERMEABILIZANTE" ${producto.categoria == 'MANTO_IMPERMEABILIZANTE' ? 'selected' : ''}>Manto impermeabilizante</option>
                <option value="OTRO" ${producto.categoria == 'OTRO' ? 'selected' : ''}>Otro (pinturas, sellantes, accesorios)</option>
              </select>
            </div>
            <div class="row g-2 mb-3">
              <div class="col-6">
                <label class="form-label" style="font-size:0.8rem;color:var(--zinc);">Largo útil (m)</label>
                <input type="number" step="0.01" name="largoUtil" class="form-control form-control-industrial" value="${producto.largoUtil}">
              </div>
              <div class="col-6">
                <label class="form-label" style="font-size:0.8rem;color:var(--zinc);">Ancho útil (m)</label>
                <input type="number" step="0.01" name="anchoUtil" class="form-control form-control-industrial" value="${producto.anchoUtil}">
              </div>
            </div>
            <div class="row g-2 mb-3">
              <div class="col-6">
                <label class="form-label" style="font-size:0.8rem;color:var(--zinc);">Precio</label>
                <input type="number" name="precio" class="form-control form-control-industrial" value="${producto.precio}">
              </div>
              <div class="col-6">
                <label class="form-label" style="font-size:0.8rem;color:var(--zinc);">Stock</label>
                <input type="number" name="stock" class="form-control form-control-industrial" value="${producto.stock}">
              </div>
            </div>
            <div class="mb-4">
              <label class="form-label" style="font-size:0.8rem;color:var(--zinc);">URL de imagen</label>
              <input name="imagenUrl" class="form-control form-control-industrial" value="${producto.imagenUrl}" placeholder="/img/producto.jpg">
            </div>
            <button type="submit" class="btn btn-rojo">Guardar producto</button>
          </form>
        </div>
      </div>
    </div>
  </div>
</div>
</body>
</html>
