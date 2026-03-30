
abstract class Aluno {
 
    private String nome;
    private String matricula;
    private double notaFinal;
 
    public Aluno(String nome, String matricula, double notaFinal) {
        this.nome       = (nome != null && !nome.trim().isEmpty()) ? nome : "Sem nome";
        this.matricula  = matricula;
        this.notaFinal  = (notaFinal >= 0 && notaFinal <= 10) ? notaFinal : 0.0;
    }
   
    public void setNota(double nota) {
        if (nota >= 0 && nota <= 10) {
            this.notaFinal = nota;
        } else {
            System.out.println("Nota inválida: deve estar entre 0 e 10.");
        }
    }
 
    public double getNota()       { return notaFinal; }
    public String getNome()       { return nome; }
    public String getMatricula()  { return matricula; }
 
   
    public void ajustarNota(double novaNota) {
        setNota(novaNota);
    }

    public abstract boolean verificarAprovacao();
 
    public void exibirDados() {
        System.out.println("  Nome       : " + nome);
        System.out.println("  Matrícula  : " + matricula);
        System.out.println("  Nota final : " + notaFinal);
        System.out.println("  Situação   : " + (verificarAprovacao() ? "Aprovado" : "Reprovado"));
    }
}