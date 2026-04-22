public class Livro implements Publicacao{
//atributos
    private String titulo;
    private String autor;
    private int totPag;
    private int pagAtual;
    private boolean aberto;
    private Pessoa leitor;
//construtor
    public Livro(String ti, int totPag, String autor, Pessoa lei) {
        this.setTitulo(ti);
        this.setLeitor(lei);
        this.setAberto(false);
        this.setPagAtual(0);
        this.setTotPag(totPag);
        this.setAutor(autor);
    }
//metodos especiais - getters e setters
    private String getTitulo() {
        return titulo;
    }

    private void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    private Pessoa getLeitor() {
        return leitor;
    }

    private void setLeitor(Pessoa leitor) {
        this.leitor = leitor;
    }

    private boolean getAberto() {
        return aberto;
    }

    private void setAberto(boolean aberto) {
        this.aberto = aberto;
    }

    private int getPagAtual() {
        return pagAtual;
    }

    private void setPagAtual(int pagAtual) {
        this.pagAtual = pagAtual;
    }

    private int getTotPag() {
        return totPag;
    }

    private void setTotPag(int totPag) {
        this.totPag = totPag;
    }

    private String getAutor() {
        return autor;
    }

    private void setAutor(String autor) {
        this.autor = autor;
    }



    //metodo público
    public String detalhes() {
        return "Livro{" +
                "titulo='" + this.getTitulo() + '\'' +";\n"+
                "autor='" + this.getAutor() + '\'' +";\n"+
                "totPag='" + totPag + '\'' +";\n"+
                "pagAtual='" + pagAtual + '\'' +";\n"+
                "aberto='" + aberto + '\'' +";\n"+
                "leitor='" +  this.getLeitor() + '\'' +";\n"+
                "sexo do leitor= "+leitor.getSexo() +";\n"+
                "Idade do leitor= "+ leitor.getIdade()+";\n"+
                '}';
    }

    @Override
    public void abrir() {
        if(this.getAberto()) {
            System.out.println("O livro ja esta aberto");
        }else{
            this.setAberto(true);
        }
    }

    @Override
    public void fechar() {
        if(this.getAberto()) {
            this.setAberto(false);
        }else{
            System.out.println("livro ja fechado!");
        }
    }

    @Override
    public void folhear(int p) {
        if (this.aberto){
            if (p <this.getTotPag()) {
                this.setPagAtual(p);
            }else{
                System.out.println("Impossível ir até esta página, Página Inexistente");
            }
        }else {
            System.out.println("O livro não esta aberto!");
        }
    }

    @Override
    public void avancarPag() {
        if (this.getPagAtual() == this.getTotPag()){
            System.out.println("O livro acabou...");
            System.out.println("Fechando Livro...");
            this.setAberto(false);
        }else{
            this.setPagAtual(this.getPagAtual()+1);
        }
    }

    @Override
    public void voltarPag() {
        if(this.getAberto()) {
            if (this.getPagAtual() == 0) {
                System.out.println("Impossivel voltar a primeira página...");
                System.out.println("Fechando Livro...");
                this.setAberto(false);
            } else {
                this.setPagAtual(this.getPagAtual() - 1);
            }
        }else{
            System.out.println("Abra o livro antes de querer voltar alguma página!");
        }
    }
}
