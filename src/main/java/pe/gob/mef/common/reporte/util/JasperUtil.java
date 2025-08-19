package pe.gob.mef.common.reporte.util;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import net.sf.jasperreports.engine.JRDataSource;
import net.sf.jasperreports.engine.JREmptyDataSource;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.export.JRCsvExporter;
import net.sf.jasperreports.engine.export.JRPdfExporter;
import net.sf.jasperreports.engine.export.ooxml.JRDocxExporter;
import net.sf.jasperreports.engine.export.ooxml.JRXlsxExporter;
import net.sf.jasperreports.export.SimpleExporterInput;
import net.sf.jasperreports.export.SimpleOutputStreamExporterOutput;
import net.sf.jasperreports.export.SimpleWriterExporterOutput;
import net.sf.jasperreports.export.SimpleXlsxReportConfiguration;
import org.apache.commons.compress.utils.FileNameUtils;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.ClassPathResource;
import pe.gob.mef.common.reporte.exception.FormatoNoImplementadoException;

public class JasperUtil {

  public static ByteArrayResource generarReporte(InfoReporte infoReporte) {
    Map<String, Object> parametros = infoReporte.parametros().getMap();
    try {
      ClassPathResource file =
          new ClassPathResource(String.format("reportes/%s", infoReporte.archivoJasper()));
      JRDataSource ds =
          infoReporte.datos() == null || infoReporte.datos().isEmpty() ? new JREmptyDataSource()
              : new JRBeanCollectionDataSource(infoReporte.datos());
      ValidatorUtil.validate(infoReporte);
      JasperPrint jasperPrint =
          FileNameUtils.getExtension((String) infoReporte.archivoJasper()).equals("jrxml")
              ? JasperFillManager.fillReport(
                  (JasperReport) JasperCompileManager
                      .compileReport((InputStream) file.getInputStream()),
                  parametros, (JRDataSource) ds)
              : JasperFillManager.fillReport((InputStream) file.getInputStream(), parametros,
                  (JRDataSource) ds);
      jasperPrint.setProperty("net.sf.jasperreports.default.timezone", "GMT-5");
      ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
      switch (infoReporte.tipoReporte()) {
        case PDF: {
          JRPdfExporter pdfExporter = new JRPdfExporter();
          pdfExporter.setExporterInput(new SimpleExporterInput(jasperPrint));
          pdfExporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outputStream));
          pdfExporter.exportReport();
          break;
        }
        case EXCEL: {
          JRXlsxExporter excelExporter = new JRXlsxExporter();
          SimpleXlsxReportConfiguration reportConfigXLS = new SimpleXlsxReportConfiguration();
          reportConfigXLS.setSheetNames(new String[] {infoReporte.nombreArchivo()});
          reportConfigXLS.setDetectCellType(Boolean.valueOf(true));
          reportConfigXLS.setCollapseRowSpan(Boolean.valueOf(false));
          reportConfigXLS.setShowGridLines(Boolean.valueOf(true));
          excelExporter.setConfiguration(reportConfigXLS);
          excelExporter.setExporterInput(new SimpleExporterInput(jasperPrint));
          excelExporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outputStream));
          excelExporter.exportReport();
          break;
        }
        case CSV: {
          JRCsvExporter csvExporter = new JRCsvExporter();
          csvExporter.setExporterInput(new SimpleExporterInput(jasperPrint));
          csvExporter.setExporterOutput(new SimpleWriterExporterOutput(outputStream));
          csvExporter.exportReport();
          break;
        }
        case DOCX: {
          JRDocxExporter docxExporter = new JRDocxExporter();
          docxExporter.setExporterInput(new SimpleExporterInput(jasperPrint));
          docxExporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outputStream));
          docxExporter.exportReport();
          break;
        }
        default: {
          throw new FormatoNoImplementadoException();
        }
      }
      return new ByteArrayResource(outputStream.toByteArray());
    } catch (JRException | IOException e) {
      throw new RuntimeException(e);
    }
  }

  private JasperUtil() {}
}
