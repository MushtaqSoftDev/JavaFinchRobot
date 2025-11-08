/*
 * FinchMove.java        1.0 may 22, 2024
 *
 * Models the program.
 *
 * Copyright 2024 grupo de marlene,kevin,mushtaq,josue,alex <https://gitlab.inf.edt.cat/a212384kg/m03_projecte_robot>
 *
 * This is free software, licensed under the GNU General Public License v3.
 * See http://www.gnu.org/licenses/gpl.html for more information.
 */


package part1;
import java.lang.reflect.Field;

import finchRobot.Finch;

/**
 * La clase FinchMove es una subclase de FinchAction que se utiliza para controlar el movimiento de un robot Finch.
 * Esta clase toma una acción de movimiento como una cadena (string), la descompone en sus partes componentes 
 * y luego ordena al robot Finch que se mueva según esos parámetros.
 * 
 * @version 1.0 may 22, 2024
 * @see FinchAction
 */
public class FinchMove extends FinchAction {
	
	/**
     * Constructor que llama al constructor de la superclase (FinchAction) con los parámetros action y finch.
     * 
     * @param action la cadena que representa la acción de movimiento
     * @param finch el objeto Finch robot
     */
 public FinchMove(String action, Finch finch) {
  super(action, finch); 
 }
 
 @Override
 public void execute() {
	 /*
	  *divide la acción en partes separadas por espacios en blanco y las almacena en un array move.
	  *convierte la segunda parte de la acción en un número entero que representa la duración del movimiento.
	  *convierte la tercera parte de la acción en un número entero que representa la velocidad de la rueda izquierda.
	  *convierte la cuarta parte de la acción en un número entero que representa la velocidad de la rueda derecha.
	  *llama al método setWheelVelocities del objeto Finch para establecer las velocidades de las ruedas y la duración del movimiento.
	  *	   
	  **/
	  String move [] = getAction().split("\\s");
	  int duration = Integer.parseInt(move[1]);
	  int left = Integer.parseInt(move[2]);
	  int right = Integer.parseInt(move[3]);
	  getFinch().setWheelVelocities(left, right, duration);
 }
 
 @Override
 public String toString() {
	     /**
	     * Crea una cadena de texto que describe la acción de movimiento y devuelve la cadena de texto.
	     * 
	     * @return una representación en cadena de la acción de movimiento
	     */
	
	 String n = "MOVE " + getAction();
	 return n; 
}
 

}
