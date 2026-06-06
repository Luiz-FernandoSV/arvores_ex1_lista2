package arvore_ex1_lista2;

import br.edu.fateczl.arvore.inteiro.ArvoreInt.ArvoreInt;

public class Principal {
	public static void main(String[] args) {
		ArvoreInt arvore = new ArvoreInt();

		int[] vetor = { 30, 15, 10, 20, 60, 40, 80 };

		for (int i : vetor) {
			arvore.insert(i);
		}

		try {
			System.out.println("Atravessamento em infixa (em ordem): ");
			arvore.infixSearch();
		} catch (Exception e) {
			System.err.println(e.getMessage());
		}
	}
}
