package MiJuego;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;

import Core.Field;
import Core.Sprite;
import Core.Window;
import Part3.Obstacle;

public class main {
	static Field f = new Field();
	static Window w = new Window(f);
	static Random r = new Random();

	public static void main(String[] args) throws InterruptedException {
		menu op1 = new menu("caja1", 50, 50, 200, 100, f);
		menu op2 = new menu("caja2", 50, 150, 200, 200, f);
		menu op3 = new menu("caja3", 50, 250, 200, 300, f);
		Texto t1 = new Texto("t1", 75, 50, 200, 80, "Partida Nueva", f);
		Texto t2 = new Texto("t1", 100, 150, 200, 180, "Cargar", f);
		Texto t3 = new Texto("t1", 110, 250, 200, 280, "Salir", f);

		boolean sortir = false;
		while (!sortir) {
			f.draw();
			Thread.sleep(30);
			sortir = mouseClick();
			w.playMusic("resources/menu.wav");
			if (!sortir) {
				w.changeField(f);
				f.background = "resources/menu.jpg";
			}
		}
	}

	private static boolean mouseClick() throws InterruptedException {
		// System.out.println(f.getMouseOverX()+", "+f.getMouseOverY());
		boolean fin = false;
		ArrayList<Sprite> listaSpritesClickados = f.getCurrentMouseSprite();
		for (Sprite s : listaSpritesClickados) {
			switch (s.name) {
			case "caja1":
				Field f = new Field();
				w.changeField(f);
				System.out.println("BIENVENIDO");
				Door puerta = new Door("a", 4500, 1000, 4600, 1200, 0, "resources/door.png", f);
				
				Kirby pj = new Kirby("a", 50, 50, 100, 150, 0, "resources/kirby.png", f);
				EnemigoComun e = new EnemigoComun("a", 900, 800, 950, 900, 0, "resources/fireEnemy2.png", f, 3,
						Tipo.FUEGO);
				EnemigoComun e2 = new EnemigoComun("a", 800, 800, 850, 900, 0, "resources/enemigo.png", f, 3);
				EnemigoComun e3 = new EnemigoComun("a", 1800, 800, 1850, 900, 0, "resources/enemigo.png", f, 3);
				
				Roca roca1 = new Roca("Roca", 0, 900, 2000, 1500, 0, "resources/suelo.jpg", f, 20);
				Roca roca2 = new Roca("Roca", 2100, 900, 3000, 1500, 0, "resources/suelo.jpg", f, 20);
				Roca roca3 = new Roca("Roca", 4100, 1200, 5000, 1500, 0, "resources/suelo.jpg", f, 20);
				
				Plataforma o = new Plataforma("a", 600, 600, 700, 700, 0, "resources/rock1.png", f);
				Plataforma o2 = new Plataforma("a", 1300, 600, 1700, 700, 0, "resources/rock1.png", f);
				Plataforma o3 = new Plataforma("a", 1700, 500, 1800, 600, 0, "resources/rock1.png", f);
				
				
				gordo g11 = new gordo("a", 2000, 800, 2100, 900, 0, "resources/gordo.png", f);
				gordo g22 = new gordo("a", 4400, 1000, 4500, 1200, 0, "resources/gordo.png", f);
				gordo g33 = new gordo("a", 4600, 1000, 4700, 1200, 0, "resources/gordo.png", f);
				gordo g44 = new gordo("a", 3000, 300, 3100, 400, 0, "resources/gordo.png", f);
				gordo g55 = new gordo("a", 2500, 500, 2600, 600, 0, "resources/gordo.png", f);
				gordo g66 = new gordo("a", 1900, 500, 2000, 600, 0, "resources/gordo.png", f);
				gordo g77 = new gordo("a", 100, 500, 200, 600, 0, "resources/gordo.png", f);
				gordo g88 = new gordo("a", 100, 500, 200, 600, 0, "resources/gordo.png", f);
				
				w.stopMusic();
				w.playMusic("resources/kirbysong.wav");
				while (!pj.delete) {
					f.draw();
					Thread.sleep(30);
					DispararEnemic(e);
					f.background = "resources/fondo.gif";
					f.lockScroll(pj, w);
					input(pj);
				}
				w.stopMusic();
				break;
			case "caja2":
				Field f1 = new Field();
				w.changeField(f1);
				System.out.println("BIENVENIDO");
				Door puerta3 = new Door("a", 4500, 1000, 4600, 1200, 0, "resources/door.png", f1);
				
				Kirby pj1 = new Kirby("a", 50, 50, 100, 150, 0, "resources/kirby.png", f1);
				EnemigoComun e33 = new EnemigoComun("a", 900, 800, 950, 900, 0, "resources/fireEnemy2.png", f1, 3,
						Tipo.FUEGO);
				EnemigoComun e23 = new EnemigoComun("a", 800, 800, 850, 900, 0, "resources/enemigo.png", f1, 3);
				EnemigoComun e333 = new EnemigoComun("a", 1800, 800, 1850, 900, 0, "resources/enemigo.png", f1, 3);
				
				Roca roca13 = new Roca("Roca", 0, 900, 2000, 1500, 0, "resources/suelo.jpg", f1, 20);
				Roca roca23 = new Roca("Roca", 2100, 900, 3000, 1500, 0, "resources/suelo.jpg", f1, 20);
				Roca roca33 = new Roca("Roca", 4100, 1200, 5000, 1500, 0, "resources/suelo.jpg", f1, 20);
				
				Plataforma o333 = new Plataforma("a", 600, 600, 700, 700, 0, "resources/rock1.png", f1);
				Plataforma o23 = new Plataforma("a", 1300, 600, 1700, 700, 0, "resources/rock1.png", f1);
				Plataforma o33 = new Plataforma("a", 1700, 500, 1800, 600, 0, "resources/rock1.png", f1);
				
				
				gordo g113 = new gordo("a", 2000, 800, 2100, 900, 0, "resources/gordo.png", f1);
				gordo g223 = new gordo("a", 4400, 1000, 4500, 1200, 0, "resources/gordo.png", f1);
				gordo g333 = new gordo("a", 4600, 1000, 4700, 1200, 0, "resources/gordo.png", f1);
				gordo g443 = new gordo("a", 3000, 300, 3100, 400, 0, "resources/gordo.png", f1);
				gordo g553 = new gordo("a", 2500, 500, 2600, 600, 0, "resources/gordo.png", f1);
				gordo g663 = new gordo("a", 1900, 500, 2000, 600, 0, "resources/gordo.png", f1);
				gordo g773 = new gordo("a", 100, 500, 200, 600, 0, "resources/gordo.png", f1);
				gordo g883 = new gordo("a", 100, 500, 200, 600, 0, "resources/gordo.png", f1);
				
				w.stopMusic();
				w.playMusic("resources/kirbysong.wav");
				cargar(pj1);
				w.stopMusic();
				w.playMusic("resources/kirbysong.wav");
				while (!pj1.delete) {
					f1.draw();
					Thread.sleep(30);
					DispararEnemic(e33);
					f1.background = "resources/fondo.gif";
					f1.lockScroll(pj1, w);
					input(pj1);
				}
				w.stopMusic();
				break;
			case "caja3":
				w.stopMusic();
				w.close();
				fin = true;
				break;
			}
		}
		return fin;
	}

	private static void guardar(Kirby k) {
		try {
			File f = new File("save1.txt");
			FileWriter fw;
			fw = new FileWriter(f);
			BufferedWriter bw = new BufferedWriter(fw);
			System.out.println("Writer Carregat Correctament");
			bw.append(k.x1 + ";");
			bw.append(k.y1 + ";");
			bw.append(k.x2 + ";");
			bw.append(k.y2 + ";");
			bw.append(k.gordo + ";");
			bw.append(k.tipus + ";");
			bw.append(k.posibletipo + ";");
			bw.append(k.vida + ";");

			bw.flush();
			bw.close();
			fw.close();
		} catch (FileNotFoundException e) {
			System.out.println("El fitxer no existeix");
			e.printStackTrace();
		} catch (IOException e) {
			System.out.println("Excepció general d'escriptura");
			e.printStackTrace();
		}
	}

	private static void cargar(Kirby k) {
		try {
			File f = new File("save1.txt");
			FileReader fr;
			fr = new FileReader(f);
			BufferedReader br = new BufferedReader(fr);
			System.out.println("Reader Carregat Correctament");
			while (br.ready()) {
				String[] linea = br.readLine().split(";");
				k.x1 = Float.parseFloat(linea[0]);
				k.y1 = Float.parseFloat(linea[1]);
				k.x2 = Float.parseFloat(linea[2]);
				k.y2 = Float.parseFloat(linea[3]);
				k.gordo = Boolean.parseBoolean(linea[4]);

				if (linea[5].equals("FUEGO")) {
					k.tipus = Tipo.FUEGO;
				} else {
					k.tipus = Tipo.NINGUNO;
				}

				if (linea[6].equals("FUEGO")) {
					k.posibletipo = Tipo.FUEGO;
				} else {
					k.posibletipo = Tipo.NINGUNO;
				}
				k.vida = Integer.parseInt(linea[7]);
			}
			fr.close();
			br.close();
		} catch (FileNotFoundException e) {
			System.out.println("El fitxer no existeix");
			e.printStackTrace();
		} catch (IOException e) {
			System.out.println("Excepció general de lectura");
			e.printStackTrace();
		}
	}

	public static void DispararEnemic(Enemigo e) {
		if (!e.delete) {
			int random = r.nextInt(0, 100);
			if (random == 5) {
				e.dispararManzana();
			}
		}
	}
	

	
	public static void input(Kirby k) throws InterruptedException {
		if (!k.delete) {
			if (w.getKeysDown().contains('w')) {
				if(k.end) {
					w.changeField(f);
				}
				if(k.door) {
					Field f2 = new Field();
					w.changeField(f2);
					f2.background = "resources/fondo2.jpg";
					Final end = new Final("end", 5500, 700, 5600, 900, 0, "resources/final.jpg", f2);
					k.setField(f2);
					k.x1 = 300;
					k.y1 = 800;
					k.x2 = 350;
					k.y2 = 900;
					Roca roca11 = new Roca("Roca", 300, 900, 3000, 1500, 0, "resources/suelo.jpg", f2, 20);
					Roca roca = new Roca("fa", 5000, 900, 6000, 2500, 0, "resources/suelo.jpg", f2, 20);
					Enemigo whispy = new Enemigo("boss", 2000, 100, 3000, 900, 0, "resources/WhispyWoods.png", f2, 20);
					System.out.println(k.x1);
					w.playMusic("resources/kirbysong.wav");
					
					while (!k.delete) {
						
						f2.draw();
						Thread.sleep(30);
						f2.lockScroll(k, w);
						input(k);
						DispararEnemic(whispy);
					}
					w.stopMusic();
				}
			}
			
			if (w.getKeysDown().contains('1')) {
				guardar(k);
			}

			if (w.getKeysDown().contains('f')) {
				k.moviment(Input.QUITARPODER);
			}
			if (w.getPressedKeys().contains('d')) {
				k.moviment(Input.DRETA);
			}
			if (w.getPressedKeys().contains('a')) {
				k.moviment(Input.ESQUERRA);
			}
			if (w.getKeysUp().contains('d')) {
				k.moviment(Input.QUIET);
				k.tragando = false;
			}
			if (w.getKeysUp().contains('a')) {
				k.moviment(Input.QUIET);
				k.tragando = false;
			}

			if (w.getPressedKeys().contains('s')) {
				k.moviment(Input.AGACHADO);
				k.tragando = false;
			}
			if (w.getKeysUp().contains('a')) {
				k.moviment(Input.QUIET);
				k.tragando = false;
			}

			if (w.getKeysDown().contains(' ')) {
				if (k.gordo) {
					if (k.aterra)
						k.moviment(Input.SALT);

				} else {
					k.moviment(Input.SALT);
					k.aire = true;
				}
			}
			if (k.tipus == Tipo.FUEGO) {
				if (w.getPressedKeys().contains('z')) {
					k.moviment(Input.ESCUPIR);
				}
			}
			if (k.gordo || k.aire) {
				k.tragando = false;
				if (w.getKeysDown().contains('z')) {
					k.moviment(Input.ESCUPIR);
					k.gordo = false;
					k.changeImage("resources/kirby.png");
				}
			} else {
				if (w.getPressedKeys().contains('z')) {
					if (k.tipus == Tipo.NINGUNO) {
						k.moviment(Input.TRAGAR);
						k.tragando = true;
					}
				}
				if (w.getKeysUp().contains('z')) {
					k.moviment(Input.DEJARTRAGAR);
					k.tragando = false;
					k.changeImage("resources/kirby.png");
				}
			}
		}

	}

}
