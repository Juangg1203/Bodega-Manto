package com.bodegamanto.service;

import com.bodegamanto.model.Producto;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

@Service
public class ExcelExportService {

    public byte[] generarExcelInventario(List<Producto> productos) throws IOException {
        try (Workbook workbook = new XSSFWorkbook();
             ByteArrayOutputStream out = new ByteArrayOutputStream()) {

            Sheet sheet = workbook.createSheet("Inventario");

            CellStyle estiloHeader = workbook.createCellStyle();
            Font fuenteHeader = workbook.createFont();
            fuenteHeader.setBold(true);
            fuenteHeader.setColor(IndexedColors.WHITE.getIndex());
            estiloHeader.setFont(fuenteHeader);
            estiloHeader.setFillForegroundColor(IndexedColors.RED.getIndex());
            estiloHeader.setFillPattern(FillPatternType.SOLID_FOREGROUND);

            String[] columnas = {"Nombre", "Marca", "Categoría", "Largo útil (m)",
                    "Ancho útil (m)", "Área útil (m²)", "Precio", "Stock", "Bajo stock"};

            Row header = sheet.createRow(0);
            for (int i = 0; i < columnas.length; i++) {
                Cell cell = header.createCell(i);
                cell.setCellValue(columnas[i]);
                cell.setCellStyle(estiloHeader);
            }

            int filaIndex = 1;
            for (Producto p : productos) {
                Row row = sheet.createRow(filaIndex++);
                row.createCell(0).setCellValue(p.getNombre());
                row.createCell(1).setCellValue(p.getMarca() != null ? p.getMarca() : "");
                row.createCell(2).setCellValue(p.getCategoria() != null ? p.getCategoria().name() : "");
                row.createCell(3).setCellValue(p.getLargoUtil());
                row.createCell(4).setCellValue(p.getAnchoUtil());
                row.createCell(5).setCellValue(p.getAreaUtil());
                row.createCell(6).setCellValue(p.getPrecio());
                row.createCell(7).setCellValue(p.getStock());
                row.createCell(8).setCellValue(p.isBajoStock() ? "SÍ" : "NO");
            }

            for (int i = 0; i < columnas.length; i++) {
                sheet.autoSizeColumn(i);
            }

            workbook.write(out);
            return out.toByteArray();
        }
    }
}
