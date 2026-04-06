import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class Ventana extends JFrame {

    private JTextField txtCliente, txtCodigo, txtPeso, txtDistancia;
    private JComboBox<String> comboTipo;
    private JTextArea area;
    private ArrayList<Envio> lista = new ArrayList<>();

    public Ventana() {

        setTitle("Sistema de Envíos");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); 

        // Panel principal
        JPanel panelPrincipal = new JPanel(new BorderLayout(10,10));
        add(panelPrincipal);

        // Panel de datos
        JPanel panelDatos = new JPanel(new GridLayout(5, 2, 10, 10));
        panelDatos.setBorder(BorderFactory.createTitledBorder("Datos del Envío"));

        panelDatos.add(new JLabel("Cliente:"));
        txtCliente = new JTextField();
        panelDatos.add(txtCliente);

        panelDatos.add(new JLabel("Código:"));
        txtCodigo = new JTextField();
        panelDatos.add(txtCodigo);

        panelDatos.add(new JLabel("Peso:"));
        txtPeso = new JTextField();
        panelDatos.add(txtPeso);

        panelDatos.add(new JLabel("Distancia:"));
        txtDistancia = new JTextField();
        panelDatos.add(txtDistancia);

        panelDatos.add(new JLabel("Tipo:"));
        comboTipo = new JComboBox<>(new String[]{"Terrestre", "Aéreo", "Marítimo"});
        panelDatos.add(comboTipo);

        panelPrincipal.add(panelDatos, BorderLayout.NORTH);

        // Area de texto
        area = new JTextArea();
        area.setBorder(BorderFactory.createTitledBorder("Resultados"));
        panelPrincipal.add(new JScrollPane(area), BorderLayout.CENTER);

        // Botones
        JButton btnAgregar = new JButton("Agregar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnListar = new JButton("Listar");

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        panelBotones.add(btnAgregar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnListar);

        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);

        // Evento agregar
        btnAgregar.addActionListener(e -> {
            try {
                String cliente = txtCliente.getText();
                String codigo = txtCodigo.getText();
                double peso = Double.parseDouble(txtPeso.getText());
                double distancia = Double.parseDouble(txtDistancia.getText());

                Envio envio = null;

                switch (comboTipo.getSelectedIndex()) {
                    case 0:
                        envio = new EnvioTerrestre(cliente, codigo, peso, distancia);
                        break;
                    case 1:
                        envio = new EnvioAereo(cliente, codigo, peso, distancia);
                        break;
                    case 2:
                        envio = new EnvioMaritimo(cliente, codigo, peso, distancia);
                        break;
                }

                lista.add(envio);

                // Mostrar de una vez
                area.append(envio.toString() + "\n");

                JOptionPane.showMessageDialog(this, "Envío agregado");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error en los datos");
            }
        });

        // Evento eliminar
        btnEliminar.addActionListener(e -> {
            String codigo = txtCodigo.getText();

            if (codigo.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingrese un código");
                return;
            }

            boolean eliminado = lista.removeIf(env -> env.getCodigo().equals(codigo));

            if (eliminado)
                JOptionPane.showMessageDialog(this, "Envío eliminado");
            else
                JOptionPane.showMessageDialog(this, "Código no encontrado");
        });

        // Evento listar
        btnListar.addActionListener(e -> {
            area.setText("");

            for (Envio env : lista) {
                area.append(env.toString() + "\n");
            }
        });
    }

    public static void main(String[] args) {
        new Ventana().setVisible(true);
    }
}
