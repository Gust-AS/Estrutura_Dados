public class PrincipalBucket{
    public static void main(String[] args){
        int tamanho = 10000;  // 1000, 10000 ou 100000
        int[] desordenado = Dados.lerArquivo("numeros_" + tamanho + "_desordenado.txt", tamanho);
        int[] crescente = Dados.lerArquivo("numeros_" + tamanho + "_crescente.txt", tamanho);
        int[] decrescente = Dados.lerArquivo("numeros_" + tamanho + "_decrescente.txt", tamanho);
        if(desordenado == null || crescente == null || decrescente == null){
            return;
        }
        System.out.println("Bucket Sort com " + tamanho + " números");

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
        Ordenacao.bucketSort(v, 10);
        fim = System.nanoTime();
        Dados.resultado("1. 10 baldes", inicio, fim, v);

        v = Dados.copia(original);
        Ordenacao.zeraContadores();
        inicio = System.nanoTime();
        Ordenacao.bucketSort(v, v.length);
        fim = System.nanoTime();
        Dados.resultado("2. n baldes", inicio, fim, v);
    }

    public static void aquecimento(int[] original){
        for(int k = 0; k < 3; k++){
            int[] pequeno = new int[2000];
            for(int i = 0; i < pequeno.length; i++){
                pequeno[i] = original[i];
            }
            Ordenacao.bucketSort(Dados.copia(pequeno), 10);
            Ordenacao.bucketSort(Dados.copia(pequeno), pequeno.length);
        }
    }
}
