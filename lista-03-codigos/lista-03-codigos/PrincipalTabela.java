public class PrincipalTabela{
    public static void main(String[] args){
        String[] organizacoes = {"crescente", "desordenado", "decrescente"};
        int[] tamanhos = {1000, 10000, 100000};
        String[] algoritmos = {"Bubble Sort", "Insertion Sort", "Selection Sort", "Inserção binária",
                               "MergeSort", "QuickSort", "HeapSort", "Bucket Sort"};
        aquecimento();
        for(int a = 0; a < algoritmos.length; a++){
            System.out.println();
            System.out.println(algoritmos[a]);
            System.out.printf("%-8s %-12s %10s %16s %16s%n",
                "Tamanho", "Organização", "Tempo (s)", "Comparações", "Atribuições");
            for(int tamanho : tamanhos){
                for(String org : organizacoes){
                    int[] v = Dados.lerArquivo("numeros_" + tamanho + "_" + org + ".txt", tamanho);
                    if(v == null){
                        return;
                    }
                    Ordenacao.zeraContadores();
                    long inicio = System.nanoTime();
                    ordena(a, v);
                    long fim = System.nanoTime();
                    System.out.printf("%-8d %-12s %10.3f %,16d %,16d%s%n", tamanho, org,
                        (fim - inicio) / 1_000_000_000.0, Ordenacao.comparacoes,
                        Ordenacao.atribuicoes, Dados.estaOrdenado(v) ? "" : "  NÃO ORDENOU");
                }
            }
        }
    }

    public static void ordena(int a, int[] v){
        switch(a){
            case 0: Ordenacao.bubbleOtimizado(v); break;
            case 1: Ordenacao.insertionOtimizado(v); break;
            case 2: Ordenacao.selectionOtimizado(v); break;
            case 3: Ordenacao.insercaoBinaria(v); break;
            case 4: Ordenacao.mergeSort(v, 0, v.length - 1); break;
            case 5: Ordenacao.quickSortMediana(v, 0, v.length - 1); break;
            case 6: Ordenacao.heapSort(v); break;
            case 7: Ordenacao.bucketSort(v, v.length); break;
        }
    }

    public static void aquecimento(){
        int[] pequeno = Dados.lerArquivo("numeros_1000_desordenado.txt", 1000);
        for(int k = 0; k < 3; k++){
            for(int a = 0; a < 8; a++){
                ordena(a, Dados.copia(pequeno));
            }
        }
    }
}
