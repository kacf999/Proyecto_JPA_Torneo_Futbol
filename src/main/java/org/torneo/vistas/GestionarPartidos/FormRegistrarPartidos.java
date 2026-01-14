package org.torneo.vistas.GestionarPartidos;

import org.torneo.controlador.GestionarPartidos;
import org.torneo.modelo.Equipo;
import org.torneo.modelo.Gol;
import org.torneo.modelo.Jugador;
import org.torneo.modelo.Partido;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FormRegistrarPartidos extends JFrame{
    private GestionarPartidos gestor;

    public FormRegistrarPartidos(GestionarPartidos gestor) {
        this.gestor = gestor;

        setTitle("Registrar Partidos");
        setSize(600, 400);
        setLocationRelativeTo(null);

        initComponets();
    }

    private void initComponets() {
        JPanel panel = new JPanel(new GridLayout(7, 2, 5, 5));
        JTextField txtIdPartido = new JTextField();
        JTextField  txtIdEquipoLocal = new JTextField();
        JTextField txtIdEquipoVisitante = new JTextField();
        JTextField txtGolesEquipoLocal  = new JTextField();
        JTextField txtGolesEquipoVisitante = new JTextField();
        JTextField txtFecha = new  JTextField();

        JButton btnRegistrar = new JButton("Registrar Partido");

        panel.add(new JLabel("ID Partido:"));
        panel.add(txtIdPartido);
        panel.add(new JLabel("ID Equipo Local:"));
        panel.add(txtIdEquipoLocal);
        panel.add(new JLabel("ID Equipo Visitante:"));
        panel.add(txtIdEquipoVisitante);
        panel.add(new JLabel("Numero de Goles Equipo Local:"));
        panel.add(txtGolesEquipoLocal);
        panel.add(new JLabel("Numero de Goles Equipo Visitante:"));
        panel.add(txtGolesEquipoVisitante);
        panel.add(new JLabel("Fecha del partido (yyyy-MM-dd):"));
        panel.add(txtFecha);
        panel.add(btnRegistrar);

        add(panel);

        btnRegistrar.addActionListener(e->{
            String idPartido = txtIdPartido.getText();
            String idEquipoLocal = txtIdEquipoLocal.getText();
            String idEquipoVisitante = txtIdEquipoVisitante.getText();
            int golesLocal = Integer.parseInt(txtGolesEquipoLocal.getText());
            int golesVisitante = Integer.parseInt(txtGolesEquipoVisitante.getText());

            LocalDate fecha = LocalDate.parse(txtFecha.getText());

            try {

                gestor.registrarPartidoDesdeSwing(idPartido, idEquipoLocal, idEquipoVisitante, golesLocal, golesVisitante, fecha, this);
                dispose();
            }catch (Exception ex){
                JOptionPane.showMessageDialog(this, "Error al regisrar el partido");
            }

        });
    }

}
