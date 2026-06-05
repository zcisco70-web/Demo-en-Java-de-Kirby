package Part2;

import java.awt.Color;
import java.util.ArrayList;

import Core.Field;
import Core.Sprite;
import Core.Window;
import Part1.Joc1;
import Part1.Roca;

public class main2 {
	static Field f = new Field();
	static Window w = new Window(f);

	public static void main(String[] args) throws InterruptedException {
		// RocaControlable roca = new RocaControlable("Roca", 50, 50, 100, 150, 0,
		// "resources/rock1.png", f, 20);
		Personatge pj = new Personatge("a", 50, 50, 100, 150, 0, null, "resources/pacman.png", f);
		Roca roca1 = new Roca("Roca", 0, 1000, 1000, 1500, 0, "resources/rock1.png", f, 20);

		boolean sortir = false;
		while (!sortir) {
			input(pj);
			f.draw();
			Thread.sleep(30);
		}
	}

	public static void input(Personatge pj) {
		if (pj.aterra == true) {
			if (w.getPressedKeys().contains(' ')) {
				pj.moviment(Input2.SALT);
				System.out.println("salto");
			}
			if (w.getPressedKeys().contains('d')) {
				pj.moviment(Input2.DRETA);
			} else if (w.getPressedKeys().contains('a')) {
				pj.moviment(Input2.ESQUERRA);
			}
		}
		else if (pj.dsalt>0) {
			if (w.getPressedKeys().contains(' ')) {
				pj.moviment(Input2.SALT);
				pj.dsalt--;
				System.out.println("ds");
			}		
		}

	}
}
