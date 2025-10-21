public class Transacao {

    private String date;
    private String description;
    private String category;
    private double valor;

    public Transacao(String date, String description, double valor) {
        this.date = date;
        this.description = description;
        this.valor = valor;
    }

    public String getDate() {
        return date;
    }

    public String getDescription() {
        return description;
    }

    public String getCategory() {
        return category;
    }

    public double getValor() {
        return valor;
    }

    public void setCategory(String category) {
        if (this.valor < 0) {
            setCategory("Despesa");

        } else {
            setCategory("Receita");
        }
    }
}
