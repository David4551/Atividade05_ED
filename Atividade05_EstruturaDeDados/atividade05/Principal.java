public class Principal {
    public static void main(String[] args) {
        
        // --- TESTE ARRAY DE OBJETOS ---
        Pet[] pets = {
            new Pet("Zeca", 5, "Cão"),
            new Pet("Amora", 3, "Gato"),
            new Pet("Bidu", 2, "Cão")
        };

        GerenciadorPets.ordenarPorNome(pets);
        System.out.println("Pets Ordenados por Nome:");
        for(Pet p : pets) p.imprimir();

        
        Pet busca = GerenciadorPets.buscaBinaria(pets, 0, pets.length - 1, 2);
        System.out.println("\nBusca ID 2: " + (busca != null ? busca.nome : "Não encontrado"));

        System.out.println("\n" + "-".repeat(30) + "\n");

        // --- TESTE LISTAS ---
        ListaSimplesmenteLigada listaLigada = new ListaSimplesmenteLigada();
        listaLigada.inicio = new No(10);
        listaLigada.inicio.proximo = new No(30);
        
        listaLigada.inserirNoMeio(20);
        System.out.println("Quantidade de nós: " + listaLigada.contarNos());

        // Transformando em circular para o exercício 2c
        ListaCircular circular = new ListaCircular();
        circular.inicio = listaLigada.inicio;
        circular.fecharCirculo(listaLigada.inicio.proximo.proximo); 
        
        System.out.print("Lista Circular: ");
        circular.exibirCircular();
    }
}