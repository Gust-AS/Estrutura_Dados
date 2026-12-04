import java.util.ArrayList;
import java.util.List;

public class Ordenacao{
    public static long comparacoes = 0;
    public static long atribuicoes = 0;

    public static void zeraContadores(){
        comparacoes = 0;
        atribuicoes = 0;
    }

    public static boolean ehMaior(int a, int b){
        comparacoes++;
        return a > b;
    }

    public static boolean ehMenor(int a, int b){
        comparacoes++;
        return a < b;
    }

    public static boolean ehMenorOuIgual(int a, int b){
        comparacoes++;
        return a <= b;
    }

    public static void troca(int[] vetor, int x, int y){
        int aux = vetor[x];
        vetor[x] = vetor[y];
        vetor[y] = aux;
        atribuicoes += 3;
    }

    // Bubble Sort, versão 1: simples
    public static void bubbleSimples(int[] vetor){
        int n = vetor.length;
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n - 1; j++){
                if(ehMaior(vetor[j], vetor[j + 1])){
                    troca(vetor, j, j + 1);
                }
            }
        }
    }

    // Bubble Sort, versão 2: cada passada termina antes da parte já ordenada
    public static void bubbleComFim(int[] vetor){
        int n = vetor.length;
        for(int fim = n; fim > 1; fim--){
            for(int j = 0; j < fim - 1; j++){
                if(ehMaior(vetor[j], vetor[j + 1])){
                    troca(vetor, j, j + 1);
                }
            }
        }
    }

    // Bubble Sort, versão 3: para quando uma passada não troca nada
    public static void bubbleOtimizado(int[] vetor){
        int i, continua, fim = vetor.length;
        do{
            continua = 0;
            for(i = 0; i < fim - 1; i++){
                if(ehMaior(vetor[i], vetor[i + 1])){
                    troca(vetor, i, i + 1);
                    continua = i;
                }
            }
            fim--;
        }while(continua != 0);
    }

    // Insertion Sort, versão 1: simples
    public static void insertionSimples(int[] vetor){
        for(int i = 1; i < vetor.length; i++){
            for(int j = i; j > 0; j--){
                if(ehMenor(vetor[j], vetor[j - 1])){
                    troca(vetor, j, j - 1);
                }
            }
        }
    }

    // Insertion Sort, versão 2: para quando o elemento chega ao seu lugar
    public static void insertionComParada(int[] vetor){
        for(int i = 1; i < vetor.length; i++){
            for(int j = i; (j > 0) && ehMenor(vetor[j], vetor[j - 1]); j--){
                troca(vetor, j, j - 1);
            }
        }
    }

    // Insertion Sort, versão 3: desloca os maiores e grava o elemento uma vez
    public static void insertionOtimizado(int[] vetor){
        int aux, i, j;
        for(i = 1; i < vetor.length; i++){
            aux = vetor[i];
            atribuicoes++;
            for(j = i; (j > 0) && ehMenor(aux, vetor[j - 1]); j--){
                vetor[j] = vetor[j - 1];
                atribuicoes++;
            }
            vetor[j] = aux;
            atribuicoes++;
        }
    }

    // Selection Sort, versão 1: simples
    public static void selectionSimples(int[] vetor){
        int n = vetor.length;
        for(int i = 0; i < n; i++){
            for(int j = i + 1; j < n; j++){
                if(ehMenor(vetor[j], vetor[i])){
                    troca(vetor, i, j);
                }
            }
        }
    }

    // Selection Sort, versão 2: guarda a posição do menor e troca uma vez
    public static void selectionOtimizado(int[] vetor){
        int i, j, menor, n = vetor.length;
        for(i = 0; i < n - 1; i++){
            menor = i;
            for(j = i + 1; j < n; j++){
                if(ehMenor(vetor[j], vetor[menor])){
                    menor = j;
                }
            }
            if(i != menor){
                troca(vetor, i, menor);
            }
        }
    }

    // Inserção binária: a posição de aux é achada por busca binária
    public static void insercaoBinaria(int[] vetor){
        int aux, ini, fim, meio, i, j;
        for(i = 1; i < vetor.length; i++){
            aux = vetor[i];
            atribuicoes++;
            ini = 0;
            fim = i - 1;
            while(ini <= fim){
                meio = (ini + fim) / 2;
                if(ehMenor(aux, vetor[meio])){
                    fim = meio - 1;
                }else{
                    ini = meio + 1;
                }
            }
            for(j = i; j > ini; j--){
                vetor[j] = vetor[j - 1];
                atribuicoes++;
            }
            vetor[ini] = aux;
            atribuicoes++;
        }
    }

    // MergeSort: divide ao meio, ordena as metades e combina
    public static void mergeSort(int[] vetor, int inicio, int fim){
        int meio;
        if(inicio < fim){
            meio = (inicio + fim) / 2;
            mergeSort(vetor, inicio, meio);
            mergeSort(vetor, meio + 1, fim);
            merge(vetor, inicio, meio, fim);
        }
    }

    public static void merge(int[] vetor, int inicio, int meio, int fim){
        int p1, p2, tamanho, i, j, k;
        boolean fim1 = false, fim2 = false;
        tamanho = fim - inicio + 1;
        p1 = inicio;
        p2 = meio + 1;
        int[] temp = new int[tamanho];
        for(i = 0; i < tamanho; i++){
            if(!fim1 && !fim2){
                if(ehMenorOuIgual(vetor[p1], vetor[p2])){
                    temp[i] = vetor[p1++];
                }else{
                    temp[i] = vetor[p2++];
                }
                if(p1 > meio){
                    fim1 = true;
                }
                if(p2 > fim){
                    fim2 = true;
                }
            }else{
                if(!fim1){
                    temp[i] = vetor[p1++];
                }else{
                    temp[i] = vetor[p2++];
                }
            }
            atribuicoes++;
        }
        for(j = 0, k = inicio; j < tamanho; j++, k++){
            vetor[k] = temp[j];
            atribuicoes++;
        }
    }

    // QuickSort, versão 1: o pivô é o primeiro elemento da partição
    public static void quickSort(int[] vetor, int inicio, int fim){
        int pivo;
        if(fim > inicio){
            pivo = particiona(vetor, inicio, fim);
            quickSort(vetor, inicio, pivo - 1);
            quickSort(vetor, pivo + 1, fim);
        }
    }

    public static int particiona(int[] vetor, int inicio, int fim){
        int esq, dir, pivo;
        esq = inicio;
        dir = fim;
        pivo = vetor[inicio];
        atribuicoes++;
        while(esq < dir){
            while(esq <= fim && ehMenorOuIgual(vetor[esq], pivo)){
                esq++;
            }
            while(dir >= 0 && ehMaior(vetor[dir], pivo)){
                dir--;
            }
            if(esq < dir){
                troca(vetor, esq, dir);
            }
        }
        vetor[inicio] = vetor[dir];
        vetor[dir] = pivo;
        atribuicoes += 2;
        return dir;
    }

    // QuickSort, versão 2: o pivô é a mediana de três elementos
    public static void quickSortMediana(int[] vetor, int inicio, int fim){
        int pivo;
        if(fim > inicio){
            medianaDeTres(vetor, inicio, fim);
            pivo = particiona(vetor, inicio, fim);
            quickSortMediana(vetor, inicio, pivo - 1);
            quickSortMediana(vetor, pivo + 1, fim);
        }
    }

    public static void medianaDeTres(int[] vetor, int inicio, int fim){
        int meio = (inicio + fim) / 2;
        if(ehMenor(vetor[meio], vetor[inicio])){
            troca(vetor, meio, inicio);
        }
        if(ehMenor(vetor[fim], vetor[inicio])){
            troca(vetor, fim, inicio);
        }
        if(ehMenor(vetor[fim], vetor[meio])){
            troca(vetor, fim, meio);
        }
        if(meio != inicio){
            troca(vetor, inicio, meio);
        }
    }

    // HeapSort: ordenação por seleção com um heap máximo
    public static void heapSort(int[] vetor){
        int n = vetor.length;
        for(int i = n / 2 - 1; i >= 0; i--){
            desce(vetor, i, n);
        }
        for(int fim = n - 1; fim > 0; fim--){
            troca(vetor, 0, fim);
            desce(vetor, 0, fim);
        }
    }

    public static void desce(int[] vetor, int pai, int n){
        int maior = pai;
        int esq = 2 * pai + 1, dir = 2 * pai + 2;
        if(esq < n && ehMaior(vetor[esq], vetor[maior])){
            maior = esq;
        }
        if(dir < n && ehMaior(vetor[dir], vetor[maior])){
            maior = dir;
        }
        if(maior != pai){
            troca(vetor, pai, maior);
            desce(vetor, maior, n);
        }
    }

    // Bucket Sort: distribui por faixa de valores, ordena cada balde e concatena
    public static void bucketSort(int[] vetor, int qtdBaldes){
        int maior = vetor[0];
        for(int v : vetor){
            if(ehMaior(v, maior)){
                maior = v;
            }
        }
        int largura = maior / qtdBaldes + 1;
        List<List<Integer>> baldes = new ArrayList<>();
        for(int b = 0; b < qtdBaldes; b++){
            baldes.add(new ArrayList<>());
        }
        for(int v : vetor){
            baldes.get(v / largura).add(v);
            atribuicoes++;
        }
        int k = 0;
        for(List<Integer> balde : baldes){
            insercaoNoBalde(balde);
            for(int v : balde){
                vetor[k++] = v;
                atribuicoes++;
            }
        }
    }

    public static void insercaoNoBalde(List<Integer> balde){
        int aux, i, j;
        for(i = 1; i < balde.size(); i++){
            aux = balde.get(i);
            atribuicoes++;
            for(j = i; (j > 0) && ehMenor(aux, balde.get(j - 1)); j--){
                balde.set(j, balde.get(j - 1));
                atribuicoes++;
            }
            balde.set(j, aux);
            atribuicoes++;
        }
    }
}
