package MiJuego;

import java.util.Timer;
import java.util.TimerTask;

import Core.Field;

import Core.PhysicBody;
import Core.Sprite;
import Part3.Obstacle;

public class Kirby extends PhysicBody {
	public boolean aterra;
	public boolean gordo;
	public boolean aire;
	public boolean tragando;
	public Tipo tipus;
	public Tipo posibletipo;
	public boolean cooldown;
	public boolean door;
	public boolean end;
	int vida = 3;

	public Kirby(String name, int x1, int y1, int x2, int y2, double angle, String path, Field f) {
		super(name, x1, y1, x2, y2, angle, path, f);
		this.tipus = Tipo.NINGUNO;
		this.setConstantForce(0, 0.5);
	}

	@Override
	public void onCollisionEnter(Sprite sprite) {
		if(sprite instanceof gordo) {
			this.vida--;
			if (this.flippedX) {
				this.addForce(7, -7);
			} else {
				this.addForce(-7, -7);
			}
		}
		
		if(sprite instanceof Door) {
			this.door = true;
		}
		if(sprite instanceof Final) {
			this.end = true;
		}
		
		if (sprite instanceof Roca || sprite instanceof Plataforma) {
			aterra = true;
			if (this.gordo) {
				this.changeImage("resources/kirbygordo.png");
			} else {
				this.changeImage("resources/kirby.png");
			}
			if (this.aire) {
				if(this.y2 <= sprite.y1)
				escupiraire();
			}
		}

		if (sprite instanceof Poder) {
			if (tragando) {
				sprite.delete();
				sprite.delete = true;
				this.gordo = true;
				this.posibletipo = ((Poder) sprite).tipo;
			}
		}
		if(sprite instanceof ProjectilEnemicTragable) {
			if(this.tragando && !sprite.delete) {
				sprite.delete = true;
				sprite.delete();
				this.gordo = true;
				this.posibletipo = Tipo.FUEGO;
			}else if(!sprite.delete){
				this.vida--;
			}
		}
		if(sprite instanceof Enemigo) {
			if(sprite instanceof EnemigoComun) {
				
			}else {
				this.vida--;
				if (this.flippedX) {
					this.addForce(7, -7);
				} else {
					this.addForce(-7, -7);
				}
			}
		}
		if (sprite instanceof EnemigoComun) {
			if (tragando) {
				sprite.delete = true;
				sprite.delete();
				this.gordo = true;
				this.posibletipo = ((EnemigoComun) sprite).tipo;
			} else {
				this.vida--;
				((EnemigoComun) sprite).vida--;
				System.out.println(((EnemigoComun) sprite).vida);
				if (this.flippedX) {
					this.addForce(7, -7);
				} else {
					this.addForce(-7, -7);
				}
			}
		}
	}

	@Override
	public void onCollisionExit(Sprite sprite) {
		if(sprite instanceof Final) {
			this.end = false;
		}
		if(sprite instanceof Enemigo) {
			this.setForce(0, 0 	);
		}
		if(sprite instanceof Door) {
			this.door = false;
		}
		if (sprite instanceof Roca || sprite instanceof Plataforma) {
			aterra = false;
		}
		if (sprite instanceof Obstacle) {
			if (this.y2 <= sprite.y1) {
				aterra = false;
			}
		}
		if (sprite instanceof EnemigoComun) {
			this.setForce(0, 0);
			((EnemigoComun) sprite).setForce(0, 0);
		}
		if (sprite instanceof gordo) {
			this.setForce(0, 0);
		}
	}
	
	

	@Override
	public void onTriggerEnter(Sprite sprite) {
		super.onTriggerEnter(sprite);
		if(sprite instanceof Door) {
			this.door = true;
		}
		if(sprite instanceof Final) {
			this.end = true;
		}
	}

	@Override
	public void onTriggerStay(Sprite sprite) {
		super.onTriggerStay(sprite);
		if(sprite instanceof Door) {
			this.door = true;
		}
		if(sprite instanceof Final) {
			this.end = true;
		}
	}

	@Override
	public void onTriggerExit(Sprite sprite) {
		super.onTriggerExit(sprite);
		if(sprite instanceof Door) {
			this.door = false;
		}
		if(sprite instanceof Final) {
			this.end = false;
		}
	}

	public void moviment(Input in) {
		if (this.aterra) {
			if (in == Input.DRETA) {
				this.setVelocity(7, 0);
				this.flippedX = false;
				System.out.println("d");
			}
			if (in == Input.ESQUERRA) {
				this.setVelocity(-7, 0);
				this.flippedX = true;
				System.out.println("e");
			}
		} else {
			if (in == Input.DRETA) {
				this.addVelocity(0.3, 0);
				this.flippedX = false;
				System.out.println("d");
			}
			if (in == Input.ESQUERRA) {
				this.addVelocity(-0.3, 0);
				this.flippedX = true;
				System.out.println("e");
			}
		}

		if (in == Input.SALT) {
			this.setVelocity(0, 0);
			this.setForce(0, -3.5);
		}
		if (in == Input.QUIET) {
			this.setVelocity(0, 0);
		}
		if (in == Input.TRAGAR) {
			tragar();
		}
		if (in == Input.DEJARTRAGAR) {
			System.out.println("dejar");
		}
		if (in == Input.ESCUPIR) {
			if (this.aire) {
				escupiraire();
			}
			if (this.gordo) {
				escupir();
			}
			if (this.tipus == Tipo.FUEGO) {
				escupirfuego();
			}
		}
		if (in == Input.AGACHADO) {
			if (this.gordo) {
				this.vida++;
				this.tipus = this.posibletipo;
				this.posibletipo = Tipo.NINGUNO;
				this.gordo = false;
			}
		}
		if (in == Input.QUITARPODER) {
			if (this.tipus != Tipo.NINGUNO) {
				quitarpoder();
			}
		}
	}

	private void quitarpoder() {

		if (this.flippedX == false) {
			Poder e = new Poder("estrella", (int) this.x1, (int) this.y1, (int) this.x2, (int) this.y2, 0,
					"resources/estrella.png", this.f, this);
			e.flippedX = false;
			e.tipo = this.tipus;
		} else {
			Poder e = new Poder("estrella", (int) this.x1, (int) this.y1, (int) this.x2, (int) this.y2, 0,
					"resources/estrella.png", this.f, this);
			e.flippedX = true;
			e.tipo = this.tipus;
		}
		this.tipus = Tipo.NINGUNO;
	}

	private void escupirfuego() {
		if (this.flippedX) {
			Fuego e = new Fuego("Fuego", (int) this.x1 - 200, (int) this.y1, (int) this.x2 - 50, (int) this.y2, 0,
					"resources/fuego.jpg", this.f, this);
			if (this.flippedX == false) {
				e.flippedX = false;
				e.setVelocity(4, 0);

			} else {
				e.flippedX = true;
				e.setVelocity(-4, 0);
			}
		} else {
			Fuego e = new Fuego("Fuego", (int) this.x1 + 50, (int) this.y1, (int) this.x2 + 200, (int) this.y2, 0,
					"resources/fuego.jpg", this.f, this);
			if (this.flippedX == false) {
				e.flippedX = false;
				e.setVelocity(4, 0);

			} else {
				e.flippedX = true;
				e.setVelocity(-4, 0);
			}
		}
	}

	private void tragar() {

	}

	public void escupir() {
		Estrella e = new Estrella("estrella", (int) this.x1, (int) this.y1, (int) this.x2, (int) this.y2, 0,
				"resources/estrella.png", this.f, this);
		if (this.flippedX == false) {
			e.setVelocity(15, 0);
			e.flippedX = false;
		} else {
			e.setVelocity(-15, 0);
			e.flippedX = true;
		}
		this.gordo = false;
	}

	@Override
	public void update() {
		if (this.vida <= 0) {
			this.delete = true;
			this.delete();
		}
		if (this.aire) {
			this.gordo = false;
			this.tragando = false;
			this.changeImage("resources/vol.gif");
		}
		if (this.gordo) {
			this.aire = false;
			this.tragando = false;
			this.changeImage("resources/kirbygordo.png");
		}
		if (this.tragando) {
			this.changeImage("resources/traga.gif");
		}
		if (this.tipus == Tipo.FUEGO) {
			this.changeImage("resources/firekirby.png");
		}
		if (this.tragando == false && this.gordo == false && this.aire == false && this.aterra
				&& this.tipus == Tipo.NINGUNO) {
			this.changeImage("resources/kirby.png");
		}
		if (this.vida <= 0) {
			this.delete = true;
			this.delete();
		}
		if(this.y1 >= 2000) {
			this.delete = true;
			this.delete();
		}
	}

	private void escupiraire() {
		aire a = new aire("aire", (int) this.x1, (int) this.y1, (int) this.x2, (int) this.y2, 0, "resources/cloud.png",
				this.f, this);
		if (this.flippedX == false) {
			a.setVelocity(10, 0);
			a.flippedX = false;
		} else {
			a.setVelocity(-10, 0);
			a.flippedX = true;
		}
		this.aire = false;
	}
}
