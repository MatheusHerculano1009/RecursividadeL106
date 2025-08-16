package controller;

public class RecursividadeL106Controller {

	public int Soma(int a, int b) {
		if (a == 0) { // Foi definida assim porque uma vez que a primeira variável atingisse 
			          // o valor 0, a segunda já teria sido incrementada devidamente,
			          // retornado a soma dos dois valores.
			return b;
		}
		else {
			return Soma(a - 1, b + 1);
			          // A cada recursão, o valor da primeira variável seria decrementado em
			          // 1 unidade e adicionado ao valor da segunda variável, sem realizar 
			          // uma soma direta entre os valores.
		}
		
	}
	
}
