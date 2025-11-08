/*
 * FinchActionList.java        1.0 may 22, 2024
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
import java.util.ArrayList;

/**
 * Esta clase FinchActionList maneja una lista de acciones que un robot Finch puede ejecutar.
 */
public class FinchActionList {
 
  private final String fileName;
  private ArrayList<FinchAction> actions;
  private final Finch finch;
  
  /*
   * Constructor de clase FinchActionList
   * @param fileName - archivo con acciones a realizar
   * Ex: MOVE 1500 150 200
   *     NOSE 255 0 0 
   * 
   */
  public FinchActionList(String fileName) {
    this.fileName = fileName;
    this.actions = new ArrayList<FinchAction>();
    this.finch = new Finch();
  }
  
  /*
   * Get ActionList
   * @return actions
   */
  
  public ArrayList<FinchAction> getActions() {
    return actions;
  }
  
  /*
   * Get Finch
   * @return finch
   */
  public Finch getFinch() {
    return finch;
  }
  
  /*
   * Recibe una lista de acciones e inicializa actions
   * @params 
   */
  public void setActions(ArrayList<FinchAction> actions) {
    this.actions = actions;
  }
  
  /*
   * Get FileName
   * @return fileName
   */
  public String getFileName() {
    return fileName;
  }
  
  /*
   * Añade una finchAction al array de acciones
   * @params finchACtion
   */
  public void addAction(FinchAction finchAction) {
	  this.actions.add(finchAction);
  }
  
  /*
   * Elimina una finchAction del array de acciones
   * @params finchACtion
   */
  public void removeAction(FinchAction finchAction){
	    this.actions.remove(finchAction);
  }
  
  /*
   * Elimina el archivo de acciones
   */
  public void removeFile(){
	    Files.delete(fileName);
  }
  
  /*
   * Dado el archivo de acciones 'fileName' extrae cada linea
   * de acciones y las clasifica según son movimientos
   * o colores de la nariz del Finch
   */
  public void importOrders(){
	  Reader fr = new Reader(fileName);
	  String lf = fr.readLine();
	  FinchNose fNose;
	  FinchMove fMove;
	  while (lf != null){
		String robot [] = lf.split(" ");  
		if (robot[0].equals("NOSE")) {
			fNose = new FinchNose(lf, finch);
			actions.add(fNose);
		} else {
			fMove = new FinchMove(lf, finch);
			actions.add(fMove);
		}
		lf = fr.readLine();
	  }
  }
  
  /*
   * Dada la lista de acciones 'actions' escribe en un archivo
   * cada acción. Exporta todas las acciones de la lista en un archivo 'fileName'
   */
  public void exportOrders(){
	  Writer wr = new Writer(fileName);
	  for (FinchAction action : actions) {
		  wr.println(action.getAction());
	  }
	  wr.close();
	  System.out.println("Orders exported to file " + fileName);
  }
  
  /*
   * Muestra todas las acciones de la lista 'actions' en pantalla
   */
  public void displayOrders(){
	  for (FinchAction action : actions) {
	    	System.out.println(action.toString());
	    }
  }
  
  /*
   * Vacía la lista de acciones 'actions'
   */
  public void removeOrders(){
	  actions.clear();
	  System.out.println("All orders removed");
  }
  
  /*
   * Por cada acción de la lista de acciones 'actions' ejecuta cada una de ellas
   * con un intervalo de 'seconds'
   * @params seconds
   */
  public void execute(String seconds) {
	  int waitTime = Integer.valueOf(seconds);
	    for (FinchAction action : actions) {
	    	action.execute();
	    	try {
	    		Thread.sleep(waitTime * 1000); 
	    	} catch (InterruptedException e) {
	    		System.err.println("Error executing orders: " + e.getMessage());
	    	}
	    }
	    System.out.println("Orders executed");
  }
  
  /*
   * Por cada linea de 'order' ejecuta la acción correspondiente según sea
   * movimiento o color.
   * @params order
   */
  public void executeOrder(String order) {
	String lines[] = order.split("\n");
	String camps[];
	
	for (String s : lines) {
		camps = s.split("\\s+");
		if (camps[0].equals("NOSE")) {
			FinchNose fn = new FinchNose(s, this.finch);
			fn.execute();
		} else if (camps[0].equals("MOVE")) {
			FinchMove fm = new FinchMove(s, this.finch);
			fm.execute();
		}
	}		
}

}
