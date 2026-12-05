package co.edu.udec.poo.merari.botello;

import co.edu.udec.poo.merari.botello.ui.MenuPrincipal;

public class Main {

        public static void main(String[] args) {

            DatosAplicacion datos = new DatosAplicacion();

            MenuPrincipal menu = new MenuPrincipal(datos);

            menu.iniciar();
        }

}
