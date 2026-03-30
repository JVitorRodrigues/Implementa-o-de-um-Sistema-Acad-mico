class ProfessorTemporario extends Professor {
 
    private int     mesesContrato;
    private boolean contratoEncerrado;
 
    public ProfessorTemporario(String nome, String matricula, double salario, int mesesContrato) {
        super(nome, matricula, salario);
        this.mesesContrato    = mesesContrato;
        this.contratoEncerrado = false;
    }
 
    public void encerrarContrato() {
        this.contratoEncerrado = true;
        System.out.println("  Contrato de " + getNome() + " encerrado.");
    }
 
    @Override
    public void aumentarSalario(double valor) {
        if (contratoEncerrado) {
            System.out.println("  Aumento negado: contrato encerrado.");
            return;
        }
        super.aumentarSalario(valor);
    }
 
    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.println("  Contrato   : " + mesesContrato + " meses | "
                + (contratoEncerrado ? "Encerrado" : "Ativo"));
    }
}
