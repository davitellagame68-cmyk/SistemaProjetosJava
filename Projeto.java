public class Projeto {

    private String nome;
    private String descricao;
    private String dataInicio;
    private String dataFim;
    private String status;

    private Usuario gerente;
    private Usuario[] colaboradores;

    public Projeto(String nome, String descricao, String dataInicio, String dataFim,
                   String status, Usuario gerente, Usuario[] colaboradores) {

        this.nome = nome;
        this.descricao = descricao;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.gerente = gerente;
        this.colaboradores = colaboradores;

        setStatus(status); // 👈 IMPORTANTE
    }

    //VALIDAÇÃO DO STATUS
    public void setStatus(String status) {

    status = status.toLowerCase().trim(); // remove espaço e maiúscula

    if (status.equals("planejado") ||
        status.equals("em andamento") ||
        status.equals("concluido") ||
        status.equals("cancelado")) {

        this.status = status;

    } else {
        System.out.println("Status inválido!");
    }
}

    // GETTERS
    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getDataInicio() {
        return dataInicio;
    }

    public String getDataFim() {
        return dataFim;
    }

    public String getStatus() {
        return status;
    }

    public Usuario getGerente() {
        return gerente;
    }

    public Usuario[] getColaboradores() {
        return colaboradores;
    }
}