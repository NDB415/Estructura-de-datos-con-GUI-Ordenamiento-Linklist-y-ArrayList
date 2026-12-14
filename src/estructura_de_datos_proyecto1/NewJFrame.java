/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package estructura_de_datos_proyecto1;

import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import static java.lang.System.exit;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.RowFilter;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

/*
Nombre Del Estudiante: Nelson Daniel Dinarte Benson
Cédula: 118710781
Asignatura: Estructura de Datos
Código: 00825
Tutor: ALEXIS JOSE RODRIGUEZ LEON
Grupo: 03
Centro Universitario: Sede universitaria San José
Periodo Académico: Primer Cuatrimestre 
Año: 2024
*/


/**
 *
 * @author nelso
 */
public class NewJFrame extends javax.swing.JFrame {
  
    DefaultTableModel modelo = new DefaultTableModel();
    //ArrayList<Evento> listaEventos = new ArrayList<Evento>();
    List<Evento> listaEventos = new LinkedList<>();

    public NewJFrame() {
        initComponents();
        modelo.addColumn("ID");
        modelo.addColumn("Años");
        modelo.addColumn("Mes");
        modelo.addColumn("Dia");
        modelo.addColumn("Horas");
        modelo.addColumn("Deporte");
        modelo.addColumn("Nombre Competicion");
        modelo.addColumn("Pais Competicion");
        modelo.addColumn("EquipoA");
        modelo.addColumn("EquipoB");
        txt_id.setEnabled(false);
        txt_id1.setEnabled(false);
        refrescarTabla();
        tablabe();
        tablale();
        tablaed();
        tablacv();
        agregarListeners();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jtab_Registro = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        jcb_Deporte = new javax.swing.JComboBox<>();
        txt_id = new javax.swing.JTextField();
        jtxt_NombreCompeticion = new javax.swing.JTextField();
        jtxt_PaisCompeticion = new javax.swing.JTextField();
        jScrollPane2 = new javax.swing.JScrollPane();
        tbl_tabla = new javax.swing.JTable();
        jtxt_EquipoB = new javax.swing.JTextField();
        jbtn_Registrar1 = new javax.swing.JButton();
        jbtn_Salir1 = new javax.swing.JButton();
        jLabel17 = new javax.swing.JLabel();
        jtxt_EquipoA = new javax.swing.JTextField();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        jcb_Anios = new javax.swing.JComboBox<>();
        jcb_Mes = new javax.swing.JComboBox<>();
        jLabel25 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        jcb_Dia = new javax.swing.JComboBox<>();
        jcb_Hora = new javax.swing.JComboBox<>();
        jLabel14 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane4 = new javax.swing.JScrollPane();
        jtableLE = new javax.swing.JTable();
        jLabel7 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jtableBE = new javax.swing.JTable();
        jbtn_editar = new javax.swing.JButton();
        jbtn_Eliminar = new javax.swing.JButton();
        jtxt_EquipoB1 = new javax.swing.JTextField();
        jLabel27 = new javax.swing.JLabel();
        jcb_Anios1 = new javax.swing.JComboBox<>();
        jcb_Mes1 = new javax.swing.JComboBox<>();
        jLabel28 = new javax.swing.JLabel();
        jLabel29 = new javax.swing.JLabel();
        jtxt_EquipoA1 = new javax.swing.JTextField();
        jLabel30 = new javax.swing.JLabel();
        jLabel31 = new javax.swing.JLabel();
        jcb_Dia1 = new javax.swing.JComboBox<>();
        jLabel32 = new javax.swing.JLabel();
        jcb_Hora1 = new javax.swing.JComboBox<>();
        jLabel33 = new javax.swing.JLabel();
        jLabel34 = new javax.swing.JLabel();
        jcb_Deporte1 = new javax.swing.JComboBox<>();
        txt_id1 = new javax.swing.JTextField();
        jtxt_NombreCompeticion1 = new javax.swing.JTextField();
        jtxt_PaisCompeticion1 = new javax.swing.JTextField();
        jLabel35 = new javax.swing.JLabel();
        jLabel36 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        jtableED = new javax.swing.JTable();
        jLabel15 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jbtn_seleccionequipoa = new javax.swing.JButton();
        jbtn_quicksortequipoa = new javax.swing.JButton();
        jbtn_seleccionequipob = new javax.swing.JButton();
        jbtn_quicksortequipob = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        jScrollPane5 = new javax.swing.JScrollPane();
        jtableCV = new javax.swing.JTable();
        jcb_horafinalBE1 = new javax.swing.JComboBox<>();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jcb_añoBE1 = new javax.swing.JComboBox<>();
        jcb_mesBE1 = new javax.swing.JComboBox<>();
        jcb_horainicioBE1 = new javax.swing.JComboBox<>();
        jLabel13 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jcb_Deporte.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Futbol.", "Beisbol.", "Voleibol.", "Basquetbol.", "Futbol Americano.", "Balonmano.", "Rugby.", "Hockey. " }));

        tbl_tabla.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        tbl_tabla.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbl_tablaMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tbl_tabla);

        jbtn_Registrar1.setText("Registrar");
        jbtn_Registrar1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtn_Registrar1ActionPerformed(evt);
            }
        });

        jbtn_Salir1.setText("Salir");
        jbtn_Salir1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtn_Salir1ActionPerformed(evt);
            }
        });

        jLabel17.setText("Mes del Evento");

        jLabel18.setText("Hora del Evento");

        jLabel19.setText("DIa del Evento");

        jLabel20.setText("Deporte");

        jLabel21.setText("Nombre de la competición ");

        jLabel22.setText("Pais de la Competición");

        jLabel23.setText("Equipo A");

        jLabel24.setText("Equipo B");

        jcb_Anios.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1900", "1901", "1902", "1903", "1904", "1905", "1906", "1907", "1908", "1909", "1910", "1911", "1912", "1913", "1914", "1915", "1916", "1917", "1918", "1919", "1920", "1921", "1922", "1923", "1924", "1925", "1926", "1927", "1928", "1929", "1930", "1931", "1932", "1933", "1934", "1935", "1936", "1937", "1938", "1939", "1940", "1941", "1942", "1943", "1944", "1945", "1946", "1947", "1948", "1949", "1950", "1951", "1952", "1953", "1954", "1955", "1956", "1957", "1958", "1959", "1960", "1961", "1962", "1963", "1964", "1965", "1966", "1967", "1968", "1969", "1970", "1971", "1972", "1973", "1974", "1975", "1976", "1977", "1978", "1979", "1980", "1981", "1982", "1983", "1984", "1985", "1986", "1987", "1988", "1989", "1990", "1991", "1992", "1993", "1994", "1995", "1996", "1997", "1998", "1999", "2000", "2001", "2002", "2003", "2004", "2005", "2006", "2007", "2008", "2009", "2010", "2011", "2012", "2013", "2014", "2015", "2016", "2017", "2018", "2019", "2020", "2021", "2022", "2023", "2024" }));
        jcb_Anios.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jcb_AniosActionPerformed(evt);
            }
        });

        jcb_Mes.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12" }));

        jLabel25.setText("ID Del Evento");

        jLabel26.setText("Año del Evento");

        jcb_Dia.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31" }));

        jcb_Hora.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "00:00", "00:30", "01:00", "01:30", "02:00", "02:30", "03:00", "03:30", "04:00", "04:30", "05:00", "05:30", "06:00", "06:30", "07:00", "07:30", "08:00", "08:30", "09:00", "09:30", "10:00", "10:30", "11:00", "11:30", "12:00", "12:30", "13:00", "13:30", "14:00", "14:30", "15:00", "15:30", "16:00", "16:30", "17:00", "17:30", "18:00", "18:30", "19:00", "19:30", "20:00", "20:30", "21:00", "21:30", "22:00", "22:30", "23:00", "23:30" }));

        jLabel14.setFont(new java.awt.Font("Segoe UI", 0, 48)); // NOI18N
        jLabel14.setText("Registro de Eventos");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(58, 58, 58)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(1, 1, 1)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel25)
                            .addComponent(jcb_Dia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jcb_Anios, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel26)
                            .addComponent(jLabel17)
                            .addComponent(jcb_Mes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel19)))
                    .addComponent(txt_id, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(228, 228, 228)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jcb_Deporte, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel20)
                    .addComponent(jtxt_NombreCompeticion)
                    .addComponent(jLabel21)
                    .addComponent(jLabel22)
                    .addComponent(jcb_Hora, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel18)
                    .addComponent(jtxt_PaisCompeticion, javax.swing.GroupLayout.PREFERRED_SIZE, 174, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel23)
                    .addComponent(jtxt_EquipoA, javax.swing.GroupLayout.PREFERRED_SIZE, 148, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel24)
                    .addComponent(jtxt_EquipoB, javax.swing.GroupLayout.PREFERRED_SIZE, 148, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jbtn_Registrar1)
                        .addGap(134, 134, 134)
                        .addComponent(jbtn_Salir1)))
                .addGap(200, 200, 200))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(34, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 1179, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(30, 30, 30))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel14)
                        .addGap(434, 434, 434))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel14)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 37, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel25)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txt_id, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(jLabel26)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jcb_Anios, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel17)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jcb_Mes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel19)
                        .addGap(11, 11, 11)
                        .addComponent(jcb_Dia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel18)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jcb_Hora, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(jLabel20))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jcb_Deporte, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel23)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jtxt_EquipoA, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(62, 62, 62))
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(jPanel1Layout.createSequentialGroup()
                                    .addGap(22, 22, 22)
                                    .addComponent(jtxt_EquipoB, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addComponent(jLabel24)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel21)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jtxt_NombreCompeticion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(jLabel22)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jtxt_PaisCompeticion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jbtn_Salir1)
                            .addComponent(jbtn_Registrar1))))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(22, 22, 22))
        );

        jtab_Registro.addTab("Registro de Eventos", jPanel1);

        jtableLE.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        jScrollPane4.setViewportView(jtableLE);

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 48)); // NOI18N
        jLabel7.setText("Todos los Eventos ");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(23, 23, 23)
                        .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 1197, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(412, 412, 412)
                        .addComponent(jLabel7)))
                .addContainerGap(23, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(jLabel7)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 670, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(28, Short.MAX_VALUE))
        );

        jtab_Registro.addTab("Listado de Eventos", jPanel2);

        jtableBE.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        jtableBE.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jtableBEMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jtableBE);

        jbtn_editar.setText("Editar");
        jbtn_editar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtn_editarActionPerformed(evt);
            }
        });

        jbtn_Eliminar.setText("Eliminar");
        jbtn_Eliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtn_EliminarActionPerformed(evt);
            }
        });

        jLabel27.setText("Equipo B");

        jcb_Anios1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1900", "1901", "1902", "1903", "1904", "1905", "1906", "1907", "1908", "1909", "1910", "1911", "1912", "1913", "1914", "1915", "1916", "1917", "1918", "1919", "1920", "1921", "1922", "1923", "1924", "1925", "1926", "1927", "1928", "1929", "1930", "1931", "1932", "1933", "1934", "1935", "1936", "1937", "1938", "1939", "1940", "1941", "1942", "1943", "1944", "1945", "1946", "1947", "1948", "1949", "1950", "1951", "1952", "1953", "1954", "1955", "1956", "1957", "1958", "1959", "1960", "1961", "1962", "1963", "1964", "1965", "1966", "1967", "1968", "1969", "1970", "1971", "1972", "1973", "1974", "1975", "1976", "1977", "1978", "1979", "1980", "1981", "1982", "1983", "1984", "1985", "1986", "1987", "1988", "1989", "1990", "1991", "1992", "1993", "1994", "1995", "1996", "1997", "1998", "1999", "2000", "2001", "2002", "2003", "2004", "2005", "2006", "2007", "2008", "2009", "2010", "2011", "2012", "2013", "2014", "2015", "2016", "2017", "2018", "2019", "2020", "2021", "2022", "2023", "2024" }));
        jcb_Anios1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jcb_Anios1ActionPerformed(evt);
            }
        });

        jcb_Mes1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12" }));

        jLabel28.setText("Mes del Evento");

        jLabel29.setText("ID Del Evento");

        jLabel30.setText("Año del Evento");

        jLabel31.setText("Hora del Evento");

        jcb_Dia1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31" }));

        jLabel32.setText("DIa del Evento");

        jcb_Hora1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "00:00", "00:30", "01:00", "01:30", "02:00", "02:30", "03:00", "03:30", "04:00", "04:30", "05:00", "05:30", "06:00", "06:30", "07:00", "07:30", "08:00", "08:30", "09:00", "09:30", "10:00", "10:30", "11:00", "11:30", "12:00", "12:30", "13:00", "13:30", "14:00", "14:30", "15:00", "15:30", "16:00", "16:30", "17:00", "17:30", "18:00", "18:30", "19:00", "19:30", "20:00", "20:30", "21:00", "21:30", "22:00", "22:30", "23:00", "23:30" }));

        jLabel33.setText("Deporte");

        jLabel34.setText("Nombre de la competición ");

        jcb_Deporte1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Futbol.", "Beisbol.", "Voleibol.", "Basquetbol.", "Futbol Americano.", "Balonmano.", "Rugby.", "Hockey. " }));

        jLabel35.setText("Pais de la Competición");

        jLabel36.setText("Equipo A");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(49, 49, 49)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(1, 1, 1)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel29)
                            .addComponent(jcb_Dia1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jcb_Anios1, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel30)
                            .addComponent(jLabel28)
                            .addComponent(jcb_Mes1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel32)))
                    .addComponent(txt_id1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(319, 319, 319)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jcb_Deporte1, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel33)
                    .addComponent(jtxt_NombreCompeticion1)
                    .addComponent(jLabel34)
                    .addComponent(jLabel35)
                    .addComponent(jcb_Hora1, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel31)
                    .addComponent(jtxt_PaisCompeticion1, javax.swing.GroupLayout.PREFERRED_SIZE, 174, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel36)
                    .addComponent(jtxt_EquipoA1, javax.swing.GroupLayout.PREFERRED_SIZE, 148, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel27)
                    .addComponent(jtxt_EquipoB1, javax.swing.GroupLayout.PREFERRED_SIZE, 148, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(179, 179, 179))
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(352, 352, 352)
                        .addComponent(jbtn_editar, javax.swing.GroupLayout.PREFERRED_SIZE, 154, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(204, 204, 204)
                        .addComponent(jbtn_Eliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 154, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 1211, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(17, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jcb_Deporte1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel36)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jLabel27)
                                        .addGap(28, 28, 28))
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(jPanel3Layout.createSequentialGroup()
                                                .addGap(62, 62, 62)
                                                .addComponent(jtxt_EquipoB1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addComponent(jtxt_EquipoA1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel34)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jtxt_NombreCompeticion1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(jLabel35)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jtxt_PaisCompeticion1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 64, Short.MAX_VALUE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel29)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(txt_id1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(12, 12, 12)
                                .addComponent(jLabel30)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jcb_Anios1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jLabel28)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jcb_Mes1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jLabel32)
                                .addGap(11, 11, 11)
                                .addComponent(jcb_Dia1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel31)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jcb_Hora1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(12, 12, 12)
                                .addComponent(jLabel33)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jbtn_editar)
                    .addComponent(jbtn_Eliminar))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 435, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20))
        );

        jtab_Registro.addTab("Busqueda y Edicion", jPanel3);

        jtableED.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        jScrollPane3.setViewportView(jtableED);

        jLabel15.setFont(new java.awt.Font("Segoe UI", 0, 48)); // NOI18N
        jLabel15.setText("Lista de Eventos Deportivos");

        jLabel1.setText("Equipo A");

        jLabel2.setText("Equipo B");

        jbtn_seleccionequipoa.setText("Seleccion");
        jbtn_seleccionequipoa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtn_seleccionequipoaActionPerformed(evt);
            }
        });

        jbtn_quicksortequipoa.setText("Quicksort");
        jbtn_quicksortequipoa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtn_quicksortequipoaActionPerformed(evt);
            }
        });

        jbtn_seleccionequipob.setText("Seleccion");
        jbtn_seleccionequipob.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtn_seleccionequipobActionPerformed(evt);
            }
        });

        jbtn_quicksortequipob.setText("Quicksort");
        jbtn_quicksortequipob.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtn_quicksortequipobActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addGap(0, 42, Short.MAX_VALUE)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 1166, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(35, 35, 35))
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(308, 308, 308)
                        .addComponent(jLabel15))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(219, 219, 219)
                        .addComponent(jLabel1)
                        .addGap(655, 655, 655)
                        .addComponent(jLabel2)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(133, 133, 133)
                .addComponent(jbtn_seleccionequipoa)
                .addGap(58, 58, 58)
                .addComponent(jbtn_quicksortequipoa)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jbtn_seleccionequipob)
                .addGap(37, 37, 37)
                .addComponent(jbtn_quicksortequipob)
                .addGap(206, 206, 206))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(jLabel15)
                .addGap(43, 43, 43)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jLabel2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 61, Short.MAX_VALUE)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jbtn_seleccionequipoa)
                    .addComponent(jbtn_quicksortequipoa)
                    .addComponent(jbtn_seleccionequipob)
                    .addComponent(jbtn_quicksortequipob))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 525, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30))
        );

        jtab_Registro.addTab("Lista de eventos deportivos", jPanel4);

        jtableCV.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        jScrollPane5.setViewportView(jtableCV);

        jcb_horafinalBE1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "00:00", "00:30", "01:00", "01:30", "02:00", "02:30", "03:00", "03:30", "04:00", "04:30", "05:00", "05:30", "06:00", "06:30", "07:00", "07:30", "08:00", "08:30", "09:00", "09:30", "10:00", "10:30", "11:00", "11:30", "12:00", "12:30", "13:00", "13:30", "14:00", "14:30", "15:00", "15:30", "16:00", "16:30", "17:00", "17:30", "18:00", "18:30", "19:00", "19:30", "20:00", "20:30", "21:00", "21:30", "22:00", "22:30", "23:00", "23:30" }));

        jLabel8.setText("Filtrado de Datos por rango de Horas");

        jLabel9.setText("Año");

        jLabel10.setText("Rango Hora Inicio");

        jLabel11.setText("Mes");

        jLabel12.setText("Rango Hora final");

        jcb_añoBE1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1900", "1901", "1902", "1903", "1904", "1905", "1906", "1907", "1908", "1909", "1910", "1911", "1912", "1913", "1914", "1915", "1916", "1917", "1918", "1919", "1920", "1921", "1922", "1923", "1924", "1925", "1926", "1927", "1928", "1929", "1930", "1931", "1932", "1933", "1934", "1935", "1936", "1937", "1938", "1939", "1940", "1941", "1942", "1943", "1944", "1945", "1946", "1947", "1948", "1949", "1950", "1951", "1952", "1953", "1954", "1955", "1956", "1957", "1958", "1959", "1960", "1961", "1962", "1963", "1964", "1965", "1966", "1967", "1968", "1969", "1970", "1971", "1972", "1973", "1974", "1975", "1976", "1977", "1978", "1979", "1980", "1981", "1982", "1983", "1984", "1985", "1986", "1987", "1988", "1989", "1990", "1991", "1992", "1993", "1994", "1995", "1996", "1997", "1998", "1999", "2000", "2001", "2002", "2003", "2004", "2005", "2006", "2007", "2008", "2009", "2010", "2011", "2012", "2013", "2014", "2015", "2016", "2017", "2018", "2019", "2020", "2021", "2022", "2023", "2024" }));
        jcb_añoBE1.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                jcb_añoBE1ItemStateChanged(evt);
            }
        });
        jcb_añoBE1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jcb_añoBE1ActionPerformed(evt);
            }
        });

        jcb_mesBE1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12" }));
        jcb_mesBE1.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                jcb_mesBE1ItemStateChanged(evt);
            }
        });

        jcb_horainicioBE1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "00:00", "00:30", "01:00", "01:30", "02:00", "02:30", "03:00", "03:30", "04:00", "04:30", "05:00", "05:30", "06:00", "06:30", "07:00", "07:30", "08:00", "08:30", "09:00", "09:30", "10:00", "10:30", "11:00", "11:30", "12:00", "12:30", "13:00", "13:30", "14:00", "14:30", "15:00", "15:30", "16:00", "16:30", "17:00", "17:30", "18:00", "18:30", "19:00", "19:30", "20:00", "20:30", "21:00", "21:30", "22:00", "22:30", "23:00", "23:30" }));

        jLabel13.setText("Filtrado de datos por Fechas ");

        jLabel16.setFont(new java.awt.Font("Segoe UI", 0, 48)); // NOI18N
        jLabel16.setText("Comparación de Valores");

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGap(325, 325, 325)
                        .addComponent(jLabel16))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGap(455, 455, 455)
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(jLabel13)
                                .addGroup(jPanel5Layout.createSequentialGroup()
                                    .addComponent(jLabel9)
                                    .addGap(184, 184, 184)
                                    .addComponent(jLabel11)))
                            .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addGroup(jPanel5Layout.createSequentialGroup()
                                    .addComponent(jcb_añoBE1, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(87, 87, 87)
                                    .addComponent(jcb_mesBE1, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGroup(jPanel5Layout.createSequentialGroup()
                                    .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jcb_horainicioBE1, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel10))
                                    .addGap(87, 87, 87)
                                    .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel12)
                                        .addComponent(jcb_horafinalBE1, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE))))
                            .addGroup(jPanel5Layout.createSequentialGroup()
                                .addGap(57, 57, 57)
                                .addComponent(jLabel8)))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addGap(0, 46, Short.MAX_VALUE)
                .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 1159, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(38, 38, 38))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel16)
                .addGap(18, 18, 18)
                .addComponent(jLabel13)
                .addGap(18, 18, 18)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(jLabel11))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jcb_añoBE1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jcb_mesBE1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jLabel8)
                .addGap(18, 18, 18)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel12)
                    .addComponent(jLabel10))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jcb_horainicioBE1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jcb_horafinalBE1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(19, Short.MAX_VALUE))
        );

        jtab_Registro.addTab("Comparación de valores", jPanel5);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jtab_Registro, javax.swing.GroupLayout.PREFERRED_SIZE, 1243, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(jtab_Registro, javax.swing.GroupLayout.PREFERRED_SIZE, 834, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jbtn_Registrar1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtn_Registrar1ActionPerformed
        // TODO add your handling code here:
            
        try{
            
            int ultimoId = 0;
            if (!listaEventos.isEmpty()) {
                ultimoId = listaEventos.get(listaEventos.size() - 1).getId();
            }
            
            Evento evento = new Evento();
            evento.setId(ultimoId + 1);
            evento.setAnio(Integer.parseInt(jcb_Anios.getSelectedItem().toString()));
            evento.setMes(Integer.parseInt(jcb_Mes.getSelectedItem().toString()));
            int diaSeleccionado = Integer.parseInt(jcb_Dia.getSelectedItem().toString());
            int anioSeleccionado = Integer.parseInt(jcb_Anios.getSelectedItem().toString());
            boolean esBisiesto = (anioSeleccionado % 4 == 0 && anioSeleccionado % 100 != 0) || (anioSeleccionado % 400 == 0);
            if (evento.getMes() == 2 && diaSeleccionado > 28) {
                if (!esBisiesto || diaSeleccionado > 29) {
                    JOptionPane.showMessageDialog(this, "El día seleccionado en febrero no es válido para el año especificado.");
                    return; // Salir del método si el día en febrero no es válido
                }
            }
           evento.setDia(diaSeleccionado);
            evento.setHoras(jcb_Hora.getSelectedItem().toString());
            evento.setDeporte(jcb_Deporte.getSelectedItem().toString());
            evento.setNombrecompeticion(jtxt_NombreCompeticion.getText());
            evento.setPaiscompeticion(jtxt_PaisCompeticion.getText());
            evento.setEquipoa(jtxt_EquipoA.getText());
            evento.setEquipob(jtxt_EquipoB.getText());
            listaEventos.add(evento);
            

            //refrescarTabla();
            /*
            System.out.println("ID: " + txt_id.getText());
            System.out.println("Anio: " + jcb_Anios.getSelectedItem().toString());
            System.out.println("Mes: " + jcb_Mes.getSelectedItem().toString());
            System.out.println("Dia: " + jcb_Dia.getSelectedItem().toString());
            System.out.println("Horas: " + jcb_Hora.getSelectedItem().toString());
            System.out.println("Deporte: " + jcb_Deporte.getSelectedItem().toString());
            System.out.println("Nombre de la competicion: " + jtxt_NombreCompeticion.getText());
            System.out.println("Pais de la competicion: " + jtxt_PaisCompeticion.getText());
            System.out.println("Equipo A: " + jtxt_EquipoA.getText());
            System.out.println("Equipo B: " + jtxt_EquipoB.getText());
            */
            txt_id.setText("");
            jcb_Anios.setSelectedIndex(0);
            jcb_Mes.setSelectedIndex(0);
            jcb_Dia.setSelectedIndex(0);
            jcb_Hora.setSelectedIndex(0);
            jcb_Deporte.setSelectedIndex(0);
            jtxt_NombreCompeticion.setText("");
            jtxt_PaisCompeticion.setText("");
            jtxt_EquipoA.setText("");
            jtxt_EquipoB.setText("");
            
            
            
        refrescarTabla();
        }catch(Exception e){
            //e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Hay un error al registrar");
        }
    }//GEN-LAST:event_jbtn_Registrar1ActionPerformed

    public void refrescarTabla(){
   
        while(modelo.getRowCount()>0){
            modelo.removeRow(0);
        }

        for(Evento evento : listaEventos){
            Object a[]=new Object[10];
            a[0]=evento.getId();
            a[1]=evento.getAnio();
            a[2]=evento.getMes();
            a[3]=evento.getDia();
            a[4]=evento.getHoras();
            a[5]=evento.getDeporte();
            a[6]=evento.getNombrecompeticion();
            a[7]=evento.getPaiscompeticion();
            a[8]=evento.getEquipoa();
            a[9]=evento.getEquipob();
            modelo.addRow(a);
        }
        tbl_tabla.setModel(modelo);
    }
    
    public void tablabe(){
        while(modelo.getRowCount()>0){
            modelo.removeRow(0);
        }

        for(Evento evento : listaEventos){
            Object a[]=new Object[10];
            a[0]=evento.getId();
            a[1]=evento.getAnio();
            a[2]=evento.getMes();
            a[3]=evento.getDia();
            a[4]=evento.getHoras();
            a[5]=evento.getDeporte();
            a[6]=evento.getNombrecompeticion();
            a[7]=evento.getPaiscompeticion();
            a[8]=evento.getEquipoa();
            a[9]=evento.getEquipob();
            modelo.addRow(a);
        }
        jtableBE.setModel(modelo);
    }
    
    public void tablale(){
        while(modelo.getRowCount()>0){
        modelo.removeRow(0);
    }

        for(Evento evento : listaEventos){
            Object a[]=new Object[10];
            a[0]=evento.getId();
            a[1]=evento.getAnio();
            a[2]=evento.getMes();
            a[3]=evento.getDia();
            a[4]=evento.getHoras();
            a[5]=evento.getDeporte();
            a[6]=evento.getNombrecompeticion();
            a[7]=evento.getPaiscompeticion();
            a[8]=evento.getEquipoa();
            a[9]=evento.getEquipob();
            modelo.addRow(a);
        }
        jtableLE.setModel(modelo);
    }
    
    public void tablaed(){
            while(modelo.getRowCount()>0){
            modelo.removeRow(0);
        }

        for(Evento evento : listaEventos){
            Object a[]=new Object[10];
            a[0]=evento.getId();
            a[1]=evento.getAnio();
            a[2]=evento.getMes();
            a[3]=evento.getDia();
            a[4]=evento.getHoras();
            a[5]=evento.getDeporte();
            a[6]=evento.getNombrecompeticion();
            a[7]=evento.getPaiscompeticion();
            a[8]=evento.getEquipoa();
            a[9]=evento.getEquipob();
            modelo.addRow(a);
        }
        jtableED.setModel(modelo);
    }
        
    public void tablacv(){
            while(modelo.getRowCount()>0){
            modelo.removeRow(0);
        }

        for(Evento evento : listaEventos){
            Object a[]=new Object[10];
            a[0]=evento.getId();
            a[1]=evento.getAnio();
            a[2]=evento.getMes();
            a[3]=evento.getDia();
            a[4]=evento.getHoras();
            a[5]=evento.getDeporte();
            a[6]=evento.getNombrecompeticion();
            a[7]=evento.getPaiscompeticion();
            a[8]=evento.getEquipoa();
            a[9]=evento.getEquipob();
            modelo.addRow(a);
        }
        jtableCV.setModel(modelo);
    }

    private void agregarListeners() {
    ItemListener itemListener = new ItemListener() {
        public void itemStateChanged(ItemEvent e) {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                // Actualizar la tabla al seleccionar nuevas horas
                buscarEventos();
            }
        }
    };
    jcb_horainicioBE1.addItemListener(itemListener);
    jcb_horafinalBE1.addItemListener(itemListener);
}
    
    //Busca entre la horas de los combobox
        private void buscarEventos() {
        // Limpiar la tabla antes de agregar nuevos datos
        modelo.setRowCount(0);

        // Obtener la hora de inicio y la hora final seleccionadas
        String horaInicio = (String) jcb_horainicioBE1.getSelectedItem();
        String horaFin = (String) jcb_horafinalBE1.getSelectedItem();

        // Realizar la búsqueda de eventos dentro del rango de horas
        for (Evento evento : listaEventos) {
            if (estaEnRango(evento.getHoras(), horaInicio, horaFin)) {
                modelo.addRow(new Object[]{
                        evento.getId(), evento.getAnio(), evento.getMes(), evento.getDia(), evento.getHoras(),
                        evento.getDeporte(), evento.getNombrecompeticion(), evento.getPaiscompeticion(),
                        evento.getEquipoa(), evento.getEquipob()
                });
            }
        }
    }
        
    private boolean estaEnRango(String horaEvento, String horaInicio, String horaFin) {
        return horaEvento.compareTo(horaInicio) >= 0 && horaEvento.compareTo(horaFin) <= 0;
    }
    
    
    private void jbtn_Salir1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtn_Salir1ActionPerformed
        // TODO add your handling code here:
        exit(0);
    }//GEN-LAST:event_jbtn_Salir1ActionPerformed

    private void jcb_AniosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jcb_AniosActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jcb_AniosActionPerformed

    private void tbl_tablaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbl_tablaMouseClicked
        // TODO add your handling code here:
        int seleccionar = tbl_tabla.rowAtPoint(evt.getPoint());
            txt_id.setText(String.valueOf(tbl_tabla.getValueAt(seleccionar, 0)));
            jcb_Anios.setSelectedItem(String.valueOf(tbl_tabla.getValueAt(seleccionar, 1)));
            jcb_Mes.setSelectedItem(String.valueOf(tbl_tabla.getValueAt(seleccionar, 2)));
            jcb_Dia.setSelectedItem(String.valueOf(tbl_tabla.getValueAt(seleccionar, 3)));
            jcb_Hora.setSelectedItem(String.valueOf(tbl_tabla.getValueAt(seleccionar, 4)));
            jcb_Deporte.setSelectedItem(String.valueOf(tbl_tabla.getValueAt(seleccionar, 5)));
            jtxt_NombreCompeticion.setText(String.valueOf(tbl_tabla.getValueAt(seleccionar, 6)));
            jtxt_PaisCompeticion.setText(String.valueOf(tbl_tabla.getValueAt(seleccionar, 7)));
            jtxt_EquipoA.setText(String.valueOf(tbl_tabla.getValueAt(seleccionar, 8)));
            jtxt_EquipoB.setText(String.valueOf(tbl_tabla.getValueAt(seleccionar, 9)));
            
    }//GEN-LAST:event_tbl_tablaMouseClicked

    private void jcb_Anios1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jcb_Anios1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jcb_Anios1ActionPerformed

    private void jtableBEMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jtableBEMouseClicked
        // TODO add your handling code here:
            int seleccionar = jtableBE.rowAtPoint(evt.getPoint());
            txt_id1.setText(String.valueOf(jtableBE.getValueAt(seleccionar, 0)));
            jcb_Anios1.setSelectedItem(String.valueOf(jtableBE.getValueAt(seleccionar, 1)));
            jcb_Mes1.setSelectedItem(String.valueOf(jtableBE.getValueAt(seleccionar, 2)));
            jcb_Dia1.setSelectedItem(String.valueOf(jtableBE.getValueAt(seleccionar, 3)));
            jcb_Hora1.setSelectedItem(String.valueOf(jtableBE.getValueAt(seleccionar, 4)));
            jcb_Deporte1.setSelectedItem(String.valueOf(jtableBE.getValueAt(seleccionar, 5)));
            jtxt_NombreCompeticion1.setText(String.valueOf(jtableBE.getValueAt(seleccionar, 6)));
            jtxt_PaisCompeticion1.setText(String.valueOf(jtableBE.getValueAt(seleccionar, 7)));
            jtxt_EquipoA1.setText(String.valueOf(jtableBE.getValueAt(seleccionar, 8)));
            jtxt_EquipoB1.setText(String.valueOf(jtableBE.getValueAt(seleccionar, 9)));
    }//GEN-LAST:event_jtableBEMouseClicked

    private void jbtn_editarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtn_editarActionPerformed
        // TODO add your handling code here:
     // Verificar si se ha seleccionado exactamente una fila
        if (jtableBE.getSelectedRowCount() != 1){
            return;
        }

        // Obtener los valores de los campos de entrada
        String id = txt_id1.getText();
        String anio = jcb_Anios1.getSelectedItem().toString();
        String mes = jcb_Mes1.getSelectedItem().toString();
        String dia = jcb_Dia1.getSelectedItem().toString();
        String hora = jcb_Hora1.getSelectedItem().toString();
        String deporte = jcb_Deporte1.getSelectedItem().toString();
        String nombreCompeticion = jtxt_NombreCompeticion1.getText();
        String paisCompeticion = jtxt_PaisCompeticion1.getText();
        String equipoA = jtxt_EquipoA1.getText();
        String equipoB = jtxt_EquipoB1.getText();

        // Obtener el índice de la fila seleccionada
        int row = jtableBE.getSelectedRow();

        // Verificar si se ha seleccionado una fila válida
        if (row != -1) {
            // Actualizar los valores en la fila seleccionada
            jtableBE.setValueAt(id, row, 0);
            jtableBE.setValueAt(anio, row, 1);
            jtableBE.setValueAt(mes, row, 2);
            jtableBE.setValueAt(dia, row, 3);
            jtableBE.setValueAt(hora, row, 4);
            jtableBE.setValueAt(deporte, row, 5);
            jtableBE.setValueAt(nombreCompeticion, row, 6);
            jtableBE.setValueAt(paisCompeticion, row, 7);
            jtableBE.setValueAt(equipoA, row, 8);
            jtableBE.setValueAt(equipoB, row, 9);
        }
    }//GEN-LAST:event_jbtn_editarActionPerformed

    private void jbtn_EliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtn_EliminarActionPerformed
        // TODO add your handling code here:
        DefaultTableModel model = (DefaultTableModel) jtableBE.getModel();
        int selectedRowIndex = jtableBE.getSelectedRow();
        if (selectedRowIndex != -1) { // Verificar si se ha seleccionado una fila
            model.removeRow(selectedRowIndex); // Eliminar la fila del modelo de datos
            listaEventos.remove(selectedRowIndex); // Eliminar el evento correspondiente de la lista
        }
    }//GEN-LAST:event_jbtn_EliminarActionPerformed

    private void jcb_añoBE1ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_jcb_añoBE1ItemStateChanged
        // TODO add your handling code here:
        String query = jcb_añoBE1.getSelectedItem().toString();
        TableRowSorter<DefaultTableModel> tr = new TableRowSorter<DefaultTableModel>(modelo);
        jtableCV.setRowSorter(tr);
        
        if(query != " "){
            tr.setRowFilter(RowFilter.regexFilter(query));
        } else {
            jtableCV.setRowSorter(tr);
        }
    }//GEN-LAST:event_jcb_añoBE1ItemStateChanged

    private void jcb_añoBE1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jcb_añoBE1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jcb_añoBE1ActionPerformed

    private void jcb_mesBE1ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_jcb_mesBE1ItemStateChanged
        // TODO add your handling code here:
        String query = jcb_mesBE1.getSelectedItem().toString();
        TableRowSorter<DefaultTableModel> tr = new TableRowSorter<DefaultTableModel>(modelo);
        jtableCV.setRowSorter(tr);
        
        if(query != " "){
            tr.setRowFilter(RowFilter.regexFilter(query));
        } else {
            jtableCV.setRowSorter(tr);
        }
    }//GEN-LAST:event_jcb_mesBE1ItemStateChanged
/////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    private void jbtn_seleccionequipoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtn_seleccionequipoaActionPerformed
        // TODO add your handling code here:
        seleccionEquipoA((LinkedList<Evento>) listaEventos);
        refrescarTabla();
    }//GEN-LAST:event_jbtn_seleccionequipoaActionPerformed

    private void jbtn_quicksortequipoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtn_quicksortequipoaActionPerformed
        // TODO add your handling code here:
        quickSortPorEquipoA((LinkedList<Evento>) listaEventos, 0, listaEventos.size() - 1);
        refrescarTabla();
    }//GEN-LAST:event_jbtn_quicksortequipoaActionPerformed

    private void jbtn_seleccionequipobActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtn_seleccionequipobActionPerformed
        // TODO add your handling code here:
        seleccionEquipoB((LinkedList<Evento>) listaEventos);
        refrescarTabla();
    }//GEN-LAST:event_jbtn_seleccionequipobActionPerformed

    private void jbtn_quicksortequipobActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtn_quicksortequipobActionPerformed
        // TODO add your handling code here:
        quickSortPorEquipoB((LinkedList<Evento>) listaEventos, 0, listaEventos.size() - 1);
        refrescarTabla();
    }//GEN-LAST:event_jbtn_quicksortequipobActionPerformed
/*
    public class OrdenamientoEventos {
        
            public static void ordenarPorEquipoA(LinkedList<Evento> listaEventos) {
            for (int i = 0; i < listaEventos.size() - 1; i++) {
                int minIndex = i;
                for (int j = i + 1; j < listaEventos.size(); j++) {
                    if (listaEventos.get(j).getEquipoa().compareTo(listaEventos.get(minIndex).getEquipoa()) < 0) {
                        minIndex = j;
                    }
                }
                Evento temp = listaEventos.get(minIndex);
                listaEventos.set(minIndex, listaEventos.get(i));
                listaEventos.set(i, temp);
            }
        }
    }*/
    
        private void seleccionEquipoA(LinkedList<Evento> arr) {
            for (int i = 0; i < arr.size() - 1; i++) {
                int minIndex = i;
                for (int j = i + 1; j < arr.size(); j++) {
                    if (arr.get(j).getEquipoa().compareTo(arr.get(minIndex).getEquipoa()) > 0) {
                        minIndex = j;
                    }
                }
                if (minIndex != i) {
                    Evento temp = arr.get(i);
                    arr.set(i, arr.get(minIndex));
                    arr.set(minIndex, temp);
                }
            }
        }

        private void seleccionEquipoB(LinkedList<Evento> arr) {
            for (int i = 0; i < arr.size() - 1; i++) {
                int minIndex = i;
                for (int j = i + 1; j < arr.size(); j++) {
                    if (arr.get(j).getEquipob().compareTo(arr.get(minIndex).getEquipob()) > 0) {
                        minIndex = j;
                    }
                }
                if (minIndex != i) {
                    Evento temp = arr.get(i);
                    arr.set(i, arr.get(minIndex));
                    arr.set(minIndex, temp);
                }
            }
        }

        private static int partitionPorEquipoA(LinkedList<Evento> listaEventos, int low, int high) {
            Evento pivot = listaEventos.get(high);
            int i = (low - 1);
            for (int j = low; j < high; j++) {
                if (listaEventos.get(j).getEquipoa().compareTo(pivot.getEquipoa()) < 0) {
                    i++;
                    Evento temp = listaEventos.get(i);
                    listaEventos.set(i, listaEventos.get(j));
                    listaEventos.set(j, temp);
                }
            }
            Evento temp = listaEventos.get(i + 1);
            listaEventos.set(i + 1, listaEventos.get(high));
            listaEventos.set(high, temp);
            return i + 1;
        }

        public static void quickSortPorEquipoA(LinkedList<Evento> listaEventos, int low, int high) {
            if (low < high) {
                int pi = partitionPorEquipoA(listaEventos, low, high);
                quickSortPorEquipoA(listaEventos, low, pi - 1);
                quickSortPorEquipoA(listaEventos, pi + 1, high);
            }
        }
    
        private static int partitionPorEquipoB(LinkedList<Evento> listaEventos, int low, int high) {
            Evento pivot = listaEventos.get(high);
            int i = (low - 1);
            for (int j = low; j < high; j++) {
                if (listaEventos.get(j).getEquipob().compareTo(pivot.getEquipob()) < 0) {
                    i++;
                    Evento temp = listaEventos.get(i);
                    listaEventos.set(i, listaEventos.get(j));
                    listaEventos.set(j, temp);
                }
            }
            Evento temp = listaEventos.get(i + 1);
            listaEventos.set(i + 1, listaEventos.get(high));
            listaEventos.set(high, temp);
            return i + 1;
        }
    
        public static void quickSortPorEquipoB(LinkedList<Evento> listaEventos, int low, int high) {
            if (low < high) {
                int pi = partitionPorEquipoB(listaEventos, low, high);
                quickSortPorEquipoB(listaEventos, low, pi - 1);
                quickSortPorEquipoB(listaEventos, pi + 1, high);
            }
        }

    

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(NewJFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(NewJFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(NewJFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(NewJFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new NewJFrame().setVisible(true);
            }
        });
    }
    /*
    private void initTable(){
    jtableBE = new DefaultTableModel(header,0)
    }
*/
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel33;
    private javax.swing.JLabel jLabel34;
    private javax.swing.JLabel jLabel35;
    private javax.swing.JLabel jLabel36;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JButton jbtn_Eliminar;
    private javax.swing.JButton jbtn_Registrar1;
    private javax.swing.JButton jbtn_Salir1;
    private javax.swing.JButton jbtn_editar;
    private javax.swing.JButton jbtn_quicksortequipoa;
    private javax.swing.JButton jbtn_quicksortequipob;
    private javax.swing.JButton jbtn_seleccionequipoa;
    private javax.swing.JButton jbtn_seleccionequipob;
    private javax.swing.JComboBox<String> jcb_Anios;
    private javax.swing.JComboBox<String> jcb_Anios1;
    private javax.swing.JComboBox<String> jcb_Deporte;
    private javax.swing.JComboBox<String> jcb_Deporte1;
    private javax.swing.JComboBox<String> jcb_Dia;
    private javax.swing.JComboBox<String> jcb_Dia1;
    private javax.swing.JComboBox<String> jcb_Hora;
    private javax.swing.JComboBox<String> jcb_Hora1;
    private javax.swing.JComboBox<String> jcb_Mes;
    private javax.swing.JComboBox<String> jcb_Mes1;
    private javax.swing.JComboBox<String> jcb_añoBE1;
    private javax.swing.JComboBox<String> jcb_horafinalBE1;
    private javax.swing.JComboBox<String> jcb_horainicioBE1;
    private javax.swing.JComboBox<String> jcb_mesBE1;
    private javax.swing.JTabbedPane jtab_Registro;
    private javax.swing.JTable jtableBE;
    private javax.swing.JTable jtableCV;
    private javax.swing.JTable jtableED;
    private javax.swing.JTable jtableLE;
    private javax.swing.JTextField jtxt_EquipoA;
    private javax.swing.JTextField jtxt_EquipoA1;
    private javax.swing.JTextField jtxt_EquipoB;
    private javax.swing.JTextField jtxt_EquipoB1;
    private javax.swing.JTextField jtxt_NombreCompeticion;
    private javax.swing.JTextField jtxt_NombreCompeticion1;
    private javax.swing.JTextField jtxt_PaisCompeticion;
    private javax.swing.JTextField jtxt_PaisCompeticion1;
    private javax.swing.JTable tbl_tabla;
    private javax.swing.JTextField txt_id;
    private javax.swing.JTextField txt_id1;
    // End of variables declaration//GEN-END:variables
}
