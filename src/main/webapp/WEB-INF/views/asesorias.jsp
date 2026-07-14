<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html lang="es">
<head>
<title>Asesorías — La Bodega del Manto</title>
<jsp:include page="fragments/head.jsp" />
</head>
<body>
<div class="app">
  <jsp:include page="fragments/sidebar.jsp" />
  <div class="main">
    <div class="topbar">
      <div style="font-family:'Barlow Condensed';font-size:1.3rem;">Asesorías</div>
    </div>
    <div class="content">
      <div class="eyebrow">Soporte técnico</div>
      <h3 class="mb-4">Asesorías</h3>

      <div class="row g-3">
        <div class="col-lg-6">
          <div class="card-industrial">
            <div class="card-body">
              <h5>Solicitar asesoría</h5>
              <form method="post" action="/asesorias/guardar">
                <input name="tipoProyecto" class="form-control form-control-industrial mb-2"
                       placeholder="Tipo de proyecto (ej: techo residencial 80m²)" required>
                <textarea name="detalle" class="form-control form-control-industrial mb-2" rows="3"
                          placeholder="Cuéntanos más detalles..." required></textarea>
                <button type="submit" class="btn btn-rojo">Enviar solicitud</button>
              </form>
            </div>
          </div>
        </div>
        <div class="col-lg-6">
          <div class="card-industrial">
            <div class="card-body">
              <h5>Historial</h5>
              <c:choose>
                <c:when test="${empty asesorias}">
                  <div style="color:var(--zinc);font-size:0.9rem;">Aún no hay asesorías registradas.</div>
                </c:when>
                <c:otherwise>
                  <c:forEach items="${asesorias}" var="a">
                    <div class="py-2" style="border-bottom:1px solid var(--linea);font-size:0.88rem;">
                      <div class="d-flex justify-content-between align-items-center">
                        <span>${a.tipoProyecto} <span style="color:var(--zinc);">— ${a.usuarioNombre}</span></span>
                        <span class="badge" style="background:var(--pizarra);border:1px solid var(--linea);">${a.estado}</span>
                      </div>
                      <c:if test="${esAdmin}">
                        <form method="post" action="/asesorias/estado/${a.id}" class="d-flex gap-2 mt-2">
                          <select name="estado" class="form-select form-select-industrial form-select-sm" style="max-width:160px;">
                            <option value="PENDIENTE" ${a.estado == 'PENDIENTE' ? 'selected' : ''}>Pendiente</option>
                            <option value="EN_PROCESO" ${a.estado == 'EN_PROCESO' ? 'selected' : ''}>En proceso</option>
                            <option value="RESUELTO" ${a.estado == 'RESUELTO' ? 'selected' : ''}>Resuelto</option>
                          </select>
                          <input type="text" name="respuestaAdmin" class="form-control form-control-industrial form-control-sm"
                                 placeholder="Respuesta (opcional)" value="${a.respuestaAdmin}">
                          <button type="submit" class="btn btn-outline-zinc btn-sm">Actualizar</button>
                        </form>
                      </c:if>
                      <c:if test="${!esAdmin && not empty a.respuestaAdmin}">
                        <div class="mt-1" style="color:var(--zinc);">Respuesta: ${a.respuestaAdmin}</div>
                      </c:if>
                    </div>
                  </c:forEach>
                </c:otherwise>
              </c:choose>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</div>
</body>
</html>
