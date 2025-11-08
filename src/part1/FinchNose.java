/*
 * FinchNose.java        1.0 may 22, 2024
 *
 * Models the program.
 *
 * Copyright 2024 grupo de marlene,kevin,mushtaq,josue,alex <https://gitlab.inf.edt.cat/a212384kg/m03_projecte_robot>
 *
 * This is free software, licensed under the GNU General Public License v3.
 * See http://www.gnu.org/licenses/gpl.html for more information.
 */

package part1;
import finchRobot.Finch;

/**
 * La clase FinchNose controla el color del LED en la nariz de un robot Finch.
 * Esta clase toma una cadena (string) que dice cómo cambiar el color del LED
 * y luego le dice al robot Finch que cambie el color según esa cadena.
 * 
 * @version 1.0 Feb 1, 2022
 * @see FinchAction
 */
public class FinchNose extends FinchAction {
 
	 /**
     * Constructor que llama al constructor de FinchAction con los parámetros action y finch.
     * 
     * @param action una cadena que dice qué hacer
     * @param finch el robot Finch
     */
 public FinchNose(String action, Finch finch) {
  super(action, finch);
 }

 public void execute() {
	 /**
	     * Ejecuta la acción para cambiar el color del LED en la nariz del Finch.
	     * Este método:
	     * 1. Divide la cadena de acción en partes usando espacios como separadores.
	     * 2. Toma la segunda parte y la convierte en un número para el color rojo.
	     * 3. Toma la tercera parte y la convierte en un número para el color verde.
	     * 4. Toma la cuarta parte y la convierte en un número para el color azul.
	     * 5. Usa estos números para cambiar el color del LED en la nariz del Finch.
	     */
	 String nose[] = getAction().split("\\s+");
		int red = Integer.valueOf(nose[1]);
		int green = Integer.valueOf(nose[2]);
		int blue = Integer.valueOf(nose[3]);
		getFinch().setLED(red, green, blue);
 }
 
 @Override
 public String toString() {
	    /**
	     * Crea una cadena que describe la acción de cambiar el color del LED.
	     * 
	     * @return una cadena que describe la acción del LED
	     */
	 String n = "NOSE " + getAction();
	 return n;
 }

}
