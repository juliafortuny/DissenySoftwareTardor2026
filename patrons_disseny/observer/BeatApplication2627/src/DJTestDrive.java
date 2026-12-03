/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author maria
 */

/*
* 1. Qui crea a qui?
* El model es crea primer, i després el controlador, que és un Singelton. Desrpés es crea la vista, a la que li passem el model.
* A la vista aniria millor passar-li una interficie del model i no direcctament la classe. S'ha de pasar un subject, no model.
* 2. Qui modifica els BPMs del model?
* El controlador és el que modifica els BPMs del model, ja que és l'encarregat de gestionar les accions de l'usuari i actualitzar el model en conseqüència.
* 2.On cal refresacar la informació visualment? I quina informació és?
* La informació que cal refrescar és la del BeatBar i el bpmOutputLabel, que mostren el ritme i els BPM actuals. Aquesta actualització hauria de fer-se a la vista (DJView) quan el model notifica als observadors que hi ha hagut un canvi en els BPMs.
* 3. Quina classe del model és la que sap que s'ha modificat el BPM?
* La classe del model que sap que s'ha modificat el BPM és la BeatModel, ja que és la que conté la lògica per establir i obtenir els BPMs. Quan el controlador crida setBPM() al model, aquest pot notificar als observadors (com la vista) que hi ha hagut un canvi en els BPMs.
* 4. Quina classe del model és la que té la informació per servir a la vista?
* La classe del model que té la informació per servir a la vista és també la BeatModel, ja que conté els BPMs actuals i pot proporcionar aquesta informació a la vista quan se li sol·licita. La vista pot obtenir els BPMs actuals cridant getBPM() al model.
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
