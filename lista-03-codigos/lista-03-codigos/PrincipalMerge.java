public class PrincipalMerge{
    public static void main(String[] args){
        int tamanho = 10000;  // 1000, 10000 ou 100000
        int[] desordenado = Dados.lerArquivo("numeros_" + tamanho + "_desordenado.txt", tamanho);
        int[] crescente = Dados.lerArquivo("numeros_" + tamanho + "_crescente.txt", tamanho);
        int[] decrescente = Dados.lerArquivo("numeros_" + tamanho + "_decrescente.txt", tamanho);
        if(desordenado == null || crescente == null || decrescente == null){
            return;
        }
        System.out.println("MergeSort com " + tamanho + " números");

        aquecimento(desordenado);
        executa("Vetor desordenado", desordenado);
        executa("Vetor em ordem crescente", crescente);
        executa("Vetor em ordem decrescente", decrescente);
    }

    public static void executa(String caso, int[] original){
        Dados.cabecalho(caso);
        int[] v;
        long inicio, fim;

        v = Dados.copia(original);
        Ordenacao.zeraContadores();
        inicio = System.nanoTime();
        Ordenacao.mergeSort(v, 0, v.length - 1);
        fim = System.nanoTime();
        Dados.resultado("Merge Sort", inicio, fim, v);
    }

    public static void aquecimento(int[] original){
        for(int k = 0; k < 3; k++){
            int[] pequeno = new int[2000];
            for(int i = 0; i < pequeno.length; i++){
                pequeno[i] = original[i];
            }
            Ordenacao.mergeSort(Dados.copia(pequeno), 0, pequeno.length - 1);
        }
    }
}
