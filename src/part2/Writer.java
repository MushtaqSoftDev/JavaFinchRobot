
/*
 * Writer.java        1.0 may 22, 2024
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
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.logging.Level;
import java.util.logging.Logger;
/**
 * Modelizes writer objects of text files.
 * 
 * This class allows writing to text files or the console.
 * 
 * @version 1.0
 */
public class Writer {

    private PrintWriter pw = null;

    /**
     * Constructor.
     * 
     * Initializes the writer to write to the console.
     */
    public Writer() {
        pw = new PrintWriter(System.out);
    }

    /**
     * Constructor.
     * 
     * Initializes the writer to write to a specified file.
     * 
     * @param fileName the name of the file to write to.
     */
    public Writer(final String fileName) {
        try {
            pw = new PrintWriter(new BufferedWriter(new FileWriter(fileName)));
        } catch (IOException ex) {
            Logger.getLogger(Writer.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    /**
     * Writes a char in the text file or the console.
     * 
     * @param c a character to be written.
     */
    public void print(final char c) {
        pw.print(c);
    }

    /**
     * Writes a string in the text file or the console.
     * 
     * @param str a string to be written.
     */
    public void print(final String str) {
        pw.print(str);
    }

    /**
     * Writes an integer number of type int in the text file or the console.
     * 
     * @param num an integer number to be written.
     */
    public void print(final int num) {
        pw.print(num);
    }

    /**
     * Writes a real number of type double in the text file or the console.
     * 
     * @param num a real number to be written.
     */
    public void print(final double num) {
        pw.print(num);
    }

    /**
     * Writes a string plus a new line in the text file or the console.
     * 
     * @param str a string to be written.
     */
    public void println(final String str) {
        pw.println(str);
    }

    /**
     * Writes an integer number of type int plus a new line in the text file or the console.
     * 
     * @param num an integer number to be written.
     */
    public void println(final int num) {
        pw.println(num);
    }

    /**
     * Writes a real number of type double plus a new line in the text file or the console.
     * 
     * @param num a real number to be written.
     */
    public void println(final double num) {
        pw.println(num);
    }

    /**
     * Closes the buffer.
     */
    public void close() {
        pw.close();
    }
}
