public class ListaCircular {
    No inicio;

    // Exibir todos os valores da lista circular
    public void exibirCircular() {
        if (inicio == null) return;

        No atual = inicio;
        do {
            System.out.print(atual.valor + " -> ");
            atual = atual.proximo;
        } while (atual != inicio); // Para quando volta ao início
        System.out.println("(Início)");
    }

    // Método para fechar o círculo manualmente
    public void fecharCirculo(No ultimo) {
        if (ultimo != null) {
            ultimo.proximo = inicio;
        }
    }
}