// 6. Fazer, em Java, uma aplicação que resolva a soma de dois números naturais, sem a utilização de uma
//operação de soma (seja uma função aritmética ou oriunda que qualquer classe ou biblioteca), mas
//utilizando, apenas uma função recursiva de soma de 2 números.

package view;

import javax.swing.JOptionPane;
import controller.RecursividadeL106Controller;

public class RecursividadeL106View {

	public static void main(String[] args) {
		
		RecursividadeL106Controller m = new RecursividadeL106Controller();
		
		int a = Integer.parseInt(JOptionPane.showInputDialog("Digite o primeiro valor: "));
		while (a < 0) {
			Mensagem();
			a = Integer.parseInt(JOptionPane.showInputDialog("Digite o primeiro valor: "));
		}
		int b = Integer.parseInt(JOptionPane.showInputDialog("Digite o segundo valor: "));
		while (b < 0) {
			Mensagem();
			b = Integer.parseInt(JOptionPane.showInputDialog("Digite o segundo valor: "));
		}
		JOptionPane.showMessageDialog(null, "A soma de " +a+ " e " +b+ " resulta em " +m.Soma(a, b));
		
	}
	
	public static void Mensagem() {
		JOptionPane.showMessageDialog(null, "Valor deve ser positivo!");
	}

}
