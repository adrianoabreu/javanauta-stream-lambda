import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

interface OperacaoMatematica {
    int calcular(int a, int b);
}

interface ManipuladorDeString {
    String manipular(String str);
}
public class Main {
    public static void main(String[] args) {

        OperacaoMatematica soma = new OperacaoMatematica() {
            @Override
            public int calcular(int a, int b){
                return a + b;
            }
        };

        System.out.println("Soma sem função lambda " + soma.calcular(5,3));

//Sintaxe geral da expressão lambda
// (parametros) -> expressao
// (parametros) -> {bloco de codigo}
        OperacaoMatematica somaFL = (a,b) -> a + b;
        System.out.println("Soma com função lambda " + somaFL.calcular(5,3));

        OperacaoMatematica multiplicacao = (a,b) -> a * b;
        System.out.println("Multiplicação com função lambda " + multiplicacao.calcular(5,3));

//Manipulação de String

        ManipuladorDeString maiuscula = new ManipuladorDeString() {
            @Override
            public String manipular(String str) {
                return str.toUpperCase(Locale.ROOT);
            }
        };
        System.out.println("Manipulação de String sem lambda " + maiuscula.manipular("Javanauta"));

        ManipuladorDeString maiusculaFL = str -> str.toUpperCase(Locale.ROOT);
        System.out.println("Manipulação de String com lambda " + maiusculaFL.manipular("Javanauta"));

        //Usando filter
        List<String> palavras = Arrays.asList("java", "lambda", "javanautas", "spring");

        List<String> palavrasFiltradas = new ArrayList<>();
        for(String palavra: palavras) {
            if(palavra.length() > 5) {
                palavrasFiltradas.add(palavra);
            }
        }

        System.out.println("Palavras com mais de 5 letras sem função lambda: " + palavrasFiltradas);

        List<String> palavrasFiltrasFL = palavras.stream().filter(palavra -> palavra.length() > 5).toList();

        System.out.println("Palavras com mais de 5 letras com função lambda: " + palavrasFiltrasFL);

        //filtros com objetos

        List<Pessoa> pessoas = Arrays.asList(
                new Pessoa("Alice", 25),
                new Pessoa("Bob", 30),
                new Pessoa("Charlie", 22)
        );

        List<String> nomes = pessoas.stream().map(pessoa -> pessoa.getNome()).toList();
        List<Integer> idades = pessoas.stream().map(Pessoa::getIdade).toList();

        System.out.println("Lista de nomes: " + nomes + " e lista de idades: " + idades);
    }
}