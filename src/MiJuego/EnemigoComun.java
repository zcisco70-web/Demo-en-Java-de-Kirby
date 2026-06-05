package MiJuego;

import Core.Field;
import Core.Sprite;

public class EnemigoComun extends Enemigo implements Tragable {
	public Tipo tipo;
	public boolean golpeado;

	public EnemigoComun(String name, int x1, int y1, int x2, int y2, double angle, String path, Field f, int vida) {
		super(name, x1, y1, x2, y2, angle, path, f, vida);
		this.tipo = Tipo.NINGUNO;
		this.setConstantForce(0, 0.5);
		this.flippedX = true;
		this.setVelocity(-4, 0);
	}

	public EnemigoComun(String name, int x1, int y1, int x2, int y2, double angle, String path, Field f, int vida,
			Tipo tipo) {
		super(name, x1, y1, x2, y2, angle, path, f, vida);
		this.tipo = tipo;
		this.setConstantForce(0, 0.5);
	}

	@Override
	public void tragado() {
		if (this.flippedX) {
			this.setForce(-4, 0);
		} else {
			this.setForce(4, 0);
		}
	}

	@Override
	public void onCollisionEnter(Sprite sprite) {
		if (sprite instanceof Kirby) {
			if (sprite.flippedX) {
				this.setForce(-5, -7);
			} else {
				this.setForce(5, -7);
			}
			this.golpeado = true;
		}
		if (sprite instanceof Roca || sprite instanceof Plataforma) {
			if (this.golpeado) {
				this.setVelocity(0, 0);
				this.golpeado = false;
			}
			if (this.flippedX) {
				this.setVelocity(-4, 0);
			} else {
				this.setVelocity(4, 0);
			}
			
			if(this.x1 < sprite.x1) {
				if(this.flippedX) {
					this.flippedX = false;
				}else {
					this.flippedX = true;
				}
				this.setVelocity(-velocity[0], 0);
			}

		}
	}

	@Override
	public void onCollisionExit(Sprite sprite) {
		if (sprite instanceof Kirby) {
			this.setForce(0, 0);
		}
	}

	@Override
	public void update() {
		if (this.vida <= 0) {
			this.delete = true;
			this.delete();
		}
		if(this.tipo == Tipo.FUEGO) {
			this.setVelocity(0, 0);
		}
	}

}
