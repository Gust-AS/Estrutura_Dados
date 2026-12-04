import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Dados{
    public static int[] lerArquivo(String nomeArquivo, int quantidade){
        int[] vetor = new int[quantidade];
        int lidos = 0;
        try(BufferedReader leitor = new BufferedReader(new FileReader(nomeArquivo))){
            String linha;
            while((linha = leitor.readLine()) != null && lidos < quantidade){
                String[] partes = linha.split("[,\\s]+");
                for(int k = 0; k < partes.length && lidos < quantidade; k++){
                    if(!partes[k].isEmpty()){
                        vetor[lidos] = Integer.parseInt(partes[k]);
                        lidos++;
                    }
                }
            }
        }catch(IOException e){
            System.out.println("Erro ao ler o arquivo " + nomeArquivo);
            return null;
        }
        if(lidos < quantidade){
            System.out.println("O arquivo tem apenas " + lidos + " números.");
            return null;
        }
        return vetor;
    }

    public static int[] copia(int[] vetor){
        int[] novo = new int[vetor.length];
        for(int i = 0; i < vetor.length; i++){
            novo[i] = vetor[i];
        }
        return novo;
    }

    public static int[] invertido(int[] vetor){
        int[] novo = new int[vetor.length];
        for(int i = 0; i < vetor.length; i++){
            novo[i] = vetor[vetor.length - 1 - i];
        }
        return novo;
    }

    public static boolean estaOrdenado(int[] vetor){
        for(int i = 0; i < vetor.length - 1; i++){
            if(vetor[i] > vetor[i + 1]){
                return false;
            }
        }
        return true;
    }

    public static void cabecalho(String titulo){
        System.out.println();
        System.out.println(titulo);
        System.out.printf("%-14s %9s %15s %15s %8s%n",
            "Versão", "Tempo (s)", "Comparações", "Atribuições", "Ordenou");
    }

    public static void resultado(String versao, long inicio, long fim, int[] vetor){
        double segundos = (fim - inicio) / 1_000_000_000.0;
        System.out.printf("%-14s %9.3f %,15d %,15d %8s%n", versao, segundos,
            Ordenacao.comparacoes, Ordenacao.atribuicoes,
            estaOrdenado(vetor) ? "sim" : "NÃO");
    }
}
