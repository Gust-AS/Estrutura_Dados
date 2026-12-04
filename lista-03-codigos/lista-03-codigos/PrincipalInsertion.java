public class PrincipalInsertion{
    public static void main(String[] args){
        int tamanho = 10000;  // 1000, 10000 ou 100000
        int[] desordenado = Dados.lerArquivo("numeros_" + tamanho + "_desordenado.txt", tamanho);
        int[] crescente = Dados.lerArquivo("numeros_" + tamanho + "_crescente.txt", tamanho);
        int[] decrescente = Dados.lerArquivo("numeros_" + tamanho + "_decrescente.txt", tamanho);
        if(desordenado == null || crescente == null || decrescente == null){
            return;
        }
        System.out.println("Insertion Sort com " + tamanho + " números");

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
        Ordenacao.insertionSimples(v);
        fim = System.nanoTime();
        Dados.resultado("1. Simples", inicio, fim, v);

        v = Dados.copia(original);
        Ordenacao.zeraContadores();
        inicio = System.nanoTime();
        Ordenacao.insertionComParada(v);
        fim = System.nanoTime();
        Dados.resultado("2. Com parada", inicio, fim, v);

        v = Dados.copia(original);
        Ordenacao.zeraContadores();
        inicio = System.nanoTime();
        Ordenacao.insertionOtimizado(v);
        fim = System.nanoTime();
        Dados.resultado("3. Otimizado", inicio, fim, v);
    }

    public static void aquecimento(int[] original){
        for(int k = 0; k < 3; k++){
            int[] pequeno = new int[2000];
            for(int i = 0; i < pequeno.length; i++){
                pequeno[i] = original[i];
            }
            Ordenacao.insertionSimples(Dados.copia(pequeno));
            Ordenacao.insertionComParada(Dados.copia(pequeno));
            Ordenacao.insertionOtimizado(Dados.copia(pequeno));
        }
    }
}
