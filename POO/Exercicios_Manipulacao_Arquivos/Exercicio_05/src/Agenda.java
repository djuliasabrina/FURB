import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Agenda {
	private Map<Integer, Contato> contatos;
	private File arquivo;

	public Agenda() throws NumberFormatException, FileNotFoundException, NumeroMenorIgualZeroException {
		arquivo = new File("contatos.txt");
		contatos = lerArquivoPopulaAgenda();
	}

	/*
	 * cadastrar, listar, buscar por código, alterar e excluir
	 * 
	 * Cada contato deve ter código único. OK
	 * 
	 * Na alteração, preserve o código e permita atualizar o nome ou o telefone. OK
	 * 
	 * Após alterar ou excluir um contato, regrave o arquivo com o cadastro
	 * atualizado.
	 * 
	 * Se o arquivo ainda não existir, inicie o programa com uma agenda vazia.
	 */

	public void cadastrarContato(Contato contato) throws FileNotFoundException {
		if (contatos.containsKey(contato.getCodigo())) {
			throw new IllegalArgumentException("Código de contato já existe.");
		}

		contatos.put(contato.getCodigo(), contato);

		// *** gravação do arquivo ***
		FileOutputStream fos = new FileOutputStream(arquivo, true); // mantem existente
		PrintWriter pw = new PrintWriter(fos);
		pw.println(contato.getCodigo() + ";" + contato.getNome() + ";" + contato.getTelefone());
		pw.close();
	}

	private void reescreverArquivo() throws FileNotFoundException {
		FileOutputStream fos = new FileOutputStream(arquivo); // sobescreve
		PrintWriter pw = new PrintWriter(fos);
		for (Contato contato: contatos.values()) {
			pw.println(contato.getCodigo() + ";" + contato.getNome() + ";" + contato.getTelefone());
		}
		pw.close();
	}
	
	public void alterarContato(int codigoExistente, Contato novoContato) throws FileNotFoundException {
		if (!contatos.containsKey(codigoExistente)) {
			throw new IllegalArgumentException("Este contato não existe.");
		}
		contatos.get(codigoExistente).setNome(novoContato.getNome());
		contatos.get(codigoExistente).setTelefone(novoContato.getTelefone());
		
		reescreverArquivo();
	}

	public Contato excluirContato(int codigoContato) throws FileNotFoundException {
		Contato c = contatos.get(codigoContato);
		if (c != null) {
			contatos.remove(codigoContato);
		}
		reescreverArquivo();
		return c;
	}

	public String listar() {
		String info = "";
		for (Contato c : contatos.values()) {
			info += "Código: " + c.getCodigo() + " - Nome: " + c.getNome() + " (" + c.getTelefone() + ")\n";
		}
		return info;
	}

	public Contato buscar(int codigo) {
		return contatos.get(codigo);
	}

	public Map<Integer, Contato> lerArquivoPopulaAgenda() throws NumberFormatException, 
									NumeroMenorIgualZeroException {
		Map<Integer, Contato> contatos = null;
		try {
			contatos = new HashMap<>();
			Scanner leitor = new Scanner(arquivo);
			while (leitor.hasNext()) {
				String linha = leitor.nextLine(); // codigo;nome;telefone
				String[] partes = linha.split(";");
				Contato c = new Contato(Integer.parseInt(partes[0]), partes[1], partes[2]);
				contatos.put(c.getCodigo(), c);
			}
			//leitor.close();
		} catch (FileNotFoundException e) {
		}
		return contatos;
	}
}
