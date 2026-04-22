import javax.swing.*;
import java.awt.*;

public class TV_control {
    private JPanel MandoPrincipal;
    private JButton POST_CHANEL;
    private JButton PRE_CHANEL;
    private JButton UP_VOLUMEN;
    private JButton DOWN_VOLUMEN;

    private JLabel lblVolumen;
    private JLabel lblCanal;

    private JComboBox<TV_Apps>comboApps;
    private JButton btnAbrirApp;

    private JProgressBar barraVolumen;
    private JLabel lblApp;


    private int volumen= 10;
    private int canal = 1;

    public TV_control (){

        comboApps.setModel(new DefaultComboBoxModel<>(TV_Apps.values()));

        barraVolumen.setMinimum(0);
        barraVolumen.setMaximum(100);
        barraVolumen.setValue(volumen);

        actualizarPantalla();

        UP_VOLUMEN.addActionListener(e -> {
            if (volumen<100) {
                volumen++;
            }
            actualizarPantalla();
        });

        DOWN_VOLUMEN.addActionListener(e -> {
         if (volumen>0){
         volumen-- ;
        }
        actualizarPantalla();
    });

        POST_CHANEL.addActionListener(e -> {
        canal++;
        actualizarPantalla();
    });


        PRE_CHANEL.addActionListener(e -> {
        if (canal > 1) {
            canal--;
        }
        actualizarPantalla();
    });

        btnAbrirApp.addActionListener(e ->{
            TV_Apps apps = (TV_Apps) comboApps.getSelectedItem();
            cambiarColorporApp(apps);
        });
}

private void actualizarPantalla() {
        if (volumen==0){
            lblVolumen.setText("Volumen: MUTE");
        }else{
        lblVolumen.setText("volumen:" + volumen);
        }

        lblCanal.setText("Canal:" + canal);
        barraVolumen.setValue(volumen);
    }
    private void cambiarColorporApp(TV_Apps apps){

        Color color;

        switch (apps){
                case NETFLIX:
                    color = new Color(229, 9, 20);
                    break;
                case AMAZONPRIME:
                    color = Color.BLUE;
                    break;
                case YOUTUBE:
                    color = Color.RED;
                    break;
                case DISNEYPLUS:
                    color = Color.CYAN;
                    break;
                case HBO:
                    color = Color.GREEN;
                    break;
                default:
                    color = Color.BLACK;
        }

        lblApp.setText("App: " + apps);
        lblApp.setForeground(color);
    }
    public JPanel getMandoPrincipal(){
        return MandoPrincipal;
    }
}



