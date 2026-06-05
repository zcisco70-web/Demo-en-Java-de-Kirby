package MiJuego;

import Core.Field;
import Core.PhysicBody;
import Core.Sprite;

public class ProjectilEnemicTragable extends PhysicBody implements Tragable{

	public ProjectilEnemicTragable(String name, int x1, int y1, int x2, int y2, double angle, String path, Field f) {
		super(name, x1, y1, x2, y2, angle, path, f);
		this.setVelocity(-10, 0);
		this.trigger = true;
	}

	@Override
	public void tragado() {
		
	}

	@Override
	public void onCollisionEnter(Sprite sprite) {
		if (sprite instanceof Kirby) {
			Kirby pj = (Kirby) sprite;
			if(pj.tragando) {
				this.delete();
				pj.gordo = true;
			}else {
				pj.vida--;
				if(pj.vida<=0) {
					pj.delete();
					pj.delete = true;
				}
				this.delete();
			}
		
		}
	}

	@Override
	public void onCollisionExit(Sprite sprite) {
		// TODO Auto-generated method stub
		
	}

}
