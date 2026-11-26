
/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author maria, anna
 */
  
public class BeatController {

	private volatile static BeatController uniqueInstance;

	BeatModel model;

	private BeatController() {}

	public static BeatController getInstance(BeatModel model) {
		if (uniqueInstance == null) {
			synchronized (BeatController.class) {
				if (uniqueInstance == null) {
					uniqueInstance = new BeatController();
					uniqueInstance.model = model;
					model.initialize();
				}
			}
		}
		return uniqueInstance;
	}
  
	public void start() {
		model.on();
	}
  
	public void stop() {
		model.off();
	}
    
	public void increaseBPM() {
        int bpm = model.getBPM();
        model.setBPM(bpm + 5);
	}
    
	public void decreaseBPM() {
        int bpm = model.getBPM();
        model.setBPM(bpm - 5);
  	}
  
 	public void setBPM(int bpm) {
		model.setBPM(bpm);
	}
}
