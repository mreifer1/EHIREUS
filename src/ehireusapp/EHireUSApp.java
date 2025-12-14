/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ehireusapp;


import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Calendar;
import java.util.Date;
import javax.swing.InputVerifier;
import javax.swing.JComponent;
import javax.swing.JSpinner;
import javax.swing.JSpinner.DateEditor;
import javax.swing.JTextField;

/**
 *
 * @author nscardi1
 */
public class EHireUSApp {
    
    // Sets up the YYYY/MM/DD formatting for the date selection elements.
    // Used Java documentation found here:
    // https://docs.oracle.com/javase/8/docs/api/javax/swing/JSpinner.DateEditor.html#DateEditor-javax.swing.JSpinner-java.lang.String-
    // https://docs.oracle.com/javase/tutorial/uiswing/components/spinner.html#format
    // https://docs.oracle.com/javase/8/docs/api/javax/swing/JSpinner.DateEditor.html
    // https://docs.oracle.com/javase/8/docs/api/javax/swing/JSpinner.html
    public static final void setupDateEditor(JSpinner spinner) {
        DateEditor editor = new DateEditor(spinner, "yyyy/MM/dd");
        spinner.setEditor(editor);
    }
    
    public static final String formatYYYYMMDDDate(Date date) { 
        // Based on this documentation:
        // https://docs.oracle.com/javase/8/docs/api/java/time/format/DateTimeFormatter.html
        LocalDate localDate = LocalDate.ofInstant(
                date.toInstant(), 
                ZoneId.systemDefault());
        String formattedDate = DateTimeFormatter.ofPattern("yyyy/MM/dd")
                .format(localDate);
        return formattedDate;
    }
    
    public static final Date parseYYYYMMDDDate(String date) {
        // https://docs.oracle.com/javase/8/docs/api/java/time/LocalDate.html
        // https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Date.html
        // https://docs.oracle.com/javase/8/docs/api/java/time/format/DateTimeFormatter.html
        try {
            LocalDate localDate = LocalDate.parse(
                    date, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
                 
            Calendar calendar = Calendar.getInstance();
            
            calendar.set(
                    localDate.getYear(), 
                    localDate.getMonth().getValue() - 1,
                    localDate.getDayOfMonth(),
                    0, 0, 0
                    );
            return calendar.getTime();
            
         
        } catch (DateTimeParseException e) {
            System.err.println(e.getMessage());
            return null;
        }
    }
    
    
    
    // Code is based on this documentation:
    // https://docs.oracle.com/javase/8/docs/api/java/text/SimpleDateFormat.html
    // https://docs.oracle.com/javase/8/docs/api/javax/swing/JSpinner.DateEditor.html#DateEditor-javax.swing.JSpinner-java.lang.String-
    // https://docs.oracle.com/javase/8/docs/api/javax/swing/JSpinner.html
    public static final SimpleDateFormat DateFormatterYYYYMMDD = 
            new SimpleDateFormat("YYYY/MM/dd");
    
    // Code is from this documentation:
    // https://docs.oracle.com/javase/8/docs/api/javax/swing/InputVerifier.html
    public static final InputVerifier NUMBERS_ONLY_INPUT_VERIFIER = 
            new InputVerifier() {
                @Override
                public boolean verify(JComponent component) {
                    JTextField field = (JTextField) component;
                    try {
                        Integer.valueOf(field.getText());
                        return true;
                    } catch (NumberFormatException e) {
                        return false;
                    }
                };
            };

   
    
}
