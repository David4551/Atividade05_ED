public class ListaSimplesmenteLigada {
    No inicio;

    // Método que conta a quantidade de nós
    public int contarNos() {
        int count = 0;
        No atual = inicio;
        while (atual != null) {
            count++;
            atual = atual.proximo;
        }
        return count;
    }

    // Inserir entre o primeiro e o último nó
    public void inserirNoMeio(int valor) {
        if (inicio == null || inicio.proximo == null) {
            System.out.println("Lista muito curta para inserir entre nós.");
            return;
        }
        // Cria o novo nó e coloca logo após o primeiro
        No novoNo = new No(valor);
        novoNo.proximo = inicio.proximo;
        inicio.proximo = novoNo;
    }
}