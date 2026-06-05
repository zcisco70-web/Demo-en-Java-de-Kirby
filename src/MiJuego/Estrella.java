package MiJuego;

import Core.Field;
import Core.PhysicBody;
import Core.Sprite;
import Part3.Projectil;

public class Estrella extends PhysicBody {
	Kirby k;
	
	public Estrella(String name, int x1, int y1, int x2, int y2, double angle, String path, Field f) {
		super(name, x1, y1, x2, y2, angle, path, f);
		this.trigger = true;
	}
	
	public Estrella(String name, int x1, int y1, int x2, int y2, double angle, String path, Field f, Kirby k) {
		super(name, x1, y1, x2, y2, angle, path, f);
		this.trigger = true;
		this.k = k;
	}

	public Estrella(Estrella p, int x1, int y1, int x2, int y2) {
		super(p.name, x1, y1, x2, y2, 0, p.path, p.f);
		this.trigger = true;
	}

	@Override
	public void onCollisionEnter(Sprite sprite) {
		System.out.println("coll with "+sprite.name);
        if(sprite instanceof Disparable) {
            Disparable d = (Disparable) sprite;
            d.danyar();
            d.danyar();
            d.danyar();
            System.out.println("pum");
            this.delete();
        }
        
        if(sprite instanceof Roca) {
        	if(this.x1< sprite.x1)
            this.delete();
        }
	}

	@Override
	public void onCollisionExit(Sprite sprite) {

	}
	
	@Override
	public void update() {
		this.angle += 20;
	}

}