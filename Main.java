import java.util.Scanner;

public class Main {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		int op = 0;

		Posicion p = new Posicion();

		HiloEscribe h1 = new HiloEscribe(p);
		HiloEscribe h2 = new HiloEscribe(p);

		do {
			System.out.println("\n Menu");
			System.out.println("1- Iniciar hilos");
			System.out.println("2- Pausar hilos");
			System.out.println("3- Continuar hilos");
			System.out.println("4- Mostrar contenido del arreglo");
			System.out.println("5- Terminar hilos");
			System.out.println("6- Salir");
			System.out.print("Opcicion: ");
			op = sc.nextInt();

			switch (op) {
			case 1:
			    
			    h1.start();
			    h2.start();
			    
				break;

			case 2:
			    
			    h1.pausar();
			    h2.pausar();
			    
			    

				case 3:
				    
				    h1.notify();
				    h2.notify();
				    

						break;

					case 4:
						break;

					case 5:
						break;

					case 6:
						System.out.println("Saliendo.");
						break;

					default:
						System.out.println("Opcion no valida.");
					}

				}
				while (op != 6);

			}
		}
    }
}