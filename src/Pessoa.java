public class Pessoa {
//atributos
    private String nome;
    private  int idade;
    private String sexo;
//contrustor
    public Pessoa(String sex, int id, String no) {
        this.sexo = sex;
        this.idade = id;
        this.nome = no;
    }
//metodos getters e setters
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }
//metodo público
    public void fazerAniver(){
        this.setIdade(this.getIdade()+1);
        System.out.print("Parabéns ");
        if (getSexo().equals("M")){
            System.out.printf("o %s Completou %d", this.getNome(), this.getIdade());
        }
    }
}
