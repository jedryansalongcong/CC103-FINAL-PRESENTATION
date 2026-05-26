
package presentation;

import javax.swing.JOptionPane;

public class Project {
    public static void main(String[] args) {
        
        
        JOptionPane.showMessageDialog(null, "There's a virus!", "Alert!", JOptionPane.WARNING_MESSAGE);
        JOptionPane.showMessageDialog(null, "Matter is anything that acupy space", "info", JOptionPane.INFORMATION_MESSAGE);
        JOptionPane.showMessageDialog(null, "grass field🌿🌿", "plain️", JOptionPane.PLAIN_MESSAGE);
        JOptionPane.showMessageDialog(null, "nice try, try again", "error", JOptionPane.ERROR_MESSAGE);
        JOptionPane.showMessageDialog(null, "If coding is your power, what are you without it?", "why?", JOptionPane.QUESTION_MESSAGE);
        JOptionPane.showConfirmDialog(null,"Are you happy?", "scam", JOptionPane.YES_NO_CANCEL_OPTION);
        String name = JOptionPane.showInputDialog("what is your name?: ");
    }
}
