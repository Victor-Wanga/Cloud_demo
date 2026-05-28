package ao.unagostinho.cloudarch.model;

public class Produto {

    private Long id;
    private String nome;
    private String categoria;
    private double preco;
    private int stock;

    public Produto() {}

    public Produto(Long id, String nome, String categoria, double preco, int stock) {
        this.id = id;
        this.nome = nome;
        this.categoria = categoria;
        this.preco = preco;
        this.stock = stock;
    }

    // Getters e Setters
    public Long getId()                   { return id; }
    public void setId(Long id)            { this.id = id; }

    public String getNome()               { return nome; }
    public void setNome(String nome)      { this.nome = nome; }

    public String getCategoria()          { return categoria; }
    public void setCategoria(String c)    { this.categoria = c; }

    public double getPreco()              { return preco; }
    public void setPreco(double preco)    { this.preco = preco; }

    public int getStock()                 { return stock; }
    public void setStock(int stock)       { this.stock = stock; }
}
