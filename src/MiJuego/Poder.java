package MiJuego;

import Core.Field;
import Core.PhysicBody;
import Core.Sprite;
import Part3.Projectil;

public class Poder extends PhysicBody{
	Kirby k;
	Tipo tipo;
	public Poder(String name, int x1, int y1, int x2, int y2, double angle, String path, Field f) {
		super(name, x1, y1, x2, y2, angle, path, f);
		this.trigger = true;
		this.setConstantForce(0, 0.5);
	}
	
	public Poder(String name, int x1, int y1, int x2, int y2, double angle, String path, Field f, Kirby k) {
		super(name, x1, y1, x2, y2, angle, path, f);
		this.trigger = true;
		this.k = k;
		this.setConstantForce(0, 0.5);
	}

	public Poder(Poder p, int x1, int y1, int x2, int y2) {
		super(p.name, x1, y1, x2, y2, 0, p.path, p.f);
		this.trigger = true;
		this.setConstantForce(0, 0.5);
	}

	@Override
	public void onCollisionEnter(Sprite sprite) {
        if(sprite instanceof Roca) {
        	if(this.flippedX) {
        		this.setVelocity(3, 0);
            	this.setForce(0, -4);
        	}else {
        		this.setVelocity(-3, 0);
            	this.setForce(0, -4);
        	}
        }
        
        if(sprite instanceof Kirby) {
        	if(((Kirby) sprite).tragando) {
        		((Kirby) sprite).gordo = true;
        		((Kirby) sprite).posibletipo = this.tipo;
        		this.delete();
        	}
        }
        
	}

	@Override
	public void onCollisionExit(Sprite sprite) {

	}
	
	@Override
	public void update() {
		
	}

}