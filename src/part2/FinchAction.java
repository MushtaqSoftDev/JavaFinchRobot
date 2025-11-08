/*
 * FinchAction.java        1.0 may 22, 2024
 *
 * Modela el programa.
 *
 * Copyright 2024 grupo de marlene, kevin, mushtaq, josue, alex <https://gitlab.inf.edt.cat/a212384kg/m03_projecte_robot>
 *
 * Este es un software libre, licenciado bajo la Licencia Pública General de GNU v3.
 * Vea http://www.gnu.org/licenses/gpl.html para más información.
 */

package part2;

import finchRobot.Finch;

/**
 * La clase FinchAction es una clase abstracta que representa una acción que un robot Finch puede realizar.
 * 
 * @version 1.0 may 22, 2024
 */
public abstract class FinchAction {

    // El robot Finch asociado con esta acción.
    protected final Finch finch;
    
    // La acción que se va a realizar.
    protected final String action;

    /**
     * Constructor que inicializa la acción y el robot Finch.
     * 
     * @param action una cadena que describe la acción
     * @param finch el robot Finch que realizará la acción
     */
    public FinchAction(String action, Finch finch) {
        this.action = action;
        this.finch = finch;
    }

    /**
     * Obtiene la acción.
     * 
     * @return la acción como una cadena
     */
    public String getAction() {
        return action;
    }

    /**
     * Obtiene el robot Finch.
     * 
     * @return el robot Finch
     */
    public Finch getFinch() {
        return finch;
    }

    /**
     * Método abstracto que debe ser implementado por las subclases para ejecutar la acción específica.
     */
    public abstract void execute();

    /**
     * Retorna una cadena que representa el objeto FinchAction.
     * 
     * @return una cadena que representa la acción y el robot Finch
     */
    @Override
    public String toString() {
        return "FinchAction [finch=" + finch + ", action=" + action + "]";
    }
}
