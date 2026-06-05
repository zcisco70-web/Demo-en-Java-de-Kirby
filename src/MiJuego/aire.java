package MiJuego;

import Core.Field;
import Core.PhysicBody;
import Core.Sprite;
import Part3.Projectil;

public class aire extends PhysicBody {
	Kirby k;
	
	public aire(String name, int x1, int y1, int x2, int y2, double angle, String path, Field f, Kirby k) {
		super(name, x1, y1, x2, y2, angle, path, f);
		this.trigger = true;
		this.k = k;
	}

	public aire(aire p, int x1, int y1, int x2, int y2) {
		super(p.name, x1, y1, x2, y2, 0, p.path, p.f);
		this.trigger = true;
	}

	@Override
	public void onCollisionEnter(Sprite sprite) {
		System.out.println("coll with "+sprite.name);
        if(sprite instanceof Disparable) {
            Disparable d = (Disparable) sprite;
            d.danyar();
            System.out.println("pum");
            this.delete();
        }
        if(sprite instanceof Roca) {
        	if(this.x1< sprite.x1)
            this.delete();
        }
        if(sprite instanceof ProjectilEnemic) {
        	sprite.delete();
        }
	}

	@Override
	public void onCollisionExit(Sprite sprite) {

	}
	
	@Override
	public void update() {
		if(this.x1 > this.k.x1+100 || this.x1 < this.k.x1-100) {
			this.delete();
		}
	}

}