package util;

import model.Producto;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.util.List;

public class ExcelUtil {

    public static void exportarProductos(List<Producto> productos,
                                         String ruta) throws Exception {

        Workbook workbook = new XSSFWorkbook();

        Sheet sheet = workbook.createSheet("Productos");

        Row header = sheet.createRow(0);

        header.createCell(0).setCellValue("ID");
        header.createCell(1).setCellValue("Código");
        header.createCell(2).setCellValue("Nombre");
        header.createCell(3).setCellValue("Precio");
        header.createCell(4).setCellValue("Stock");
        header.createCell(5).setCellValue("Activo");

        int fila = 1;

        for (Producto p : productos) {

            Row row = sheet.createRow(fila++);

            row.createCell(0).setCellValue(p.getIdProducto());
            row.createCell(1).setCellValue(p.getCodigo());
            row.createCell(2).setCellValue(p.getNombre());
            row.createCell(3).setCellValue(p.getPrecio());
            row.createCell(4).setCellValue(p.getStock());
            row.createCell(5).setCellValue(
                    p.isActivo() ? "SI" : "NO"
            );
        }

        for(int i = 0; i < 6; i++) {
            sheet.autoSizeColumn(i);
        }

        FileOutputStream fos =
                new FileOutputStream(ruta);

        workbook.write(fos);

        fos.close();
        workbook.close();
    }
}