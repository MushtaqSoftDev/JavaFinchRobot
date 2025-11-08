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

package part2;

import finchRobot.Finch;
import java.sql.*;
import java.util.ArrayList;

/**
 * La clase FinchActionList maneja una lista de acciones para un robot Finch.
 * Permite agregar, eliminar, importar, exportar y ejecutar acciones.
 * 
 * @version 1.0 Feb 1, 2022
 */
public class FinchActionList {

    // El nombre de la tabla en la base de datos.
    private final String tableName;
    
    // Lista de acciones del Finch.
    private ArrayList<FinchAction> actions;
    
    // El robot Finch.
    private final Finch finch;
    
    // Conexión a la base de datos.
    private Connection connection;

    /**
     * Constructor que inicializa la lista de acciones y el robot Finch.
     * 
     * @param tableName el nombre de la tabla en la base de datos
     */
    public FinchActionList(String tableName) {
        this.tableName = tableName;
        this.actions = new ArrayList<FinchAction>();
        this.finch = new Finch();
    }

    /**
     * Obtiene la lista de acciones.
     * 
     * @return la lista de acciones
     */
    public ArrayList<FinchAction> getActions() {
        return actions;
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
     * Establece la lista de acciones.
     * 
     * @param actions la lista de acciones
     */
    public void setActions(ArrayList<FinchAction> actions) {
        this.actions = actions;
    }

    /**
     * Obtiene el nombre de la tabla.
     * 
     * @return el nombre de la tabla
     */
    public String getTableName() {
        return tableName;
    }

    /**
     * Agrega una acción a la lista.
     * 
     * @param finchAction la acción a agregar
     */
    public void addAction(FinchAction finchAction) {
        this.actions.add(finchAction);
    }

    /**
     * Elimina una acción de la lista.
     * 
     * @param finchAction la acción a eliminar
     */
    public void removeAction(FinchAction finchAction) {
        actions.remove(finchAction);
    }

    /**
     * Elimina la tabla de la base de datos.
     * 
     * @throws SQLException si ocurre un error de SQL
     */
    public void removeDataBaseTable() throws SQLException {
        String DropSQL;
        Statement myStatement = connection.createStatement();
        DropSQL = "DROP TABLE " + this.tableName;
        myStatement.executeUpdate(DropSQL);
    }

    /**
     * Importa las órdenes de la base de datos.
     * 
     * @throws SQLException si ocurre un error de SQL
     */
    public void importOrders() throws SQLException {
        String row;
        FinchNose fn;
        FinchMove fm;
        Statement myStatement = this.connection.createStatement();

        ResultSet myResultSet;
        String sentence = "SELECT * FROM " + this.getTableName();
        myResultSet = myStatement.executeQuery(sentence);

        while (myResultSet.next()) {
            if (!myResultSet.wasNull()) {
                row = myResultSet.getString("orden") + " " + myResultSet.getInt("campo1") + " "
                        + myResultSet.getInt("campo2") + " " + myResultSet.getInt("campo3");
                if (myResultSet.getString("orden").equals("NOSE")) {
                    fn = new FinchNose(row, finch);
                    // añade un FinchNose a la lista actions
                    this.addAction(fn);
                } else {
                    fm = new FinchMove(row, finch);
                    // añade un FinchMove a la lista actions
                    this.addAction(fm);
                }
            }
        }
    }

    /**
     * Exporta las órdenes a la base de datos.
     * 
     * @throws SQLException si ocurre un error de SQL
     * @throws ClassNotFoundException si la clase no se encuentra
     */
    public void exportOrders() throws SQLException, ClassNotFoundException {
        String InsertSQL;
        String action;
        PreparedStatement myStatement;

        Statement myStatementDelete = connection.createStatement();
        myStatementDelete.executeUpdate("DELETE * FROM " + this.tableName);
        for (FinchAction fa : actions) {
            action = fa.getAction();
            String camps[] = action.split("\\s+");
            InsertSQL = "INSERT INTO ? VALUES (nextval('id_seq',X,X,X,X))";
            myStatement = connection.prepareStatement(InsertSQL);
            myStatement.setString(1, this.tableName);
            myStatement.setString(2, camps[0]);
            myStatement.setInt(3, Integer.parseInt(camps[1]));
            myStatement.setInt(4, Integer.parseInt(camps[2]));
            myStatement.setInt(5, Integer.parseInt(camps[3]));
            myStatement.executeUpdate(InsertSQL);
        }
    }

    /**
     * Muestra todas las órdenes en la consola.
     */
    public void displayOrders() {
        for (FinchAction action : actions) {
            System.out.println(action.toString());
        }
    }

    /**
     * Elimina todas las órdenes de la lista.
     */
    public void removeOrders() {
        actions.clear();
        System.out.println("All orders removed");
    }

    /**
     * Ejecuta todas las órdenes con un intervalo de tiempo.
     * 
     * @param seconds el tiempo en segundos entre cada acción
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

    /**
     * Ejecuta una orden específica.
     * 
     * @param order la orden a ejecutar
     */
    public void executeOrder(String order) {
        String lines[] = order.split(";");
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

    /**
     * Conecta a la base de datos.
     * 
     * @throws ClassNotFoundException si la clase no se encuentra
     * @throws SQLException si ocurre un error de SQL
     */
    public void connect() throws ClassNotFoundException, SQLException {
        Class.forName("org.postgresql.Driver");
        String urlDB = "jdbc:postgresql://localhost:5432/finch";
        String user = "postgres";
        String password = "postgres";
        connection = DriverManager.getConnection(urlDB, user, password);
        connection.setAutoCommit(true);
    }

    /**
     * Desconecta de la base de datos.
     * 
     * @throws SQLException si ocurre un error de SQL
     */
    public void disconnect() throws SQLException {
        connection.close();
    }

}
