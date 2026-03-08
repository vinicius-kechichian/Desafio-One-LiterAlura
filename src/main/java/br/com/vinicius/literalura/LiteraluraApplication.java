package br.com.vinicius.literalura;

import org.springframework.beans.factory.annotation.Autowired;
import br.com.vinicius.literalura.repository.AutorRepository;
import br.com.vinicius.literalura.repository.LivroRepository;
import br.com.vinicius.literalura.service.ConsumoApi;
import br.com.vinicius.literalura.service.ConverteDados;
import br.com.vinicius.literalura.record.DadosRespostas;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.Scanner;

@SpringBootApplication
public class LiteraluraApplication implements CommandLineRunner {

	@Autowired
	private AutorRepository autorRepository;

	@Autowired
	private LivroRepository livroRepository;

	private Scanner leitura = new Scanner(System.in);

	public static void main(String[] args) {
		SpringApplication.run(LiteraluraApplication.class, args);
	}

	@Override
	public void run(String... args) {
		exibirMenu();
	}

	private void exibirMenu() {

		ConsumoApi consumo = new ConsumoApi();
		ConverteDados conversor = new ConverteDados();

		int opcao = -1;

		while (opcao != 0) {

			System.out.println("""
                    
                    ===== LITERALURA =====
                    
					 1 - Buscar livro por autor
					 2 - Listar autores
					 3 - Listar autores vivos em determinado ano
					 0 - Sair
                    
                    Escolha uma opção:
                    """);

			opcao = leitura.nextInt();
			leitura.nextLine(); // limpa buffer

			switch (opcao) {

				case 1:
					System.out.println("Digite o nome do autor:");
					String nomeAutor = leitura.nextLine();

					String json = consumo.obterDados(nomeAutor);
					DadosRespostas resposta =
							conversor.obterDados(json, DadosRespostas.class);

					resposta.results().forEach(livro -> {
						System.out.println("Título: " + livro.titulo());
						System.out.println("Autor: " + livro.autores().get(0).nome());
						System.out.println("Downloads: " + livro.numeroDownloads());
						System.out.println("--------------------");
					});
					break;

				case 2:
					listarAutores();
					break;

				case 3:
					listarAutoresVivos();
					break;

				case 0:
					System.out.println("Encerrando aplicação...");
					break;

				default:
					System.out.println("Opção inválida!");
			}
		}
	}

	private void listarAutores() {
		var autores = autorRepository.findAll();

		if (autores.isEmpty()) {
			System.out.println("Nenhum autor cadastrado.");
		} else {
			autores.forEach(autor ->
					System.out.println(
							"\nAutor: " + autor.getNome() +
									"\nNascimento: " + autor.getAnoNascimento() +
									"\nFalecimento: " + autor.getAnoFalecimento()
					)
			);
		}
	}

	private void listarAutoresVivos() {

		System.out.println("Digite o ano:");

		if (!leitura.hasNextInt()) {
			System.out.println("Digite apenas números!");
			leitura.nextLine();
			return;
		}

		Integer ano = leitura.nextInt();
		leitura.nextLine();

		var autores = autorRepository
				.findByAnoNascimentoLessThanEqual(ano)
				.stream()
				.filter(autor ->
						autor.getAnoFalecimento() == null ||
								autor.getAnoFalecimento() >= ano
				)
				.toList();

		if (autores.isEmpty()) {
			System.out.println("Nenhum autor estava vivo nesse ano.");
		} else {
			autores.forEach(autor ->
					System.out.println(
							"\nAutor: " + autor.getNome() +
									"\nNascimento: " + autor.getAnoNascimento() +
									"\nFalecimento: " + autor.getAnoFalecimento()
					)
			);
		}
	}

	private void exibirEstatisticasPorIdioma() {

		System.out.println("""
            
            Escolha o idioma:
            1 - Português (pt)
            2 - Inglês (en)
            """);

		int escolha = leitura.nextInt();
		leitura.nextLine();

		String idioma = "";

		if (escolha == 1) {
			idioma = "pt";
		} else if (escolha == 2) {
			idioma = "en";
		} else {
			System.out.println("Opção inválida.");
			return;
		}

		long quantidade = livroRepository.countByIdioma(idioma);

		System.out.println("Quantidade de livros em " + idioma + ": " + quantidade);
	}

}