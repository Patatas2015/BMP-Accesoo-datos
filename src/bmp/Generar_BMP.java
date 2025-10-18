package bmp;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URI;

public class Generar_BMP extends File {

	public Generar_BMP(String pathname) {
		super(pathname);
		// TODO Auto-generated constructor stub
	}

	// Con este metodo descomponemos los bytes en orden inverso
	private void writeLEInt(FileOutputStream out, int valor) throws IOException {
		out.write(valor & 0xFF);
		out.write((valor >> 8) & 0xFF);
		out.write((valor >> 16) & 0xFF);
		out.write((valor >> 24) & 0xFF);
	}

	// Igual que el anterior pero para numeros de dos bytes
	private void writeLEShort(FileOutputStream out, int valor) throws IOException {
		out.write(valor & 0xFF);
		out.write((valor >> 8) & 0xFF);
	}

	public void construir(String nombre, int tamañoImagen, int tamañoCuadrado, Color_bmp colorFondo,
			Color_bmp colorCuadrado) {
		try {
			File archivoSalida = new File(this, nombre + ".bmp");
			FileOutputStream bmp = new FileOutputStream(archivoSalida);

			// La imagen usara 3 bytes por pixel
			int anchoBytesFila = tamañoImagen * 3;

			// Si la fila no es multiplo de 4 se le debe de añadir relleno
			int padding = (4 - (anchoBytesFila % 4)) % 4;
			int tamanoData = (anchoBytesFila + padding) * tamañoImagen;

			// Al tamaño total se le tienen que sumar 54 bytes
			int tamanoArchivo = 54 + tamanoData;

			// Estas letras identifican que el archivo es un bitmap
			bmp.write('B');
			bmp.write('M');

			// Indicacion del tamaño completo
			writeLEInt(bmp, tamanoArchivo);

			// Se usa para reservar 4 bytes
			writeLEInt(bmp, 0);

			// El valor viene de 14 + 40 y se indica el comienzo de pixeles reales
			writeLEInt(bmp, 54);

			// Diferentes datos para tamaño
			writeLEInt(bmp, 40);
			writeLEInt(bmp, tamañoImagen);
			writeLEInt(bmp, tamañoImagen);

			writeLEShort(bmp, 1);
			writeLEShort(bmp, 24);
			writeLEInt(bmp, 0);

			// Tamaño del cuadrado
			writeLEInt(bmp, tamanoData);

			// Colores iniciales
			writeLEInt(bmp, 2835);
			writeLEInt(bmp, 2835);

			writeLEInt(bmp, 0);
			writeLEInt(bmp, 0);

			int inicioX = (tamañoImagen - tamañoCuadrado) / 2;
			int inicioY = (tamañoImagen - tamañoCuadrado) / 2;
			int finalX = inicioX + tamañoCuadrado;
			int finalY = inicioY + tamañoCuadrado;
			
			// Variable para poner el ancho del cuadro
			int ancho = tamañoImagen / 10;

			byte temp = 0;

			// Recorremos todo fila a fila
			for (int y = tamañoImagen - 1; y >= 0; y--) {
				for (int x = 0; x < tamañoImagen; x++) {

					Color_bmp colorActual;
					// Con la variable de color dependiendo si se cumple la posicion se pinta de uno
					// o cierto color
					if (x >= inicioX && x < finalX && y >= inicioY && y < finalY) {

						// Con esta condicion dentro de otra se calcula para que el cuadrado de dentro
						// este hueco
						
						if (x < inicioX + ancho || x >= finalX - ancho || y < inicioY + ancho || y >= finalY - ancho) {
							colorActual = colorCuadrado;
						} else {
							// interior del cuadrado
							colorActual = colorFondo;
						}
					} else {
						colorActual = colorFondo;
					}

					bmp.write(colorActual.getBlue());
					bmp.write(colorActual.getGreen());
					bmp.write(colorActual.getRed());
				}

				// Escribir relleno (padding) al final de la fila, si es necesario
				for (int p = 0; p < padding; p++) {
					bmp.write(temp);
				}
			}

			bmp.close();

		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
