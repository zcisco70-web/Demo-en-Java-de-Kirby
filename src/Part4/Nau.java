package Part4;

import Core.Field;
import Core.PhysicBody;
import Core.Sprite;
import Part3.Input3;
import Part3.Projectil;

public class Nau extends PhysicBody {

	public Nau(String name, int x1, int y1, int x2, int y2, double angle, String path, Field f) {
		super(name, x1, y1, x2, y2, angle, path, f);
	}

	@Override
	public void onCollisionEnter(Sprite sprite) {

	}

	@Override
	public void onCollisionExit(Sprite sprite) {

	}

	public void moviment(Input3 in) {
		if (in == Input3.DRETA) {
			this.setVelocity(2, 0);
			System.out.println("d");
		}
		if (in == Input3.ESQUERRA) {
			this.setVelocity(-2, 0);
			System.out.println("e");
		}
		if (in == Input3.QUIET) {
			this.setVelocity(0, 0);
		}
		if (in == Input3.DISPARAR) {
			disparar();
		}
	}

	public void disparar() {
		Projectil p = new Projectil("projectil", (int) this.x1, (int) this.y1, (int) this.x2, (int) this.y2, 0,
				"resources/rainb.jpg", this.f);
		p.setVelocity(0, -3);

	}
}
