package Part2;

import java.awt.Color;

import Core.Field;
import Core.PhysicBody;
import Core.Sprite;
import Part1.Roca;
import Part4.Enemic;

public class Personatge extends PhysicBody {
	public boolean aterra;
	public int dsalt;

	public Personatge(String name, int x1, int y1, int x2, int y2, double angle, Color color, String path, Field f) {
		super(name, x1, y1, x2, y2, angle, path, f);
		this.setConstantForce(0, 0.2);
	}

	@Override
	public void onCollisionEnter(Sprite sprite) {
		if (sprite instanceof Roca) {
			aterra = true;
			dsalt = 2;
		}
	}

	@Override
	public void onCollisionExit(Sprite sprite) {
		aterra = false;
	}

	public void moviment(Input2 in) {
		if (in == Input2.DRETA) {
			this.setVelocity(1, 0);
			this.flippedX = false;
		}
		if (in == Input2.ESQUERRA) {
			this.setVelocity(-1, 0);
			this.flippedX = true;
		}
		if (in == Input2.SALT) {
			this.setForce(0, -1.5);
		}

	}

}
