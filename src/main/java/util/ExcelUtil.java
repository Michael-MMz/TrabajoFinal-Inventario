package util;

import model.Producto;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.ss.util.CellRangeAddressList;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class ExcelUtil {

    public static void exportarProductos(
            List<Producto> productos,
            String ruta
    ) throws Exception {

        try (Workbook workbook = new XSSFWorkbook()) {

            Sheet sheet = workbook.createSheet(
                    "Productos"
            );

            // =========================
            // COLORES
            // =========================
            IndexedColors amarillo =
                    IndexedColors.GOLD;

            IndexedColors gris =
                    IndexedColors.GREY_25_PERCENT;

            // =========================
            // ESTILO DEL TÍTULO
            // =========================
            CellStyle estiloTitulo =
                    workbook.createCellStyle();

            Font fuenteTitulo =
                    workbook.createFont();

            fuenteTitulo.setBold(true);
            fuenteTitulo.setFontHeightInPoints(
                    (short) 18
            );

            estiloTitulo.setFont(
                    fuenteTitulo
            );

            estiloTitulo.setAlignment(
                    HorizontalAlignment.CENTER
            );

            estiloTitulo.setVerticalAlignment(
                    VerticalAlignment.CENTER
            );

            estiloTitulo.setFillForegroundColor(
                    amarillo.getIndex()
            );

            estiloTitulo.setFillPattern(
                    FillPatternType.SOLID_FOREGROUND
            );

            // =========================
            // TÍTULO
            // =========================
            Row tituloRow =
                    sheet.createRow(0);

            tituloRow.setHeightInPoints(
                    32
            );

            Cell titulo =
                    tituloRow.createCell(0);

            titulo.setCellValue(
                    "REPORTE DE PRODUCTOS - TIENDAS MASS"
            );

            titulo.setCellStyle(
                    estiloTitulo
            );

            sheet.addMergedRegion(
                    new CellRangeAddress(
                            0,
                            0,
                            0,
                            5
                    )
            );

            // =========================
            // FECHA DEL REPORTE
            // =========================
            Row fechaRow =
                    sheet.createRow(1);

            Cell fechaCell =
                    fechaRow.createCell(0);

            String fecha =
                    LocalDateTime
                            .now()
                            .format(
                                    DateTimeFormatter
                                            .ofPattern(
                                                    "dd/MM/yyyy HH:mm"
                                            )
                            );

            fechaCell.setCellValue(
                    "Fecha de generación: "
                    + fecha
            );

            Font fuenteFecha =
                    workbook.createFont();

            fuenteFecha.setItalic(true);

            CellStyle estiloFecha =
                    workbook.createCellStyle();

            estiloFecha.setFont(
                    fuenteFecha
            );

            fechaCell.setCellStyle(
                    estiloFecha
            );

            sheet.addMergedRegion(
                    new CellRangeAddress(
                            1,
                            1,
                            0,
                            5
                    )
            );

            // =========================
            // ESTILO ENCABEZADOS
            // =========================
            CellStyle estiloHeader =
                    workbook.createCellStyle();

            Font fuenteHeader =
                    workbook.createFont();

            fuenteHeader.setBold(true);

            estiloHeader.setFont(
                    fuenteHeader
            );

            estiloHeader.setAlignment(
                    HorizontalAlignment.CENTER
            );

            estiloHeader.setVerticalAlignment(
                    VerticalAlignment.CENTER
            );

            estiloHeader.setFillForegroundColor(
                    amarillo.getIndex()
            );

            estiloHeader.setFillPattern(
                    FillPatternType.SOLID_FOREGROUND
            );

            aplicarBordes(
                    estiloHeader
            );

            // =========================
            // ENCABEZADOS
            // =========================
            Row header =
                    sheet.createRow(3);

            header.setHeightInPoints(
                    25
            );

            String[] columnas = {
                "ID",
                "Código",
                "Nombre",
                "Precio",
                "Stock",
                "Estado"
            };

            for (int i = 0;
                    i < columnas.length;
                    i++) {

                Cell cell =
                        header.createCell(i);

                cell.setCellValue(
                        columnas[i]
                );

                cell.setCellStyle(
                        estiloHeader
                );
            }

            // =========================
            // ESTILO GENERAL
            // =========================
            CellStyle estiloNormal =
                    workbook.createCellStyle();

            estiloNormal.setVerticalAlignment(
                    VerticalAlignment.CENTER
            );

            aplicarBordes(
                    estiloNormal
            );

            // =========================
            // ESTILO CENTRADO
            // =========================
            CellStyle estiloCentrado =
                    workbook.createCellStyle();

            estiloCentrado.setAlignment(
                    HorizontalAlignment.CENTER
            );

            estiloCentrado.setVerticalAlignment(
                    VerticalAlignment.CENTER
            );

            aplicarBordes(
                    estiloCentrado
            );

            // =========================
            // ESTILO PRECIO
            // =========================
            CellStyle estiloPrecio =
                    workbook.createCellStyle();

            estiloPrecio.setAlignment(
                    HorizontalAlignment.RIGHT
            );

            estiloPrecio.setVerticalAlignment(
                    VerticalAlignment.CENTER
            );

            DataFormat formato =
                    workbook.createDataFormat();

            estiloPrecio.setDataFormat(
                    formato.getFormat(
                            "\"S/\" #,##0.00"
                    )
            );

            aplicarBordes(
                    estiloPrecio
            );

            // =========================
            // FILAS DE PRODUCTOS
            // =========================
            int fila = 4;

            for (Producto p : productos) {

                Row row =
                        sheet.createRow(
                                fila++
                        );

                row.setHeightInPoints(
                        22
                );

                Cell id =
                        row.createCell(0);

                id.setCellValue(
                        p.getIdProducto()
                );

                id.setCellStyle(
                        estiloCentrado
                );

                Cell codigo =
                        row.createCell(1);

                codigo.setCellValue(
                        p.getCodigo()
                );

                codigo.setCellStyle(
                        estiloCentrado
                );

                Cell nombre =
                        row.createCell(2);

                nombre.setCellValue(
                        p.getNombre()
                );

                nombre.setCellStyle(
                        estiloNormal
                );

                Cell precio =
                        row.createCell(3);

                precio.setCellValue(
                        p.getPrecio()
                );

                precio.setCellStyle(
                        estiloPrecio
                );

                Cell stock =
                        row.createCell(4);

                stock.setCellValue(
                        p.getStock()
                );

                stock.setCellStyle(
                        estiloCentrado
                );

                Cell estado =
                        row.createCell(5);

                estado.setCellValue(
                        p.isActivo()
                        ? "ACTIVO"
                        : "INACTIVO"
                );

                estado.setCellStyle(
                        estiloCentrado
                );
            }

            // =========================
            // FILTROS AUTOMÁTICOS
            // =========================
            if (!productos.isEmpty()) {

                sheet.setAutoFilter(
                        new CellRangeAddress(
                                3,
                                fila - 1,
                                0,
                                5
                        )
                );
            }

            // =========================
            // CONGELAR ENCABEZADO
            // =========================
            sheet.createFreezePane(
                    0,
                    4
            );

            // =========================
            // AJUSTAR COLUMNAS
            // =========================
            for (int i = 0;
                    i < 6;
                    i++) {

                sheet.autoSizeColumn(i);

                // Añadir espacio adicional
                int ancho =
                        sheet
                                .getColumnWidth(i)
                        + 1000;

                // Evitar ancho excesivo
                sheet.setColumnWidth(
                        i,
                        Math.min(
                                ancho,
                                15000
                        )
                );
            }

            // Dar más espacio al nombre
            if (sheet.getColumnWidth(2)
                    < 7000) {

                sheet.setColumnWidth(
                        2,
                        7000
                );
            }

            // =========================
            // GUARDAR ARCHIVO
            // =========================
            try (
                    FileOutputStream fos =
                            new FileOutputStream(
                                    ruta
                            )
            ) {

                workbook.write(
                        fos
                );
            }
        }
    }

    // =========================
    // MÉTODO PARA BORDES
    // =========================
    private static void aplicarBordes(
            CellStyle estilo
    ) {

        estilo.setBorderTop(
                BorderStyle.THIN
        );

        estilo.setBorderBottom(
                BorderStyle.THIN
        );

        estilo.setBorderLeft(
                BorderStyle.THIN
        );

        estilo.setBorderRight(
                BorderStyle.THIN
        );
    }
    
    
    public static void exportarReporteVentas(
        List<dao.ReporteDAO.VentaReporteRow> ventas,
        String ruta
) throws Exception {

    Workbook workbook = new XSSFWorkbook();
    Sheet sheet = workbook.createSheet("Reporte de Ventas");

    // =========================
    // ESTILOS
    // =========================

    // Título
    CellStyle estiloTitulo = workbook.createCellStyle();
    Font fuenteTitulo = workbook.createFont();

    fuenteTitulo.setBold(true);
    fuenteTitulo.setFontHeightInPoints((short) 18);

    estiloTitulo.setFont(fuenteTitulo);
    estiloTitulo.setAlignment(HorizontalAlignment.CENTER);
    estiloTitulo.setVerticalAlignment(VerticalAlignment.CENTER);

    estiloTitulo.setFillForegroundColor(
            IndexedColors.GOLD.getIndex()
    );

    estiloTitulo.setFillPattern(
            FillPatternType.SOLID_FOREGROUND
    );

    // Encabezado
    CellStyle estiloHeader = workbook.createCellStyle();
    Font fuenteHeader = workbook.createFont();

    fuenteHeader.setBold(true);

    estiloHeader.setFont(fuenteHeader);

    estiloHeader.setFillForegroundColor(
            IndexedColors.GOLD.getIndex()
    );

    estiloHeader.setFillPattern(
            FillPatternType.SOLID_FOREGROUND
    );

    estiloHeader.setAlignment(
            HorizontalAlignment.CENTER
    );

    estiloHeader.setBorderBottom(
            BorderStyle.THIN
    );

    estiloHeader.setBorderTop(
            BorderStyle.THIN
    );

    estiloHeader.setBorderLeft(
            BorderStyle.THIN
    );

    estiloHeader.setBorderRight(
            BorderStyle.THIN
    );

    // Estilo normal
    CellStyle estiloNormal = workbook.createCellStyle();

    estiloNormal.setBorderBottom(
            BorderStyle.THIN
    );

    estiloNormal.setBorderTop(
            BorderStyle.THIN
    );

    estiloNormal.setBorderLeft(
            BorderStyle.THIN
    );

    estiloNormal.setBorderRight(
            BorderStyle.THIN
    );

    // Moneda
    CellStyle estiloMoneda = workbook.createCellStyle();

    estiloMoneda.cloneStyleFrom(
            estiloNormal
    );

    DataFormat formato =
            workbook.createDataFormat();

    estiloMoneda.setDataFormat(
            formato.getFormat(
                    "\"S/\" #,##0.00"
            )
    );

    // Total
    CellStyle estiloTotal = workbook.createCellStyle();

    Font fuenteTotal =
            workbook.createFont();

    fuenteTotal.setBold(true);

    estiloTotal.setFont(
            fuenteTotal
    );

    estiloTotal.setFillForegroundColor(
            IndexedColors.LIGHT_GREEN.getIndex()
    );

    estiloTotal.setFillPattern(
            FillPatternType.SOLID_FOREGROUND
    );

    estiloTotal.setBorderBottom(
            BorderStyle.THIN
    );

    estiloTotal.setBorderTop(
            BorderStyle.THIN
    );

    estiloTotal.setBorderLeft(
            BorderStyle.THIN
    );

    estiloTotal.setBorderRight(
            BorderStyle.THIN
    );

    CellStyle estiloTotalMoneda =
            workbook.createCellStyle();

    estiloTotalMoneda.cloneStyleFrom(
            estiloTotal
    );

    estiloTotalMoneda.setDataFormat(
            formato.getFormat(
                    "\"S/\" #,##0.00"
            )
    );

    // =========================
    // TÍTULO
    // =========================
    Row titulo = sheet.createRow(0);

    titulo.setHeightInPoints(30);

    Cell celdaTitulo =
            titulo.createCell(0);

    celdaTitulo.setCellValue(
            "TIENDAS MASS - REPORTE DE VENTAS"
    );

    celdaTitulo.setCellStyle(
            estiloTitulo
    );

    sheet.addMergedRegion(
            new org.apache.poi.ss.util.CellRangeAddress(
                    0,
                    0,
                    0,
                    4
            )
    );

    // =========================
    // ENCABEZADOS
    // =========================
    Row header =
            sheet.createRow(2);

    String[] columnas = {
        "ID Venta",
        "Fecha",
        "Total",
        "Cliente",
        "Usuario"
    };

    for (int i = 0;
         i < columnas.length;
         i++) {

        Cell cell =
                header.createCell(i);

        cell.setCellValue(
                columnas[i]
        );

        cell.setCellStyle(
                estiloHeader
        );
    }

    // =========================
    // DATOS
    // =========================
    int fila = 3;

    double totalGeneral = 0;

    for (dao.ReporteDAO.VentaReporteRow venta
            : ventas) {

        Row row =
                sheet.createRow(
                        fila++
                );

        Cell id =
                row.createCell(0);

        id.setCellValue(
                venta.idVenta
        );

        id.setCellStyle(
                estiloNormal
        );

        Cell fecha =
                row.createCell(1);

        fecha.setCellValue(
                venta.fecha
        );

        fecha.setCellStyle(
                estiloNormal
        );

        Cell total =
                row.createCell(2);

        total.setCellValue(
                venta.total
        );

        total.setCellStyle(
                estiloMoneda
        );

        Cell cliente =
                row.createCell(3);

        cliente.setCellValue(
                venta.cliente == null
                        ? "-"
                        : venta.cliente
        );

        cliente.setCellStyle(
                estiloNormal
        );

        Cell usuario =
                row.createCell(4);

        usuario.setCellValue(
                venta.usuario == null
                        ? "-"
                        : venta.usuario
        );

        usuario.setCellStyle(
                estiloNormal
        );

        totalGeneral +=
                venta.total;
    }

    // =========================
    // TOTAL GENERAL
    // =========================
    Row filaTotal =
            sheet.createRow(
                    fila + 1
            );

    Cell textoTotal =
            filaTotal.createCell(1);

    textoTotal.setCellValue(
            "TOTAL VENDIDO"
    );

    textoTotal.setCellStyle(
            estiloTotal
    );

    Cell valorTotal =
            filaTotal.createCell(2);

    valorTotal.setCellValue(
            totalGeneral
    );

    valorTotal.setCellStyle(
            estiloTotalMoneda
    );

    // =========================
    // RESUMEN
    // =========================
    Row filaCantidad =
            sheet.createRow(
                    fila + 2
            );

    Cell textoCantidad =
            filaCantidad.createCell(1);

    textoCantidad.setCellValue(
            "VENTAS REGISTRADAS"
    );

    textoCantidad.setCellStyle(
            estiloTotal
    );

    Cell valorCantidad =
            filaCantidad.createCell(2);

    valorCantidad.setCellValue(
            ventas.size()
    );

    valorCantidad.setCellStyle(
            estiloTotal
    );

    // =========================
    // FILTRO AUTOMÁTICO
    // =========================
    if (!ventas.isEmpty()) {

        sheet.setAutoFilter(
                new org.apache.poi.ss.util.CellRangeAddress(
                        2,
                        fila - 1,
                        0,
                        4
                )
        );
    }

    // =========================
    // CONGELAR ENCABEZADO
    // =========================
    sheet.createFreezePane(
            0,
            3
    );

    // =========================
    // AJUSTAR COLUMNAS
    // =========================
    for (int i = 0;
         i < 5;
         i++) {

        sheet.autoSizeColumn(i);

        int ancho =
                sheet.getColumnWidth(i);

        sheet.setColumnWidth(
                i,
                ancho + 1000
        );
    }

    // =========================
    // GUARDAR
    // =========================
    try (
            FileOutputStream fos =
                    new FileOutputStream(ruta)
    ) {

        workbook.write(
                fos
        );
    }

    workbook.close();
}
}