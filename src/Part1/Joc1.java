package Part1;

import java.util.ArrayList;

import Core.Field;
import Core.Sprite;
import Core.Window;

public class Joc1 {
	static Field f = new Field();
	static Window w = new Window(f);

	public static void main(String[] args) throws InterruptedException {
		Sprite roca = new Sprite("Roca", 50, 50, 100, 150, 0, "resources/rock1.png", f);
		Roca roca1 = new Roca("roca", 300, -300, 50, 50, 0, "resources/rock1.png", Joc1.f);
		Roca roca2 = new Roca("roca", 200, 20, 50, 50, 0, "resources/rock1.png", Joc1.f, 3);
		Roca roca3 = new Roca(100, 100, 50, 50, Joc1.f, 3);
		Roca roca4 = new Roca(500, 500, 50, Joc1.f);
		Roca roca5 = new Roca();
		ArrayList<Sprite> sprites = new ArrayList<>();
		sprites.add(roca1);
		sprites.add(roca2);
		sprites.add(roca3);
		sprites.add(roca4);
		sprites.add(roca5);

		Roca r1 = new Roca("roca1", 50, 50, 100, 100, 0, "imatges/roca1.png", f);
        Roca r2 = new Roca("roca1", 50, 50, 100, 100, 0, "imatges/roca1.png", f);
        r1.comptador++;
        System.out.println(r2.comptador);
        System.out.println(roca1.name);
        System.out.println(roca2.name);
        System.out.println(roca3.name);
        System.out.println(roca4.name);

		boolean sortir = false;
		while (!sortir) {
			f.draw();
			Thread.sleep(30);

		}

	}
}
