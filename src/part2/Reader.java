
/*
 * Reader.java        1.0 may 22, 2024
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
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.logging.Level;
import java.util.logging.Logger;


/**
 * Modelizes reader objects of text files.
 * 
 * This class allows reading from text files or the keyboard.
 * 
 * @version 1.0
 */
public class Reader {

    private BufferedReader br = null;

    /**
     * Constructor.
     * 
     * Initializes the reader to read from the keyboard.
     */
    public Reader() {
        br = new BufferedReader(new InputStreamReader(System.in));
    }

    /**
     * Constructor.
     * 
     * Initializes the reader to read from a specified file.
     * 
     * @param fileName the file's name.
     */
    public Reader(final String fileName) {
        try {
            br = new BufferedReader(new FileReader(fileName));
        } catch (FileNotFoundException ex) {
            Logger.getLogger(Reader.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    /**
     * Reads a line from the keyboard or from the text file.
     * 
     * @return a string with the read line without the ending \n, or null if an error occurs.
     */
    public String readLine() {
        String line = null;
        try {
            line = br.readLine();
        } catch (IOException ex) {
            Logger.getLogger(Reader.class.getName()).log(Level.SEVERE, null, ex);
        }
        return line;
    }

    /**
     * Reads a character from the keyboard or from the text file.
     * 
     * @return the int value of the read character, or -1 if reading another character is not possible.
     */
    public int read() {
        int c = -1;
        try {
            c = br.read();
        } catch (IOException ex) {
            Logger.getLogger(Reader.class.getName()).log(Level.SEVERE, null, ex);
        }
        return c;
    }

    /**
     * Closes the buffer.
     */
    public void close() {
        try {
            br.close();
        } catch (IOException ex) {
            Logger.getLogger(Reader.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
