package MiJuego;

import java.util.Random;

import Core.Field;

import Core.PhysicBody;
import Core.Sprite;


public class Enemigo extends PhysicBody implements Disparable{
	double vida;
	
	public Enemigo(String name, int x1, int y1, int x2, int y2, double angle, String path, Field f, int vida) {
		super(name, x1, y1, x2, y2, angle, path, f);
		this.vida = vida;
		this.setConstantForce(0, 0.5);
	}

	@Override
	public void onCollisionEnter(Sprite sprite) {

	}

	@Override
	public void onCollisionExit(Sprite sprite) {
		
	}

	@Override
	public void danyar() {
		this.vida--;
		if (this.vida <= 0) {
			this.delete();
			this.delete = true;
		}
	}
	
	public void danyarfuego() {
		this.vida =  this.vida - 0.1;
		if (this.vida <= 0) {
			this.delete();
			this.delete = true;
		}
	}

	public void dispararManzana() {
		Random r = new Random();
		int a = r.nextInt(0,1000);
		int y1 = (int) (this.y1+a);
		ProjectilEnemicTragable p = new ProjectilEnemicTragable("apple", (int) this.x1, y1, (int) this.x1+50, y1+50,
				0, "resources/apple.png", this.f);
		if (this.flippedX == false) {
			p.setVelocity(-3, 0);
			p.flippedX = false;
		} else {
			p.setVelocity(3, 0);
			p.flippedX = true;
		}
	}
	
	public void disparar() {
		ProjectilEnemic p = new ProjectilEnemic("projectil", (int) this.x1, (int) this.y1, (int) this.x2, (int) this.y2,
				0, "resources/fuego.jpg", this.f);
		if (this.flippedX == false) {
			p.setVelocity(-3, 0);
			p.flippedX = false;
		} else {
			p.setVelocity(3, 0);
			p.flippedX = true;
		}

	}

}