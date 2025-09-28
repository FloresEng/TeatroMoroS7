
package teatromoros7;

import java.util.ArrayList;//importamos librería para poder usar los arreglos
import java.util.Scanner;

public class TeatroMoroS7 {

    static double totalIngresos;
    static int capacidad = 100;
    static int entradasDispo = 100;
    static ArrayList <Entrada> listaEntradas = new ArrayList <>();
    static ArrayList <Boleta> listaBoletas = new ArrayList <>();
    
    //constructores para almacenar información de las entradas y las boletas en las listas
    public static class Entrada {
        public String sector;
        public int cantidad;
        public String tipoDcto;
        public double valorFinal;
        public double totalAPagar;
        
        Entrada (String sector, int cantidad, String tipoDcto, double valorFinal, double totalAPagar) {
            this.sector = sector;
            this.cantidad = cantidad;
            this.tipoDcto = tipoDcto;
            this.valorFinal = valorFinal;
            this.totalAPagar = totalAPagar;
        }
    }
        public static class Boleta {
        public String sector;
        public int cantidad;
        public double valorEntrada;
        public String tipoDcto;
        public double valorFinal;
        public double totalAPagar;
        
        Boleta (String sector, int cantidad, double valorEntrada, String tipoDcto, double valorFinal, double totalAPagar) {
            this.sector = sector;
            this.cantidad = cantidad;
            this.valorEntrada = valorEntrada;
            this.tipoDcto = tipoDcto;
            this.valorFinal = valorFinal;
            this.totalAPagar = totalAPagar;
        }
    }
    
    

    
    public static void main(String[] args) {
        
        boolean continuar = true;
        double valorEntrada = 0, valorFinal = 0, totalAPagar = 0, dctoEst = 0.9, dctoTer = 0.85;         
        String sector = "";
        String tipoDcto = "";
        
        
        Scanner sc = new Scanner (System.in);
        
        while (continuar) {
            
            System.out.println("\nBienvenido/a al Teatro Moro");
            System.out.println("");
            System.out.println("==== Menu Principal ====");
            System.out.println("");
            System.out.println("Seleccione opcion a realizar:");
            System.out.println("1. Venta de Entradas."
                    + "\n2. Resumen de Ventas."
                    + "\n3. Generar Boletas."
                    + "\n4. Calcular Ingresos Totales."
                    + "\n5. Salir.");
            System.out.println("");
            
            int opcion = 0;
            try {
                opcion = sc.nextInt();
            } catch (Exception e) {
                System.out.println("Opcion invalida. Debe ingresar un numero, intente de nuevo.");
                sc.nextLine();
                continue;
            }
            
            switch (opcion) {
                
                case 1:
                    System.out.println("--- Venta de Entradas ---");
                    System.out.println("");                    
                    System.out.println("Seleccione sector:");
                    System.out.println("1. Palco"
                            + "\n2. Platea Baja."
                            + "\n3. Palco Alta.");
                    System.out.println("");
                    
                      int ubicacion = 0;
                      try {
                        ubicacion = sc.nextInt();
                      } catch (Exception e) {
                          System.out.println("Opcion invalida. Debe ingresar un numero, intente de nuevo.");
                          sc.nextLine();
                          continue;
                      }
                      
                      switch (ubicacion) {
                          case 1:
                              sector = "Palco";
                              valorEntrada = 20000;
                              break;
                          case 2:
                              sector = "Platea Baja";
                              valorEntrada = 15000;
                              break;
                          case 3:
                              sector = "Platea Alta";
                              valorEntrada = 10000;
                              break;
                          default:
                              System.out.println("Sector no valido. Debe ingresar numero que indica el sector.");
                              continue;
                      }
                      System.out.println("Ingrese cantidad de entradas deseadas (maximo 4 entradas por compra):");
                      System.out.println("Entradas disponibles: "+entradasDispo);
                      
                       int cantidad = 0;
                       try {
                        cantidad = sc.nextInt();
                        } catch (Exception e) {
                          System.out.println("Cantidad no valida. Debe ingresar un numero, intente de nuevo.");
                          sc.nextLine();
                          continue;
                       }
                       //validación de cantidad de entradas
                       if (cantidad > entradasDispo) {
                           System.out.println("Error!: Cantidad insuficiente de entradas.");
                           continue;
                       }
                       if (cantidad >=5) {
                           System.out.println("Cantidad maxima de entradas excedidas. Intente de nuevo.");
                           continue;
                       }
                      System.out.println("Ingrese su edad para obtener descuentos:");
                       int edad = 0;
                       try {
                        edad = sc.nextInt();
                        } catch (Exception e) {
                          System.out.println("Edad no valida. Debe ingresar un numero, intente de nuevo.");
                          sc.nextLine();
                          continue;
                        }
                       //validaciones de edad
                      if (edad >= 6 && edad <= 18) {
                          valorFinal = (valorEntrada * dctoEst);
                          tipoDcto = "Estudiante, 10% de Dcto.";
                      }else if (edad >= 60){
                          valorFinal = (valorEntrada * dctoTer);
                          tipoDcto = "Tercera edad, 15% de Dcto.";
                      }else{
                          System.out.println("Edad no aplica para descuento");
                          valorFinal = valorEntrada;
                          tipoDcto = "No aplica";
                      }
                      
                      totalAPagar = valorFinal*cantidad;
                      System.out.println("Total a pagar: $ "+totalAPagar);
                      System.out.println("....");
                      System.out.println("Venta realizada con exito!");
                      //actualizamos ingresos totales y entradas disponibles
                      totalIngresos += totalAPagar;
                      entradasDispo -= cantidad; 
                      
                      //almacenamos cada entrada vendida y boleta emitida
                      Entrada nueva = new Entrada (sector, cantidad, tipoDcto, valorFinal, totalAPagar);
                      listaEntradas.add(nueva);
                      Boleta boleta = new Boleta (sector, cantidad, valorEntrada, tipoDcto, valorFinal, totalAPagar);
                      listaBoletas.add(boleta);
                      break;
                case 2: 
                    System.out.println("--- Resumen de Ventas ---");
                    
                    if (listaEntradas.isEmpty()) {
                        System.out.println("Error!: Aun no hay ventas registradas.");
                    }else{
                        for (Entrada e : listaEntradas){//for-each para mostrar datos
                            System.out.println("");
                            System.out.println("Ubicacion: "+e.sector);
                            System.out.println("Cantidad de entradas: "+e.cantidad);
                            System.out.println("Tipo de Dcto aplicado: "+e.tipoDcto);
                            System.out.println("Valor unitario con dcto: $"+e.valorFinal);
                            System.out.println("Total: $"+ e.totalAPagar);
                            System.out.println("----------------------------------------------");
                        } 
                        
                    }
                    break;
                case 3:
                    System.out.println("--- Boletas Emitidas ---");
                    
                    if (listaBoletas.isEmpty()) {
                        System.out.println("Error!: Aun no se han generado ventas.");
                    }else{
                        for (Boleta b : listaBoletas){
                            System.out.println("----------------------------------------------");
                            System.out.println("Ubicacion: "+b.sector);
                            System.out.println("Cantidad de entradas: "+b.cantidad);
                            System.out.println("Valor unitario de entrada $"+b.valorEntrada);
                            System.out.println("Tipo de Dcto aplicado: "+b.tipoDcto);
                            System.out.println("Valor unitario con dcto: $"+b.valorFinal);
                            System.out.println("Total: $"+ b.totalAPagar);
                            System.out.println("-----------------------------------------------");
                            System.out.println("Gracias por su visita al Teatro Moro!"
                                    + "\nVuelva pronto!");
                            System.out.println("-----------------------------------------------");
                        } 
                        
                    }
                    break;
                case 4:
                    System.out.println("--- Ingresos del Dia ---");
                    System.out.println("");
                    System.out.println("Las ventas del dia suman un total de: "
                            + "\n$"+totalIngresos+" CLP");
                    break;
                case 5: 
                    System.out.println("Saliendo del Menu Principal...");
                    System.out.println("Gracias por su compra.");
                    continuar = false;
                    break;
                default: 
                    System.out.println("Error de entrada. Debe seleccinar una de las opciones (1-5).");
                    continue;                     
                
            }//fin switch opcion
        }//fin while
        sc.close();
    }// fin main
    
}
