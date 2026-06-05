package Part3;

import java.awt.Color;

import Core.Field;
import Core.PhysicBody;
import Core.Sprite;
import Part1.Roca;
import Part4.Enemic;

public class Personatge extends PhysicBody {
	public boolean aterra;
	public int dsalt;
	public Projectil projectil;
	int vida=3;

	public Personatge(String name, int x1, int y1, int x2, int y2, double angle, Color color, String path, Field f,
			Projectil p) {
		super(name, x1, y1, x2, y2, angle, path, f);
		this.projectil = p;
		this.setConstantForce(0, 0.5);
	}

	@Override
	public void onCollisionEnter(Sprite sprite) {
		if (sprite instanceof Roca) {
			aterra = true;
			dsalt = 2;
		}
		
		if (sprite instanceof Obstacle) {
			if (this.y2 <= sprite.y1) {
				aterra = true;
				dsalt = 2;
			}
		}

		if (sprite instanceof Enemic) {
			if (this.y2 <= sprite.y1) {
				sprite.delete();
				sprite.delete = true;
			} else {
				this.delete();
			}
		}
	}

	@Override
	public void onCollisionExit(Sprite sprite) {
		if (sprite instanceof Roca) {
			aterra = false;
			dsalt = 1;
		}
		if (sprite instanceof Obstacle) {
			if (this.y2 <= sprite.y1) {
				aterra = false;
				dsalt = 1;
			}
		}
	}
	

	public void moviment(Input3 in) {
		if (in == Input3.DRETA) {
			this.addVelocity(0.5, 0);
			this.flippedX = false;
			System.out.println("d");
		}
		if (in == Input3.ESQUERRA) {
			this.addVelocity(-0.5, 0);
			this.flippedX = true;
			System.out.println("e");
		}
		if (in == Input3.SALT) {
			this.setVelocity(0, 0);
			this.setForce(0, -3.5);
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
		if (this.flippedX == false) {
			p.setVelocity(3, 0);
			p.flippedX = false;
		} else {
			p.setVelocity(-3, 0);
			p.flippedX = true;
		}

	}

}
