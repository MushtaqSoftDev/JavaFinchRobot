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

package part2;
import finchRobot.Finch;

/**
 * La clase FinchNose representa una acción que controla el color del LED en la nariz de un robot Finch.
 * Esta clase toma una cadena de acción que describe el color y la intensidad del LED y la ejecuta en el robot Finch.
 * 
 * @version 1.0 Feb 1, 2022
 */
public class FinchNose extends FinchAction {
 
    /**
     * Constructor de la clase FinchNose.
     * 
     * @param action una cadena que describe la acción del color de la nariz
     * @param finch el robot Finch sobre el cual se ejecutará la acción
     */
    public FinchNose(String action, Finch finch) {
        super(action, finch);
    }

    /**
     * Ejecuta la acción de color de la nariz en el robot Finch.
     * Extrae los parámetros de la acción de color y los utiliza para establecer el color del LED en la nariz del robot.
     */
    public void execute() {
        // Divide la acción en partes separadas por espacios en blanco y las almacena en un array nose.
        String nose[] = getAction().split("\\s+");
        // Convierte la segunda parte de la acción en un número entero que representa la intensidad del color rojo.
        int red = Integer.valueOf(nose[1]);
        // Convierte la tercera parte de la acción en un número entero que representa la intensidad del color verde.
        int green = Integer.valueOf(nose[2]);
        // Convierte la cuarta parte de la acción en un número entero que representa la intensidad del color azul.
        int blue = Integer.valueOf(nose[3]);
        // Llama al método setLED del objeto Finch para establecer el color del LED en la nariz del robot.
        getFinch().setLED(red, green, blue);
    }
 
    /**
     * Retorna una cadena que describe la acción de color de la nariz.
     * 
     * @return una cadena que representa la acción de color de la nariz
     */
    @Override
    public String toString() {
        // Crea una cadena de texto que describe la acción de color de la nariz.
        String n = "NOSE " + getAction();
        // Devuelve la cadena de texto.
        return n;
    }

}
