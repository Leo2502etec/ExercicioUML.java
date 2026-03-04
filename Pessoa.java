public class Pessoa {
    // Sem encapsulamento: atributos públicos (sem private / getters / setters)
    public String nome;
    public String sexo;
    public String pais;

    // Construtor usando "this" para referenciar variáveis de instância
    public Pessoa(String nome, String sexo, String pais) {
        this.nome = nome;
        this.sexo = sexo;
        this.pais = pais;
    }

    public void pessoaAnda() {
        System.out.println(nome + " está andando.");
    }

    public void pessoaFala() {
        System.out.println(nome + " está falando.");
    }

    public void pessoaCorre() {
        System.out.println(nome + " está correndo.");
    }

    public void pessoaEstuda() {
        System.out.println(nome + " está estudando.");
    }

    public void pessoaBrinca() {
        System.out.println(nome + " está brincando.");
    }
}