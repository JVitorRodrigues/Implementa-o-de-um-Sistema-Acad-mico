class Professor {
 
    private String nome;
    private String matriculaFuncional;
    private double salario;
 
    public Professor(String nome, String matriculaFuncional, double salario) {
        this.nome               = nome;
        this.matriculaFuncional = matriculaFuncional;
        this.salario            = (salario >= 0) ? salario : 0.0;
    }
 
    public String getNome()              { return nome; }
    public String getMatricula()         { return matriculaFuncional; }
    public double getSalario()           { return salario; }
 
    public void aumentarSalario(double valor) {
        if (valor > 0) {
            this.salario += valor;
        } else {
            System.out.println("  Valor de aumento inválido.");
        }
    }
 
    public void exibirDados() {
        System.out.println("  Nome       : " + nome);
        System.out.println("  Matrícula  : " + matriculaFuncional);
        System.out.println("  Salário    : R$ " + String.format("%.2f", salario));
    }
}
 