package Part1;

import Core.Field;
import Core.Sprite;

public class Roca extends Sprite {
	public static int comptador = 1;
	public int id = comptador;
	// la variable no sera estatica, ja que no és una classe amb main
	public int accionsDisponibles;

	public Roca(String name, int x1, int y1, int x2, int y2, double angle, String path, Field f) {
		super(name, x1, y1, x2, y2, angle, path, f);
		this.name += id;
		comptador++;
	}

	public Roca(String name, int x1, int y1, int x2, int y2, double angle, String path, Field f, int accions) {
		super(name, x1, y1, x2, y2, angle, path, f);
		this.accionsDisponibles = accions;
		this.name += id;
		//id++;
		comptador++;
	}

	public Roca(int x1, int y1, int x2, int y2, Field f, int accions) {
		super("roca", x1, y1, x2, y2, 0, "resources/rock1.png", f);
		this.accionsDisponibles = accions;
		this.name += id;
		comptador++;
	}

	public Roca(int x1, int y1, int tamany, Field f) {
		super("roca", x1, y1, tamany, tamany, 0, "resources/rock1.png", f);
		this.accionsDisponibles = 50;
		this.name += id;
		comptador++;
	}

	public Roca() {
		super("roca", 0, 0, 50, 50, 0, "resources/rock1.png", Joc1.f);
		this.accionsDisponibles = 50;
		this.name += id;
		id++;
		comptador++;
	}

}
