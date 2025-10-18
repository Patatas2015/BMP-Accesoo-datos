package bmp;

import java.util.InputMismatchException;
import java.util.Scanner;

// Creo un exception propia para los rangos de los colores
class MiExcepcion0_255 extends Exception {
	public MiExcepcion0_255() {
		super();
	}

	public String toString() {
		return ("Se producio un error debido a que no se cumplio el rango de numeros");
	}
}

//Creo un exception propia para evitar que sea mas grande el caudro
class MiExceptionTamaño extends Exception {
	public MiExceptionTamaño() {
		super();
	}

	public String toString() {
		return ("El cuadrado no puede ser mas grande que la imagen");
	}
}

public class Creacion_bmp {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		try {
			// Empezamos pidiendo todos los datos necesarios para el archivo BMP
			System.out.print("Nombre del archivo BMP (sin extension): ");
			String nombreArchivo = sc.nextLine();

			System.out.print("Tamaño de la imagen (px): ");
			int tamañoImagen = sc.nextInt();

			System.out.print("Tamaño del cuadrado (px): ");
			int tamañoCuadrado = sc.nextInt();
			// Si se cumple el if se lanzara la exception
			if (tamañoImagen <= tamañoCuadrado) {
				throw new MiExceptionTamaño();
			}
			sc.nextLine();

			// Los colores se determinaran mediante los tres bytes de colores
			System.out.print("Color del fondo (0-255): red, green, blue ");
			int redFondo = sc.nextInt();
			int grennFondo = sc.nextInt();
			int blueFondo = sc.nextInt();
			// Si se cumple el if se lanzara la exception
			if ((redFondo < 0 || redFondo > 255) || (grennFondo < 0 || grennFondo > 255)
					|| (blueFondo < 0 || blueFondo > 255)) {
				throw new MiExcepcion0_255();
			}
			Color_bmp colorFondo = new Color_bmp(redFondo, grennFondo, blueFondo);

			System.out.print("Color del cuadro (0-255): red, green, blue ");
			int redCuadro = sc.nextInt();
			int greenCuadro = sc.nextInt();
			int blueCuadro = sc.nextInt();
			if ((redCuadro < 0 || redCuadro > 255) || (greenCuadro < 0 || greenCuadro > 255)
					|| (blueCuadro < 0 || blueCuadro > 255)) {
				throw new MiExcepcion0_255();
			}
			Color_bmp colorCuadro = new Color_bmp(redCuadro, greenCuadro, blueCuadro);

			// Creacion del BMP mediante otra clase
			new Generar_BMP("C:\\Users\\garci\\OneDrive\\Documentos\\hola\\").construir(nombreArchivo, tamañoImagen,
					tamañoCuadrado, colorFondo, colorCuadro);
			System.out.println("Archivo BMP generado exitosamente: " + nombreArchivo);

			// Excepciones para posibles errores al introducir caracteres
		} catch (InputMismatchException e) {
			System.err.println("Debes poner numeros");

		} catch (MiExcepcion0_255 e) {
			System.out.println(e.toString());

		} catch (MiExceptionTamaño e) {
			System.out.println(e.toString());

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
