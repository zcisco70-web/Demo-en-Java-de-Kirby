package Part2;

import Core.Field;
import Part1.Roca;

public class RocaControlable extends Roca {

	public RocaControlable(String name, int x1, int y1, int x2, int y2, double angle, String path, Field f) {
		super(name, x1, y1, x2, y2, angle, path, f);
		this.name += id;
		comptador++;
	}
	
	public RocaControlable(String name, int x1, int y1, int x2, int y2, double angle, String path, Field f, int accions) {
		super(name, x1, y1, x2, y2, angle, path, f, accions);
		this.name += id;
		comptador++;
	}

	public void moviment(Input in) {
		if (in == Input.DRETA) {
			this.x1 += 1;
			this.x2 += 1;
		}
		if (in == Input.ESQUERRA) {
			this.x1 -= 1;
			this.x2 -= 1;
		}
		if (in == Input.AVALL) {
			this.y1 += 1;
			this.y2 += 1;
		}
		if (in == Input.AMUNT) {
			this.y1 -= 1;
			this.y2 -= 1;
		}

	}

}
