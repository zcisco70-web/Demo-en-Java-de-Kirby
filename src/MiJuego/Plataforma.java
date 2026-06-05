package MiJuego;

import Core.Field;

import Core.PhysicBody;
import Core.Sprite;
import MiJuego.Disparable;

public class Plataforma extends PhysicBody{

	public Plataforma(String name, int x1, int y1, int x2, int y2, double angle, String path, Field f) {
		super(name, x1, y1, x2, y2, angle, path, f);
	}

	@Override
	public void onCollisionEnter(Sprite sprite) {
		
	}

	@Override
	public void onCollisionExit(Sprite sprite) {
		
	}

	
}