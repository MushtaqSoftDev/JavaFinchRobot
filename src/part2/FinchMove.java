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

package part2;
import finchRobot.Finch;

/**
 * La clase FinchMove representa una acción de movimiento para un robot Finch.
 * Esta clase toma una cadena de acción que describe el movimiento y la ejecuta en el robot Finch.
 * 
 * @version 1.0 Feb 1, 2022
 */
public class FinchMove extends FinchAction {

    /**
     * Constructor de la clase FinchMove.
     * 
     * @param action una cadena que describe la acción de movimiento
     * @param finch el robot Finch sobre el cual se ejecutará la acción
     */
    public FinchMove(String action, Finch finch) {
        super(action, finch); 
    }
 
    /**
     * Ejecuta la acción de movimiento en el robot Finch.
     * Extrae los parámetros de la acción de movimiento y los utiliza para establecer las velocidades de las ruedas del robot.
     */
    @Override
    public void execute() {
        // Divide la acción en partes separadas por espacios en blanco y las almacena en un array move.
        String move [] = getAction().split("\\s");
        // Convierte la segunda parte de la acción en un número entero que representa la duración del movimiento.
        int duration = Integer.parseInt(move[1]);
        // Convierte la tercera parte de la acción en un número entero que representa la velocidad de la rueda izquierda.
        int left = Integer.parseInt(move[2]);
        // Convierte la cuarta parte de la acción en un número entero que representa la velocidad de la rueda derecha.
        int right = Integer.parseInt(move[3]);
        // Llama al método setWheelVelocities del objeto Finch para establecer las velocidades de las ruedas y la duración del movimiento.
        getFinch().setWheelVelocities(left, right, duration);
    }
 
    /**
     * Retorna una cadena que describe la acción de movimiento.
     * 
     * @return una cadena que representa la acción de movimiento
     */
    @Override
    public String toString() {
        // Crea una cadena de texto que describe la acción de movimiento.
        String n = "MOVE " + getAction();
        // Devuelve la cadena de texto.
        return n; 
    }
}
