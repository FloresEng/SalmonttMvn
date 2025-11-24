package com.salmonttmvn.data;

import com.salmonttmvn.model.Salmones;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase encargada de leer archivo Excel ubicado en carpeta de resources
 * Agrega objeto salmones a la lista para luego retornarlos
 * @return mostrarSalmones
 */
public class GestorDatos {

    public void agregar(Salmones salmones){
        listaSalmones.add(salmones);
    }
    public void mostrarSalmones(){
        for (Salmones salmones : listaSalmones){
            System.out.println(salmones);
        }
    }

    /**
     * método encargado de filtrar disponibilidad de salmón para tomar
     * decisiones comerciales
     */
    public void ventaSalmones(){
        for (Salmones venta : listaSalmones){
            if (venta.getKg() >= 1600){
                System.out.println(venta.getTipoSalmon()+": Venta nacional e internacional");

            } else if (venta.getKg() >= 800 && venta.getKg() < 1600) {
                System.out.println(venta.getTipoSalmon()+": Solo venta nacional");

            }else{
                System.out.println(venta.getTipoSalmon()+": En veda. Prohibida su venta");

            }
        }
    }

  public List<Salmones> listaSalmones = new ArrayList<>();


    public void cargarExcel(String ruta){

      InputStream is = null;
      XSSFWorkbook libro = null;

      try {
          is = getClass().getClassLoader().getResourceAsStream(ruta);

          if (is == null){
              System.err.println("Error al leer Excel: " +ruta+ " inaccesible");
              return;
          }

          libro = new XSSFWorkbook(is);
          XSSFSheet hoja = libro.getSheetAt(0);

          //recorremos la hoja para obtener contenido de las filas
          for (int i = 1; i <= hoja.getLastRowNum(); i++){
              XSSFRow fila = hoja.getRow(i);
              if (fila == null) continue;

              //almacenamos datos leidos en excel
              String tipoSalmon = getStringCellValue(fila.getCell(0));
              int kg = (int) getNumericCellValue(fila.getCell(1));
              String criadero = getStringCellValue(fila.getCell(2));
              String provincia = getStringCellValue(fila.getCell(3));

              agregar(new Salmones(tipoSalmon, kg, criadero, provincia));
          }
          System.out.println("Excel cargado correctamente desde: " + ruta);
      } catch (Exception e) {
          System.err.println("Error al leer el Excel" +e.getMessage());
      } finally {
        try {
            if (libro != null) libro.close();
            if (is != null) is.close();
        } catch (IOException e){
            System.err.println("Error al cerrar recursos: "+ e.getMessage());
        }
      }
  }

    private double getNumericCellValue(XSSFCell cell) {
      if (cell == null) return 0;
      return switch (cell.getCellType()){
          case NUMERIC -> cell.getNumericCellValue();
          case STRING -> Double.parseDouble(cell.getStringCellValue().replaceAll("[^\\d.]", ""));
          default -> 0;
      };
    }

    private String getStringCellValue(XSSFCell cell) {
      if (cell == null) return "";
      return switch (cell.getCellType()){
          case STRING -> cell.getStringCellValue().trim();
          case NUMERIC -> String.valueOf((int) cell.getNumericCellValue()).trim();
          case BLANK -> "";
          default -> cell.toString().trim();
      };
    }


}
