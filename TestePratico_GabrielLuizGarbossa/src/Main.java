import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.testepratico.model.Funcionario;

public class Main {
	// Variável para guardar os registros dos funcionários
	static List<Funcionario> funcionarios;
	static Map<String, List<Funcionario>> funcionariosAgrupados;
	
	// Insere um funcionário na lista/tabela
	private static void insereFuncionario(String nome, LocalDate dataNascimento, BigDecimal salario, String funcao) {
		Funcionario f = new Funcionario(nome, dataNascimento, salario, funcao);
		funcionarios.add(f);
		System.out.println("Inserindo funcionário " + f.getNome() 
				+ ", nascido(a) em " + f.getDataNascimento() 
				+ ", com salário de " + new DecimalFormat("'R$ ' 0.##").format(f.getSalario())
				+ ", na função de " + f.getFuncao());
	}
	
	// Insere todos os funcionários na lsita/tabela
	private static void insereFuncionarios() {
		insereFuncionario("Maria", LocalDate.of(2000, 10, 18), new BigDecimal(2009.44), "Operador");
		insereFuncionario("João", LocalDate.of(1990, 5, 12), new BigDecimal(2284.38), "Operador");
		insereFuncionario("Caio", LocalDate.of(1961, 5, 2), new BigDecimal(9836.14), "Coordenador");
		insereFuncionario("Miguel", LocalDate.of(1988, 10, 14), new BigDecimal(19119.88), "Diretor");
		insereFuncionario("Alice", LocalDate.of(1995, 1, 5), new BigDecimal(2234.68), "Recepcionista");
		insereFuncionario("Heitor", LocalDate.of(1999, 11, 19), new BigDecimal(1582.72), "Operador");
		insereFuncionario("Arthur", LocalDate.of(1993, 3, 31), new BigDecimal(4071.84), "Contador");
		insereFuncionario("Laura", LocalDate.of(1994, 7, 8), new BigDecimal(3017.45), "Gerente");
		insereFuncionario("Heloísa", LocalDate.of(2003, 5, 24), new BigDecimal(1606.85), "Eletricista");
		insereFuncionario("Helena", LocalDate.of(1996, 9, 2), new BigDecimal(2799.93), "Gerente");
	}

	// Remove um funcionário considerando seu nome como chave primária
	private static void removeFuncionario(String nome) {
		funcionarios.removeIf(f -> f.getNome().equals(nome));
		System.out.println("Funcionário " + nome + " removido!");	
	}
	
	// Imprime todos os funcionários
	private static void imprimeLista() {
		funcionarios.forEach(f -> System.out.println(f));
	}
	
	// Aplica aumento de X% aos salários de todos os funcionários
	private static void aumentaSalarioDeTodos(double porcentagem) {
		funcionarios.forEach(f -> {
			BigDecimal novoSalario = f.getSalario().multiply(new BigDecimal(1 + (porcentagem/100.0)));
			f.setSalario(novoSalario);
			System.out.println(f.getNome()  + " tem um novo salário de " + new DecimalFormat("'R$' #,###,##0.00").format(f.getSalario()));
		});
	}
	
	// Agrupa funcionários de acordo com a função
	private static void agrupaFuncionarios() {
		// Guarda os funcionários agrupados
		Map<String, List<Funcionario>> agrupados = new HashMap<>();
		
		funcionarios.forEach( f -> {
			String key = f.getFuncao();
			if (!agrupados.containsKey(f.getFuncao())) {
				// Caso o Map ainda não possua a chave encontrada
				// Adiciona também uma nova entrada no Map com o funcionário encontrado
				List<Funcionario> aux = new ArrayList<>();
				aux.add(f);
				agrupados.put(key, aux);
				System.out.println("Agrupando os funcionários com a função de " + key);
			} else {
				// Caso a função ja tenha sido encontrada, atualiza a lista de funcionários na chave da função encontrada
				List<Funcionario> aux = agrupados.get(key);
				aux.add(f);
				agrupados.put(key, aux);
			}
		});
		
		funcionariosAgrupados = agrupados;
	}
	
	// Imprime uma lista de funcionários
	private static String imprimeLista(List<Funcionario> lista) {
		String saida = "";
		for (Funcionario funcionario : lista) {
			saida += " -" + funcionario.getNome() + "\n";
		}
		return saida;
	}
	
	//Imprime os funcionários agrupados
	private static void imprimeMap() {
		for (Map.Entry<String, List<Funcionario>> grupo : funcionariosAgrupados.entrySet()) {
			System.out.println("*" + grupo.getKey() + ":\n" + imprimeLista(grupo.getValue()));
		}
	}

	//Imprime funcionários de aniversário no mês
	private static void imprimeAniversariantes(int... mes) {
		for (Funcionario funcionario : funcionarios) {
			for (int m : mes) {
				if (funcionario.getDataNascimento().getMonthValue() == m) {
					System.out.println(funcionario.getNome());
					break;
				}
			}
		}
	}
	
	// Imprime as informações do funcionário mais velho
	private static void imprimeMaisVelho() {
		Funcionario maisVelho = funcionarios.stream()
			.min(Comparator.comparing(Funcionario::getDataNascimento))
			.get();
		System.out.println("Nome: " + maisVelho.getNome() + "\tIdade: " 
			+ Period.between(maisVelho.getDataNascimento(), LocalDate.now()).getYears() + " anos");
	}
	
	// Imprime a lista de funcionários em ordem alfabética
	private static void imprimeListaOrdemAlfabetica() {
		funcionarios.stream()
			.sorted((f1, f2) -> f1.getNome().compareTo(f2.getNome()))
			.collect(Collectors.toList())
			.forEach(f -> System.out.println(f));
	}
	
	// Retorna a soma de todos os salários na lista
	private static void somaSalarios() {
		BigDecimal soma = funcionarios.stream()
			.map(f -> f.getSalario())
			.reduce(new BigDecimal(0), BigDecimal::add);
		
		System.out.println(new DecimalFormat("'R$ ' #,###,##0.00").format(soma));
	}
	
	// Imprime a quantidade de salários mínimos por funcionário
	private static void salariosMinimosPorFuncionario() {
		BigDecimal salarioMinimo = new BigDecimal(1212);
		
		funcionarios.forEach(f -> System.out.println(f.getNome() + " recebe " 
				+ f.getSalario().divide(salarioMinimo, 2, RoundingMode.HALF_UP) 
				+ " salários mínimos"));
	}
	
	public static void main(String[] args) {
		funcionarios = new ArrayList<>();
		//funcionariosAgrupados = new HashMap<>();
		// Requisito 1 - Inserir todos os funcionários, na mesma ordem e informações da tabela acima.
		System.out.println("~~~~~~~~1 - Inserindo todos os funcionários~~~~~~~~");
		insereFuncionarios();
		
		// Requisito 2 - Remover o funcionário “João” da lista.
		System.out.println("\n~~~~~~~~2 - Removendo João~~~~~~~~");
		removeFuncionario("João");
		
		// Requisito 3 - Imprimir todos os funcionários com todas suas informações, sendo que:
		//		• informação de data deve ser exibido no formato dd/mm/aaaa;
		//		• informação de valor numérico deve ser exibida no formatado com separador de milhar como ponto e decimal como vírgula.
		System.out.println("\n~~~~~~~~3 - Imprimindo todos os funcionários~~~~~~~~");
		imprimeLista();
		
		// Requisito 4 - Os funcionários receberam 10% de aumento de salário, atualizar a lista de funcionários com novo valor.
		System.out.println("\n~~~~~~~~4 - Aplicando aumento de salário aos funcionários~~~~~~~~");
		aumentaSalarioDeTodos(10);
		
		// Requisito 5 - Agrupar os funcionários por função em um MAP, sendo a chave a “função” e o valor a “lista de funcionários”.
		System.out.println("\n~~~~~~~~5 - Agrupando funcionários de acordo com a função~~~~~~~~");
		agrupaFuncionarios();
		
		// Requisito 6 - Imprimir os funcionários, agrupados por função.
		System.out.println("\n~~~~~~~~6 - Imprimindo os funcionários agrupados~~~~~~~~");
		imprimeMap();
		
		// Requisito 8 (Parece que vocês pularam o 7) - Imprimir os funcionários que fazem aniversário no mês 10 e 12.
		System.out.println("\n~~~~~~~~8 - Imprimindo funcionários nascidos em Outubro/Dezembro~~~~~~~~");
		imprimeAniversariantes(10,12);
		
		// Requisito 9 - Imprimir o funcionário com a maior idade, exibir os atributos: nome e idade.
		System.out.println("\n~~~~~~~~9 - Imprimindo o nome e idade do funcionário mais velho~~~~~~~~");
		imprimeMaisVelho();
		
		// Requisito 10 -  Imprimir a lista de funcionários por ordem alfabética.
		System.out.println("\n~~~~~~~~10 - Imprimindo funcionários por ordem alfabética~~~~~~~~");
		imprimeListaOrdemAlfabetica();
		
		// Requisito 11 - Imprimir o total dos salários dos funcionários.
		System.out.println("\n~~~~~~~~11 - Salário total dos funcionários~~~~~~~~");
		somaSalarios();
		
		// Requisito 12 - Imprimir quantos salários mínimos ganha cada funcionário, considerando que o salário mínimo é R$1212.00.
		System.out.println("\n~~~~~~~~12 - Salários mínimos por funcionário~~~~~~~~");
		salariosMinimosPorFuncionario();
	}

}
