package MiJuego;

import Core.Field;
import Core.PhysicBody;
import Core.Sprite;

public class ProjectilEnemic extends PhysicBody {

	public ProjectilEnemic(String name, int x1, int y1, int x2, int y2, double angle, String path, Field f) {
		super(name, x1, y1, x2, y2, angle, path, f);
		this.trigger = true;
	}

	public ProjectilEnemic(ProjectilEnemic p, int x1, int y1, int x2, int y2) {
		super(p.name, x1, y1, x2, y2, 0, p.path, p.f);
		this.trigger = true;
	}

	@Override
	public void onCollisionEnter(Sprite sprite) {
		System.out.println("coll with " + sprite.name);
		if (sprite instanceof Kirby) {
			Kirby pj = (Kirby) sprite;
			pj.vida--;
			if(pj.vida<=0) {
				pj.delete();
				pj.delete = true;
			}
			this.delete();
		}
		if(sprite instanceof aire) {
			this.delete();
		}
		if(sprite instanceof Estrella) {
			this.delete();
		}
	}

	@Override
	public void onCollisionExit(Sprite sprite) {

	}

	@Override
	public void update() {
		if (this.x1 > this.x1 + 500) {
			this.delete();
		}
	}
}
