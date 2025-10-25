//package Estructura_De_Datos;
//
//import java.io.File;
//import java.io.FileInputStream;
//import java.io.FileOutputStream;
//import java.util.Iterator;
//import javax.swing.JFileChooser;
//import javax.swing.fileChooser.FileNameExtensionFilt;
//import javax.swing.JFileChooser;
//import javax.swing.filechooser.FileFilter;
//import javax.swing.filechooser.FileNameExtensionFilter;
//import org.apache.poi.ss.usermodel.Row;
//import org.apache.poi.ss.usermodel.Sheet;
//import org.apache.poi.ss.usermodel.Workbook;
//import org.apache.poi.ss.usermodel.WorkbookFactory;
//import org.apache.poi.xssf.usermodel.XSSFWorkbook;
//
//public class Arhivos {
//
//    public static File SeleccionarArchivo() {
//        JFileChooser filechosser = new JFileChooser();
//        filechosser.setDialogTitle("Seleccionar archivo");
//
//        filechosser.setFileFilter(new FileNameExtensionFilter("Archivo excel (*.xlsx)", "xlsx"));
//        int resultado = filechosser.showOpenDialog(null);
//        if (resultado == JFileChooser.APPROVE_OPTION) {
//            return filechosser.getSelectedFile();
//        }
//        return null;
//    }
//
//    public static File SeleccionarRuta() {
//        JFileChooser jfilechooser = new JFileChooser();
//        jfilechooser.setDialogTitle("Guardar Archivo");
//        jfilechooser.setFileFilter(new FileNameExtensionFilter("Archivo excel (*.xlsx)", "xlsx"));
//        int resultado = jfilechooser.showOpenDialog(null);
//        if (resultado == JFileChooser.APPROVE_OPTION) {
//            File archivo = jfilechooser.getSelectedFile();
//            if (!archivo.getName().toLowerCase().endsWith(".xlsx")) {
//                archivo = new File(archivo.getAbsolutePath() + ".xlsx");
//            }
//            return archivo;
//        }
//        return null;
//    }
//
//    public static FLista_Doble ImportarEstudiante(File Archivo) {
//        FLista_Doble lista = new FLista_Doble();
//        try {
//            FileInputStream fis = new FileInputStream(Archivo);
//            Workbook wb = WorkbookFactory.create(fis);
//
//            Sheet hoja = wb.getSheetAt(0);
//            Iterator<Row> filas = hoja.iterator();
//            boolean primera = true;
//            while (filas.hasNext()) {
//                Row fila = filas.next();
//                if (primera) {
//                    primera = false;
//                    continue;
//                }
//                int codigo = (int) fila.getCell(0).getNumericCellValue();
//                String nombre = fila.getCell(1).getStringCellValue();
//                int edad = (int) fila.getCell(2).getNumericCellValue();
//                double genero = fila.getCell(4).getStringCellValue().charAt(0);
//                boolean activo = Boolean.parseBoolean(fila.getCell(5).getStringCellValue());
//                Estudiante e = new estudiante (Atributos);
//                FLista_Doble.ingresar
//
//            }
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//    
//}
