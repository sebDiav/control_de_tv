import javax.swing.*;

public class TV_control {
    private JPanel MandoPrincipal;
    private JButton POST_CHANEL;
    private JButton PRE_CHANEL;
    private JButton UP_VOLUMEN;
    private JButton DOWN_VOLUMEN;


    private JLabel lblVolumen;
    private JLabel lblCanal;



    private int volumen= 10;
    private int canal = 1;

    public TV_control (){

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
}

private void actualizarPantalla() {
        if (volumen==0){
            lblVolumen.setText("Volumen: MUTE");
        }else{
            lblVolumen.setText("volumen:" + volumen);
        }
        lblCanal.setText("Canal:" + canal);
    }
    public JPanel getMandoPrincipal(){
        return MandoPrincipal;
    }
}


