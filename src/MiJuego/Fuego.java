package MiJuego;

import java.util.Timer;
import java.util.TimerTask;

import Core.Field;
import Core.PhysicBody;
import Core.Sprite;

public class Fuego extends PhysicBody {
	Kirby k;
	
	public Fuego(String name, int x1, int y1, int x2, int y2, double angle, String path, Field f) {
		super(name, x1, y1, x2, y2, angle, path, f);
		this.trigger = true;
		timer.schedule(task1, 50, 50);
	}
	
	public Fuego(String name, int x1, int y1, int x2, int y2, double angle, String path, Field f, Kirby k) {
		super(name, x1, y1, x2, y2, angle, path, f);
		this.trigger = true;
		this.k = k;
		timer.schedule(task1, 50, 50);
	}

	public Fuego(Fuego p, int x1, int y1, int x2, int y2) {
		super(p.name, x1, y1, x2, y2, 0, p.path, p.f);
		this.trigger = true;
		timer.schedule(task1, 50, 50);
	}

	@Override
	public void onCollisionEnter(Sprite sprite) {
		if(!this.delete) {
	        if(sprite instanceof Enemigo) {
	        	Enemigo d = (Enemigo) sprite;
	            d.danyarfuego();
	            System.out.println("fuego");
	        }
	        
	        if(sprite instanceof Roca) {
	        	if(this.x1< sprite.x1)
	            this.delete();
	        }
		}
		
	}
	
	@Override
	public void onCollisionExit(Sprite sprite) {

	}
	
	@Override
	public void onTriggerEnter(Sprite sprite) {
		if(!this.delete) {
	        if(sprite instanceof Enemigo) {
	        	Enemigo d = (Enemigo) sprite;
	            d.danyarfuego();
	            System.out.println("fuego");
	            this.delete();
	        }
	        
	        if(sprite instanceof Roca) {
	        	if(this.x1< sprite.x1)
	            this.delete();
	        }
		}
	}

	@Override
	public void onTriggerExit(Sprite sprite) {
		// TODO Auto-generated method stub
		super.onTriggerExit(sprite);
	}

	@Override
	public void update() {
		
	}
	
	Timer timer = new Timer();
    //tasca. Cada tasca es individual. si vols 5 events necessitaras 5 tasques.
    TimerTask task1 = new TimerTask() {
        //la funció run indica tot allò que volguem executar
        @Override
        public void run()
        {
        	borrar();
        }
    };
    
	private void borrar() {
		this.delete();
		this.delete = true;
	}

	
    


}