package vista;
import control.MiLista;
import java.awt.*;
import java.awt.event.*;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.GregorianCalendar;
import javax.swing.*;
import modelo.Cliente;

public class Application extends JFrame{

    /* ====================================
     * VARIABLES DE INSTANCIA (ATRIBUTOS)
     * ==================================== */
    
    // Componentes gráficos (AWT/Swing)
    private JLabel numeroLabel, nombreLabel, fechaNacLabel, saldoLabel, saldoMaxLabel;
    private TextField numeroField, nombreField, fechaNacField, saldoField, saldoMaxField;
    private JButton primerButton, anteriorButton, nextButton, ultimoButton, borrarButton, insertarButton, ordenarButton, modificarButton, aceptarButton, cancelarButton;
    
    private JLabel errorLabel;
    
    private MiLista lista;
    private int operacion = 0; // indicador de la operación a realizar 0=Navegar, 1=Borrar, 2=Insertar, 3=Modificar
    private Cliente clienteBackup; // Para guardar la copia del cliente actual, por si sufre modificaciones pero al final no queremos aplicarlas

    private boolean focusIsSet = false; // Bandera para controlar el foco inicial

    /* ====================================
     * CONSTRUCTOR
     * ==================================== */
    
    public Application() {
        super("Gonzalo Requena Eslava");
        
        // 1. INICIALIZACIÓN DE DATOS (MODELO)
        lista = new MiLista();
        GregorianCalendar fechaPaco = new GregorianCalendar(1999, Calendar.DECEMBER, 22); // Diciembre es 11
        Cliente paco = new Cliente(3, "Paco", fechaPaco, 250000);
        paco.setSaldo(20000);
        lista.insertar(paco);
        lista.insertar(new Cliente(5, "Lucia", new GregorianCalendar(2003, Calendar.MARCH, 13), 160000));
        lista.insertar(new Cliente(1, "Fernando", new GregorianCalendar(1989, Calendar.OCTOBER, 5), 235000));
        lista.insertar(new Cliente(2, "Carla", new GregorianCalendar(1994, Calendar.AUGUST, 20), 212500));
        lista.insertar(new Cliente(4, "Ana", new GregorianCalendar(1981, Calendar.MAY, 29), 480000));
        
        
        // 2. CREACIÓN DE COMPONENTES GRÁFICOS
        
        // Etiquetas
        numeroLabel = new JLabel("Numero: ");
        nombreLabel = new JLabel("Nombre: ");
        fechaNacLabel = new JLabel("Fecha de nacimiento: ");
        saldoLabel = new JLabel("Saldo: ");
        saldoMaxLabel = new JLabel("Saldo maximo: ");
        
        // Campos de texto (Text fields)
        numeroField = new TextField(10);
        nombreField = new TextField(10);
        fechaNacField = new TextField(10);
        saldoField = new TextField(10);
        saldoMaxField = new TextField(10);
        
        // Botones de navegación
        primerButton = new JButton("|<--");
        anteriorButton = new JButton("<--");
        nextButton = new JButton("-->");
        ultimoButton = new JButton("-->|");
        borrarButton = new JButton("Borrar");
        insertarButton = new JButton("Insertar");
        ordenarButton = new JButton("Ordenar");
        modificarButton = new JButton("Modificar");
        aceptarButton = new JButton("Aceptar y guardar");
        cancelarButton = new JButton("Cancelar y salir");
        
        // Etiqueta de error
        errorLabel = new JLabel("");
        errorLabel.setForeground(Color.RED);
        errorLabel.setHorizontalAlignment(SwingConstants.CENTER); // Centrar el texto
        // Se añaden 5 píxeles de margen superior e inferior.
        errorLabel.setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 0)); 
        
        // 3. ORGANIZACIÓN DEL LAYOUT (CONTENEDORES)
        
        // Panel para las etiquetas (izquierda)
        JPanel labelPanel = new JPanel(new GridLayout(0, 1));
        labelPanel.add(numeroLabel);
        labelPanel.add(nombreLabel);
        labelPanel.add(fechaNacLabel);
        labelPanel.add(saldoLabel);
        labelPanel.add(saldoMaxLabel);

        // Panel para los campos de texto (derecha)
        JPanel fieldPanel = new JPanel(new GridLayout(0, 1, 5, 5));
        fieldPanel.add(numeroField);
        fieldPanel.add(nombreField);
        fieldPanel.add(fechaNacField);
        fieldPanel.add(saldoField);
        fieldPanel.add(saldoMaxField);
        
        // Panel para los botones (abajo). Hay que hacer un panel para cada fila de botones y luego agruparlos en un panel general
        JPanel botonesPanel1 = new JPanel(new GridLayout(1, 4, 5, 5));
        botonesPanel1.add(primerButton);
        botonesPanel1.add(anteriorButton);
        botonesPanel1.add(nextButton);
        botonesPanel1.add(ultimoButton);
        
        JPanel botonesPanel2 = new JPanel(new GridLayout(1, 4, 5, 5));
        botonesPanel2.add(borrarButton);
        botonesPanel2.add(insertarButton);
        botonesPanel2.add(ordenarButton);
        botonesPanel2.add(modificarButton);
        
        JPanel botonesPanel3 = new JPanel(new GridLayout(1, 2, 5, 5));
        botonesPanel3.add(aceptarButton);
        botonesPanel3.add(cancelarButton);
        
        JPanel botonesPanelGeneral = new JPanel(new GridLayout(3, 1, 5, 5));
        botonesPanelGeneral.add(botonesPanel1);
        botonesPanelGeneral.add(botonesPanel2);
        botonesPanelGeneral.add(botonesPanel3);
        
        // Panel principal (combina todos los paneles)
        JPanel contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        contentPanel.add(errorLabel, BorderLayout.NORTH); // etiqueta para errores arriba de los otro campos
        contentPanel.add(labelPanel, BorderLayout.WEST);
        contentPanel.add(fieldPanel, BorderLayout.CENTER);
        contentPanel.add(botonesPanelGeneral, BorderLayout.SOUTH);

        setContentPane(contentPanel);
        
        // 4. CONFIGURACIÓN DE EVENTOS (LISTENERS)
        
        // Lógica del botón "Primero"
        primerButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                lista.irPrimero();
                mostrar(); // éste llama internamente a actualizarBotonesNavegacion() para gestionar el estado del botón
            }
        });
        
        // Lógica del botón "Anterior"
        anteriorButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                lista.retroceder();
                mostrar(); // éste llama internamente a actualizarBotonesNavegacion() para gestionar el estado del botón
            }
        });
        
        // Lógica del botón "Siguiente"
        nextButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                lista.avanzar();
                mostrar(); // éste llama internamente a actualizarBotonesNavegacion() para gestionar el estado del botón
            }
        });
        
        // Lógica del botón "Último"
        ultimoButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                lista.irUltimo();
                mostrar(); // éste llama internamente a actualizarBotonesNavegacion() para gestionar el estado del botón
            }
        });
        
        // Lógica del botón "Borrar"
        borrarButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                operacion = 1;
                activarBotonesNavegacion(false);
                activarBotonesAccion(false);
                botonesPanel3.setVisible(true);
                mostrar();
            }
        });
        
        // Lógica del botón "Insertar"
        insertarButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                operacion = 2;
                activarBotonesNavegacion(false);
                activarBotonesAccion(false);
                botonesPanel3.setVisible(true);
                setCamposEditables(true);
                
                // Limpiar el mensaje de error al iniciar la inserción
                errorLabel.setText("");
                
                // Limpiar campos para la nueva entrada
                numeroField.setText("");
                nombreField.setText("");
                fechaNacField.setText("");
                saldoField.setText("");
                saldoMaxField.setText("");

                numeroField.requestFocus();
            }
        });
        
        // Lógica del botón "Ordenar"
        ordenarButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Collections.sort(lista.getLista(), new Comparator<Cliente>() {
                @Override
                    public int compare(Cliente cli1, Cliente cli2) {
                        return cli1.getNumero() - cli2.getNumero();
                    }
                });
                lista.irPrimero();
                mostrar();
            }
        });
        
        // Lógica del botón "Modificar"
        modificarButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                operacion = 3;
                
                // Limpiar el mensaje de error al iniciar la inserción
                errorLabel.setText("");
                
                // Crear el BACKUP antes de que el usuario edite
                clienteBackup = (Cliente) lista.getClienteActual().clone();
                
                activarBotonesNavegacion(false);
                activarBotonesAccion(false);
                botonesPanel3.setVisible(true);
                setCamposEditables(true);
                numeroField.setEditable(false); // depende de si quieres que el nº sea editable o no
                nombreField.requestFocus();

            }
        });
        
        // Lógica del botón "Aceptar y guardar"
        aceptarButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                errorLabel.setText(""); // dejamos listo el label para ir añadiendo los posibles mensajes de errores
                try { 
                // 1. Validar y leer los datos introducidos por el usuario en la interfaz
                int numero = control.Errores.validarInt(numeroField.getText(), "Número");
                String nombre = control.Errores.validarString(nombreField.getText(), "Nombre"); 
                GregorianCalendar fechaNac = control.Errores.validarFechaNacimiento(fechaNacField.getText()); 
                float saldo = control.Errores.validarFloat(saldoField.getText(), "Saldo");
                float saldoMax = control.Errores.validarFloat(saldoMaxField.getText(), "Saldo Máximo");

                // 2. Validación del saldo respecto a saldo máximo
                control.Errores.validarLogicaSaldo(saldo, saldoMax); 
                
                // 3. Ejecutar la operación si la validación es correcta
                switch (operacion) {
                    case 1:
                        // MODO BORRAR
                        lista.borrarActual();
                        if (lista.isVacio()) {
                            numeroField.setText("");
                            nombreField.setText("");
                            fechaNacField.setText("");
                            saldoField.setText("");
                            saldoMaxField.setText("");
                            actualizarBotones();
                            errorLabel.setText("");
                        } else {
                            mostrar(); // éste llama internamente a actualizarBotones() para gestionar el estado de los botones
                        }
                        break;
                    case 2:
                        // MODO INSERTAR
                        
                        // Primero comprueba que el número no está duplicado
                        if (lista.existeNumeroCliente(numero)) {
                            // Lanzamos una excepción que será capturada abajo para mostrarse en el JLabel rojo
                            throw new IllegalArgumentException("Ya existe un cliente con el número " + numero + ". Por favor, elige otro.");
                        }

                        // Crear y añadir un nuevo cliente
                        Cliente nuevoCliente = new Cliente(numero, nombre, fechaNac, saldoMax);
                        nuevoCliente.setSaldo(saldo);
                        lista.insertar(nuevoCliente);
                        lista.irUltimo();
                        mostrar(); // mostrar() se encarga de ajustar los botones de navegación y acción
                        break;
                    case 3:
                        // MODO MODIFICAR
                        Cliente clienteActual = lista.getClienteActual();
                        // Aplicar las modificaciones
                        // El número no se modifica, sólo se valida que no esté vacío.
                        clienteActual.setNombre(nombre);
                        clienteActual.setFechaNac(fechaNac);
                        clienteActual.setSaldoMax(saldoMax);
                        clienteActual.setSaldo(saldo); // Usa el setter con validación
                        mostrar(); // mostrar() se encarga de ajustar los botones de navegación y acción
                        break;
                    default:
                        activarBotonesNavegacion(true); 
                        activarBotonesAccion(true);
                        break;
                }
                
                // Salir del botón Aceptar y volver al modo Navegación
                operacion = 0;
                setCamposEditables(false);
                botonesPanel3.setVisible(false);
                
                // Llama a actualizarBotones para restablecer el estado de la UI
                actualizarBotones();
                
                } catch (NumberFormatException ex) {
                    // Captura errores de formato (int/float)
                    errorLabel.setText(ex.getMessage()); 
                } catch (IllegalArgumentException ex) {
                    // Captura errores de Saldo (lógica) o errores de Fecha (formato/rango)
                    errorLabel.setText(ex.getMessage()); 
                }
            }
        });
        
        // Lógica del botón "Cancelar y salir"
        cancelarButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                switch (operacion) {
                    case 1:
                        // MODO BORRAR: se anula la eliminación sin afectar a la lista
                        break;
                    case 2:
                        // MODO INSERTAR: simplemente se descartan los datos introducidor en los campos
                        if (!lista.isVacio()) { // En estos casos, solo restauramos la UI
                        mostrar(); // Muestra el cliente actual (si no se borró)
                        }
                        break;
                    case 3:
                        // MODO MODIFICAR: Restauramos el objeto original del backup
                        lista.modificarActual(clienteBackup);
                        mostrar();
                        break;
                    default:
                        break;
                }
                
                // Salir del botón Cancelar y volver al modo Navegación
                operacion = 0;
                setCamposEditables(false);
                actualizarBotones();
                botonesPanel3.setVisible(false);
                // Limpiamos el mensaje de error al cancelar
                errorLabel.setText("");

            }
        });
        
        // 5. INICIALIZACIÓN DE LA VISTA (ESTADO INICIAL)
        
        if (lista.isVacio()) {
            numeroField.setText("");
            nombreField.setText("");
            fechaNacField.setText("");
            saldoField.setText("");
            saldoMaxField.setText("");
        } else {
            mostrar(); // llama a actualizarBotonesNavegacion() y todo queda ajustado
            setCamposEditables(false);
        }

        actualizarBotones(); // se llama a este método nada más iniciar para establecer el estado de los botones
        botonesPanel3.setVisible(false);
//        setResizable(false); // Asegura que no se pueda redimensionar
        
    }
    
    /* ====================================
     * MÉTODOS DE LA CLASE
     * ==================================== */
    
    private void mostrar() {
        Cliente cli = lista.getClienteActual();
        GregorianCalendar fecha = cli.getFechaNac();
        String fechaNacString = String.format("%02d/%02d/%d", 
        fecha.get(Calendar.DAY_OF_MONTH), 
        fecha.get(Calendar.MONTH) + 1, // Calendar: Enero es 0, sumamos 1
        fecha.get(Calendar.YEAR)
        );
        numeroField.setText(String.valueOf(cli.getNumero()));
        nombreField.setText(cli.getNombre());
        fechaNacField.setText(fechaNacString);
        saldoField.setText(String.valueOf(cli.getSaldo()));
        saldoMaxField.setText(String.valueOf(cli.getSaldoMax()));
        
        actualizarBotones(); // nos aseguramos de que los botones de navegación reflejen la posición actual
    }
    
    // método centralizado para controlar que los botones de navegación (panel 1) y acción (panel 2) están activados o no cuando corresponda
    private void actualizarBotones() {
        // para mantener los botones desactivados siempre que no se esté en navegación    
        if (operacion != 0) {
            return; 
        }

        // Caso 1: Lista vacía
        if (lista.isVacio()) {
        activarBotonesNavegacion(false); // Desactiva todos los de navegación
        activarBotonesAccion(false);    // Desactiva Borrar, Ordenar, Modificar.
        // El botón Insertar siempre debe estar disponible si la lista está vacía para incluir nuevos clientes
        insertarButton.setEnabled(true); 
        return;
    }

        // Caso 2: Lista con un único cliente
        if (lista.getLista().size() == 1) {
            activarBotonesNavegacion(false); // Desactiva todos los de navegación
            activarBotonesAccion(true);      // Activa todos los de acción (Borrar, Insertar, Ordenar, Modificar)
            return;
        }
        
        // Caso 3: Lista con varios clientes
        activarBotonesAccion(true); // Activamos por defecto los botones de acción, ya que hay clientes

        // Botones de Retroceso (Primero y Anterior)
        if (lista.esPrimero()) {
            primerButton.setEnabled(false);
            anteriorButton.setEnabled(false);
        } else {
            primerButton.setEnabled(true);
            anteriorButton.setEnabled(true);
        }

        // Botones de Avance (Siguiente y Último)
        if (lista.esUltimo()) {
            nextButton.setEnabled(false);
            ultimoButton.setEnabled(false);
        } else {
            nextButton.setEnabled(true);
            ultimoButton.setEnabled(true);
        }
    }
    private void activarBotonesNavegacion(boolean activar) {
        // Botones de Navegación (Panel 1)
        primerButton.setEnabled(activar);
        anteriorButton.setEnabled(activar);
        nextButton.setEnabled(activar);
        ultimoButton.setEnabled(activar);
    }
    
    private void activarBotonesAccion(boolean activar) {
        // Botones de Acción (Panel 2)
        borrarButton.setEnabled(activar);
        insertarButton.setEnabled(activar);
        ordenarButton.setEnabled(activar);
        modificarButton.setEnabled(activar);
    }
    
    private void setCamposEditables(boolean editable) {
        numeroField.setEditable(editable);
        nombreField.setEditable(editable);
        fechaNacField.setEditable(editable);
        saldoField.setEditable(editable);
        saldoMaxField.setEditable(editable);
    }
    
    private void setFocus() {
        if (!focusIsSet) {
            numeroField.requestFocus();
            focusIsSet = true;
        }
    }
    
    /* ====================================
     * MÉTODO PRINCIPAL (MAIN)
     * ==================================== */
    
    public static void main(String[] args) {
        final Application app = new Application();
        
        // 1. Configuración del cierre de ventana y el foco.
        app.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0); // Termina la aplicación al cerrar la ventana
            }

            public void windowActivated(WindowEvent e) {
                app.setFocus(); // Establece el foco inicial
            }
        });
        
        // 2. Muestra la ventana.
        app.pack(); // Ajusta el tamaño de la ventana a sus componentes
        app.setVisible(true);
    }
    
}
