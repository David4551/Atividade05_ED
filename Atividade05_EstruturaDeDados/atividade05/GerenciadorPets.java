public class GerenciadorPets {

    // Método que ordena por nome (Bubble Sort)
    public static void ordenarPorNome(Pet[] vetor) {
        for (int i = 0; i < vetor.length - 1; i++) {
            for (int j = 0; j < vetor.length - 1 - i; j++) {
                if (vetor[j].nome.compareToIgnoreCase(vetor[j + 1].nome) > 0) {
                    Pet aux = vetor[j];
                    vetor[j] = vetor[j + 1];
                    vetor[j + 1] = aux;
                }
            }
        }
    }

    // Método de busca binária recursiva por ID
    public static Pet buscaBinaria(Pet[] vetor, int inicio, int fim, int alvo) {
        if (inicio > fim) return null;

        int meio = (inicio + fim) / 2;

        if (vetor[meio].id == alvo) return vetor[meio];

        if (alvo < vetor[meio].id) {
            return buscaBinaria(vetor, inicio, meio - 1, alvo);
        } else {
            return buscaBinaria(vetor, meio + 1, fim, alvo);
        }
    }
}