package Part3;

import java.util.Random;

import Core.Field;

import Core.Window;
import Part1.Roca;
import Part2.Input2;
import Part3.Personatge;
import Part4.Enemic;

public class main3 {
	static Field f = new Field();
	static Window w = new Window(f);
	static Random r = new Random();

	public static void main(String[] args) throws InterruptedException {
		Projectil p = new Projectil("a", 0, 0, 0, 0, 0, "resources/pacman.png", f);
		Personatge pj = new Personatge("a", 50, 50, 100, 150, 0, null, "resources/pacman.png", f, p);
		Enemic e = new Enemic("a", 900, 800, 950, 850, 0, "resources/pacman.png", f, 3);
		Enemic e2 = new Enemic("a", 800, 800, 850, 850, 0, "resources/pacman.png", f, 3);
		Obstacle o = new Obstacle("a", 600, 600, 700, 700, 0, "resources/rock1.png", f);
		Roca roca1 = new Roca("Roca", 0, 900, 2000, 1500, 0, "resources/rock1.png", f, 20);
		boolean sortir = false;
		while (!sortir) {
			f.lockScroll(pj, w);
			input(pj);
			DispararEnemic(e);
			DispararEnemic(e2);
			f.draw();
			Thread.sleep(30);
		}
	}

	public static void DispararEnemic(Enemic e) {
		if (!e.delete) {
			int random = r.nextInt(0, 100);
			if (random == 5) {
				e.disparar();
			}
		}

	}

	public static void input(Personatge pj) {
		if (!pj.delete) {
			
				if (w.getPressedKeys().contains('d')) {
					pj.moviment(Input3.DRETA);
				} 
				if (w.getPressedKeys().contains('a')) {
					pj.moviment(Input3.ESQUERRA);
				}
				if (w.getKeysUp().contains('d')) {
					pj.moviment(Input3.QUIET);
				}
				if (w.getKeysUp().contains('a')) {
					pj.moviment(Input3.QUIET);
				}
			
			if (pj.dsalt > 0) {
				if (w.getKeysDown().contains(' ')) {
					pj.moviment(Input3.SALT);
					pj.dsalt--;
					System.out.println("ds");
				}
			}


			if (w.getKeysDown().contains('z')) {
				pj.moviment(Input3.DISPARAR);
			}
		}

	}

}
