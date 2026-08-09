import java.util.Scanner;
public class alimentos_nutritivos {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String[] nombres = new String[10];
        String[] tipos = new String[10];
        double[] cantidades = new double[10];
        double[] calorias = new double[10];
        double[] proteinas = new double[10];
        double[] carbohidratos = new double[10];
        double[] grasas = new double[10];
        int total = 0;
        int opcion;
        //--------------------------------------------//
        //--|menu_principal_de_alimentos_nutritivos|--//
        //--------------------------------------------//
        do {
            System.out.println("menu principal de alimentos nutritivos");
            System.out.println("1) Registrar alimento");
            System.out.println("2) Editar alimento");
            System.out.println("3) Listar alimentos");
            System.out.println("4) Buscar alimento");
            System.out.println("5) Eliminar alimento");
            System.out.println("6) Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = entrada.nextInt();
            entrada.nextLine();
            switch (opcion) {
                //------------------------//
                //--|registrar_alimento|--//
                //------------------------//
                case 1:
                    int id = total + 1;
                    System.out.println("registro del alimento");
                    System.out.println("id del alimento a registrar: " + id);
                    System.out.print("nombre del alimento: ");
                    nombres[total] = entrada.nextLine();
                    System.out.print("tipo de alimento: ");
                    tipos[total] = entrada.nextLine();
                    System.out.print("cantidad en gramos: ");
                    cantidades[total] = entrada.nextDouble();
                    System.out.print("calorias: ");
                    calorias[total] = entrada.nextDouble();
                    System.out.print("proteinas en gramos: ");
                    proteinas[total] = entrada.nextDouble();
                    System.out.print("carbohidratos en gramos: ");
                    carbohidratos[total] = entrada.nextDouble();
                    System.out.print("grasas en gramos: ");
                    grasas[total] = entrada.nextDouble();
                    entrada.nextLine();
                    System.out.println("Alimento registrado correctamente.");
                    total++;
                    break;
                //---------------------//
                //--|editar_alimento|--//
                //---------------------//
                case 2:
                    if (total == 0) {
                        System.out.println("No existen alimentos registrados.");
                        break;
                    }
                    System.out.println("Datos de los alimentos");
                    for (int i = 0; i < total; i++) {
                        System.out.println("ID: " + (i + 1) + " | Alimento: " + nombres[i] + " | Tipo: " + tipos[i] + " | Cantidad: " + cantidades[i] + " g | Calorias: " + calorias[i] + " kcal | Proteinas: " + proteinas[i] + " g | Carbohidratos: " + carbohidratos[i] + " g | Grasas: " + grasas[i] + " g");
                    }
                    System.out.print("Ingrese el ID del alimento: ");
                    int idBuscar = entrada.nextInt();
                    entrada.nextLine();
                    if (idBuscar >= 1 && idBuscar <= total) {
                        int posicion = idBuscar - 1;
                        System.out.println("Editar el dato del alimento");
                        System.out.print("Nuevo nombre del alimento: ");
                        nombres[posicion] = entrada.nextLine();
                        System.out.print("Nuevo tipo de alimento: ");
                        tipos[posicion] = entrada.nextLine();
                        System.out.print("Nueva cantidad en gramos: ");
                        cantidades[posicion] = entrada.nextDouble();
                        System.out.print("Nuevas calorias: ");
                        calorias[posicion] = entrada.nextDouble();
                        System.out.print("Nuevas proteinas en gramos: ");
                        proteinas[posicion] = entrada.nextDouble();
                        System.out.print("Nuevos carbohidratos en gramos: ");
                        carbohidratos[posicion] = entrada.nextDouble();
                        System.out.print("Nuevas grasas en gramos: ");
                        grasas[posicion] = entrada.nextDouble();
                        entrada.nextLine();
                        System.out.println("Alimento actualizado correctamente.");
                    } else {
                        System.out.println("ID no encontrada.");
                    }
                    break;
                //----------------------//
                //--|listar_alimentos|--//
                //----------------------//
                case 3:
                    if (total == 0) {
                        System.out.println("No existen alimentos registrados.");
                    } else {
                        System.out.println("Lista de alimentos");
                        for (int i = 0; i < total; i++) {
                            System.out.println("ID: " + (i + 1) + " | Alimento: " + nombres[i] + " | Tipo: " + tipos[i] + " | Cantidad: " + cantidades[i] + " g | Calorias: " + calorias[i] + " kcal | Proteinas: " + proteinas[i] + " g | Carbohidratos: " + carbohidratos[i] + " g | Grasas: " + grasas[i] + " g");
                        }
                    }
                    break;
                //---------------------//
                //--|buscar_alimento|--//
                //---------------------//
                case 4:
                    if (total == 0) {
                        System.out.println("No existen alimentos registrados.");
                        break;
                    }
                    System.out.println("busqueda de alimento");
                    System.out.print("ingresa la id para buscar alimento: ");
                    int idBusqueda = entrada.nextInt();
                    entrada.nextLine();
                    if (idBusqueda >= 1 && idBusqueda <= total) {
                        int posicion = idBusqueda - 1;
                        System.out.println("Datos del alimento encontrado:");
                        System.out.println("ID: " + idBusqueda + " | Alimento: " + nombres[posicion] + " | Tipo: " + tipos[posicion] + " | Cantidad: " + cantidades[posicion] + " g | Calorias: " + calorias[posicion] + " kcal | Proteinas: " + proteinas[posicion] + " g | Carbohidratos: " + carbohidratos[posicion] + " g | Grasas: " + grasas[posicion] + " g");
                    } else {
                        System.out.println("ID no encontrada.");
                    }
                    break;
                //-----------------------//
                //--|eliminar_alimento|--//
                //-----------------------//
                case 5:
                    if (total == 0) {
                        System.out.println("No existen alimentos registrados.");
                        break;
                    }
                    System.out.println("Datos de los alimentos");
                    for (int i = 0; i < total; i++) {
                        System.out.println("ID: " + (i + 1) + " | Alimento: " + nombres[i] + " | Tipo: " + tipos[i] + " | Cantidad: " + cantidades[i] + " g | Calorias: " + calorias[i] + " kcal | Proteinas: " + proteinas[i] + " g | Carbohidratos: " + carbohidratos[i] + " g | Grasas: " + grasas[i] + " g");
                    }
                    System.out.print("Ingrese el ID del alimento a eliminar: ");
                    int idEliminar = entrada.nextInt();
                    entrada.nextLine();
                    if (idEliminar >= 1 && idEliminar <= total) {
                        int posicion = idEliminar - 1;
                        for (int i = posicion; i < total - 1; i++) {
                            nombres[i] = nombres[i + 1];
                            tipos[i] = tipos[i + 1];
                            cantidades[i] = cantidades[i + 1];
                            calorias[i] = calorias[i + 1];
                            proteinas[i] = proteinas[i + 1];
                            carbohidratos[i] = carbohidratos[i + 1];
                            grasas[i] = grasas[i + 1];
                        }
                        total--;
                        System.out.println("Alimento eliminado correctamente.");
                    } else {
                        System.out.println("ID no encontrada.");
                    }
                    break;
                //------------------------------//
                //--|salir_del_menu_principal|--//
                //------------------------------//
                case 6:
                    System.out.println("Gracias por utilizar Alimentos Nutritivos.");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        } while (opcion != 6);
        entrada.close();
    }
}