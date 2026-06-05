package Part4;

import Core.Field;
import Core.Sprite;
import MiJuego.Disparable;

public class EnemicBasic extends Enemic {

	public EnemicBasic(String name, int x1, int y1, int x2, int y2, double angle, String path, Field f, int vida) {
		super(name, x1, y1, x2, y2, angle, path, f, vida);
		this.setVelocity(0, 2);
	}

	@Override
	public void onCollisionEnter(Sprite sprite) {
		 
	}

	@Override
	public void onCollisionExit(Sprite sprite) {
		
	}

	@Override
	public void danyar() {
		this.delete();
	}

	@Override
	public void disparar() {
		super.disparar();
	}
	
	
}
