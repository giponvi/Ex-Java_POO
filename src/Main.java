void main() {
    Pessoa[] p = new Pessoa[2];
    Livro[] l = new Livro[3];

    p[0] = new Pessoa("M", 21, "Pedro");
    p[1] = new Pessoa("F", 54, "Andressa");

    l[0] = new Livro("Biblia Ave-Maria", 1357, "Deus", p[0]);
    l[2] = new Livro("Programação em Java, POO", 237, "Gustavo Guanabara", p[1]);

    System.out.println(l[0].detalhes());
}
