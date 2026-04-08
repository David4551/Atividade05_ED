public class Pet {
    private static int contador = 1; 
    int id;
    String nome;
    int idade;
    String especie;

    public Pet(String nome, int idade, String especie) {
        this.id = contador++; 
        this.nome = nome;
        this.idade = idade;
        this.especie = especie;
    }

    public void imprimir() {
        System.out.println("ID: " + id + " | Nome: " + nome + " | Espécie: " + especie);
    }
}