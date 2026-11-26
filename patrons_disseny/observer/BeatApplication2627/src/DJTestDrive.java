/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author maria
 */

public class DJTestDrive {

    public static void main (String[] args) {
        // Model-Vista-Controlador (MVC) amb injeccions
        BeatModel model = new BeatModel();
        BeatController controller = BeatController.getInstance(model); // Cal invocar getInstance() per inicialitzar el BeatController (Singleton)
        DJView view = new DJView(controller, model); // No caldria passar controller ja que és Singleton, però es fa per mantenir claredat
        view.run();
    }
}
