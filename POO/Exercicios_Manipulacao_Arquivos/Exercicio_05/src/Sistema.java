import java.io.FileNotFoundException;

public class Sistema {

	public static void main(String[] args) {
		new Sistema();
	}

	public Sistema() {
		try {
			Agenda agenda = new Agenda();
			Contato c1 = new Contato(10, "Luciana", "2222");
			Contato c2 = new Contato(11, "Maria", "33333");

			agenda.cadastrarContato(c1);
			agenda.cadastrarContato(c2);
			
			System.out.println(agenda.listar());
			
			agenda.alterarContato(4, new Contato(4, "Augusto", "1111"));
		} catch (FileNotFoundException | NumeroMenorIgualZeroException e) {
			System.out.println(e.getMessage());
	
		}
	}
}
