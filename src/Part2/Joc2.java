package Part2;

import java.util.ArrayList;

import Core.Field;
import Core.Sprite;
import Core.Window;
import Part1.Joc1;
import Part1.Roca;

public class Joc2 {
	static Field f = new Field();
	static Window w = new Window(f);
	public static void main(String[] args) throws InterruptedException {
		RocaControlable roca = new RocaControlable("Roca", 50, 50, 100, 150, 0, "resources/rock1.png", f, 20);

		boolean sortir = false;
		while (!sortir) {
			f.draw();
			Thread.sleep(30);
			input(roca);
		}
	}

	public static void input(RocaControlable r) {
		if(w.getPressedKeys().contains('d')) {
		    r.moviment(Input.DRETA);
		    r.accionsDisponibles--;
		}else if(w.getPressedKeys().contains('a')) {
			r.moviment(Input.ESQUERRA);
			r.accionsDisponibles--;
		}
		if(w.getPressedKeys().contains('w')) {
		    r.moviment(Input.AMUNT);
		    r.accionsDisponibles--;
		}else if(w.getPressedKeys().contains('s')) {
			r.moviment(Input.AVALL);
			r.accionsDisponibles--;
		}
		
		if(r.accionsDisponibles<=0) {
			r.delete();
		}
	}


}
