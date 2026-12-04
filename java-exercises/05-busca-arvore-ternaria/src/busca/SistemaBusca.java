package busca;

import java.io.File;
import java.io.FileNotFoundException;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;
import java.util.Stack;

/**
 * Motor de busca sobre arquivos de texto com consultas booleanas.
 *
 * <ol>
 *   <li>Indexa todas as palavras dos arquivos {@code .txt} de uma pasta em uma {@link ArvoreTernaria}.</li>
 *   <li>Converte a consulta da notação infixa para pós-fixa (algoritmo Shunting Yard),
 *       respeitando a precedência {@code NAO} &gt; {@code E} &gt; {@code OU} e parênteses.</li>
 *   <li>Avalia a expressão pós-fixa com uma pilha de conjuntos de documentos.</li>
 * </ol>
 *
 * Os operadores devem ser escritos em maiúsculas: {@code E}, {@code OU}, {@code NAO}.
 */
public class SistemaBusca {
    private ArvoreTernaria indice;
    private Set<String> todosDocumentos;

    public SistemaBusca() {
        this.indice = new ArvoreTernaria();
        this.todosDocumentos = new HashSet<>();
    }

    /** Normaliza uma palavra: remove acentos e pontuação e converte para minúsculas. */
    public static String normalizar(String palavra) {
        String semAcento = Normalizer.normalize(palavra, Normalizer.Form.NFD)
                .replaceAll("[\\p{InCombiningDiacriticalMarks}]", "");
        return semAcento.toLowerCase().replaceAll("[^a-z0-9]", "");
    }

    public void indexarDiretorio(String caminhoDiretorio) {
        System.out.println("Construindo índice...");
        File diretorio = new File(caminhoDiretorio);
        File[] arquivos = diretorio.listFiles((dir, name) -> name.endsWith(".txt"));

        if (arquivos == null || arquivos.length == 0) {
            System.out.println("Nenhum arquivo .txt encontrado no diretório.");
            return;
        }

        for (File arquivo : arquivos) {
            String nomeArquivo = arquivo.getName();
            todosDocumentos.add(nomeArquivo);

            try (Scanner scanner = new Scanner(arquivo, "UTF-8")) {
                while (scanner.hasNext()) {
                    String palavraNormalizada = normalizar(scanner.next());
                    if (!palavraNormalizada.isEmpty()) {
                        indice.inserir(palavraNormalizada, nomeArquivo);
                    }
                }
            } catch (FileNotFoundException e) {
                System.out.println("Erro ao ler o arquivo: " + nomeArquivo);
            }
        }
        System.out.println("Índice construído com sucesso.\n");
    }

    /** Precedência dos operadores: NAO (3), E (2), OU (1). */
    private int precedencia(String operador) {
        switch (operador) {
            case "NAO": return 3;
            case "E": return 2;
            case "OU": return 1;
            default: return 0;
        }
    }

    private boolean isOperador(String token) {
        return token.equals("E") || token.equals("OU") || token.equals("NAO");
    }

    /** Avalia uma consulta booleana e devolve o conjunto de documentos que a satisfazem. */
    public Set<String> avaliarConsulta(String consulta) {
        consulta = consulta.replace("(", " ( ").replace(")", " ) ");
        String[] tokens = consulta.trim().split("\\s+");

        List<String> posfixa = new ArrayList<>();
        Stack<String> operadores = new Stack<>();

        // infixa -> pós-fixa (Shunting Yard)
        for (String token : tokens) {
            if (token.isEmpty()) continue;

            if (token.equals("(")) {
                operadores.push(token);
            } else if (token.equals(")")) {
                while (!operadores.isEmpty() && !operadores.peek().equals("(")) {
                    posfixa.add(operadores.pop());
                }
                if (!operadores.isEmpty()) operadores.pop();
            } else if (isOperador(token)) {
                while (!operadores.isEmpty() && precedencia(operadores.peek()) >= precedencia(token)) {
                    posfixa.add(operadores.pop());
                }
                operadores.push(token);
            } else {
                posfixa.add(token);
            }
        }
        while (!operadores.isEmpty()) {
            posfixa.add(operadores.pop());
        }

        // avaliação da expressão pós-fixa usando conjuntos
        Stack<Set<String>> pilhaExecucao = new Stack<>();
        for (String token : posfixa) {
            if (token.equals("NAO")) {
                if (pilhaExecucao.isEmpty()) continue;
                Set<String> operando = pilhaExecucao.pop();
                Set<String> resultado = new HashSet<>(todosDocumentos);
                resultado.removeAll(operando);
                pilhaExecucao.push(resultado);
            } else if (token.equals("E")) {
                if (pilhaExecucao.size() < 2) continue;
                Set<String> b = pilhaExecucao.pop();
                Set<String> a = pilhaExecucao.pop();
                Set<String> resultado = new HashSet<>(a);
                resultado.retainAll(b);
                pilhaExecucao.push(resultado);
            } else if (token.equals("OU")) {
                if (pilhaExecucao.size() < 2) continue;
                Set<String> b = pilhaExecucao.pop();
                Set<String> a = pilhaExecucao.pop();
                Set<String> resultado = new HashSet<>(a);
                resultado.addAll(b);
                pilhaExecucao.push(resultado);
            } else {
                String palavraNorm = normalizar(token);
                pilhaExecucao.push(new HashSet<>(indice.buscar(palavraNorm)));
            }
        }

        return pilhaExecucao.isEmpty() ? new HashSet<>() : pilhaExecucao.pop();
    }

    /** Uso: {@code java busca.SistemaBusca [pasta-com-arquivos-txt]} (padrão: {@code documentos}). */
    public static void main(String[] args) {
        String pasta = args.length > 0 ? args[0] : "documentos";

        SistemaBusca sistema = new SistemaBusca();
        Scanner input = new Scanner(System.in);

        System.out.println("ÍNDICE INVERTIDO");
        sistema.indexarDiretorio(pasta);

        while (true) {
            System.out.println("Digite uma consulta (ou 'sair'):");
            System.out.print("> ");
            if (!input.hasNextLine()) break;
            String consulta = input.nextLine();

            if (consulta.equalsIgnoreCase("sair")) {
                System.out.println("Programa encerrado.");
                break;
            }

            Set<String> resultados = sistema.avaliarConsulta(consulta);

            if (resultados.isEmpty()) {
                System.out.println("Nenhum arquivo encontrado.");
            } else {
                System.out.println("Arquivos encontrados:");
                List<String> resultadosOrdenados = new ArrayList<>(resultados);
                Collections.sort(resultadosOrdenados);
                for (String doc : resultadosOrdenados) {
                    System.out.println(doc);
                }
            }
            System.out.println();
        }
        input.close();
    }
}
