

import javax.swing.JOptionPane;

public class Main {

    public static void main(String[] args) {
        String frase = JOptionPane.showInputDialog("Digite uma frase: ");
        int vezes = Integer.parseInt(JOptionPane.showInputDialog("Digite a quantidade de vezes que deseja repetir a frase: "));
        for (int i = 1; i <= vezes; i++){
            JOptionPane.showMessageDialog(null,"A frase abaixo: \n" + frase + "\n\nSerá repetida " + vezes + " vezes. \n Essa é a vez: "+ i);
        }
    }
}
