public class UNIFISA {
 
    public static void main(String[] args) {
 
        sep("Criação e validação de alunos");
 
        AlunoGraduacao a1 = new AlunoGraduacao("Ana Lima", "2024001", 8.5);
        AlunoGraduacao a2 = new AlunoGraduacao("", "2024002", -3);   // dados inválidos → padrão
        a1.exibirDados();
        System.out.println("---");
        a2.exibirDados();
 
        sep("Herança e verificarAprovacao");
 
        AlunoPosGraduacao p1 = new AlunoPosGraduacao("Carlos Melo", "2024P01", 6.5);
        AlunoPosGraduacao p2 = new AlunoPosGraduacao("Diana Souza", "2024P02", 5.0);
        p1.exibirDados();
        System.out.println("---");
        p2.exibirDados();
        System.out.print("  Publicação: "); p1.publicarArtigo();
 
        sep("AjustarNota (reutiliza setNota)");
 
        System.out.println("  Nota antes : " + a1.getNota());
        a1.ajustarNota(9.0);
        System.out.println("  Nota depois: " + a1.getNota());
        a1.ajustarNota(15);   // inválida — ignorada
        System.out.println("  Nota após tentativa inválida: " + a1.getNota());
 
        sep("Classe Professor");
 
        ProfessorEfetivo pe = new ProfessorEfetivo("Prof. Roberto", "F001", 5000.0);
        pe.exibirDados();
        pe.aumentarSalario(800);
        System.out.println("  Salário após aumento: R$ " + String.format("%.2f", pe.getSalario()));
 
        sep("ProfessorEfetivo e ProfessorTemporario");
 
        ProfessorTemporario pt = new ProfessorTemporario("Prof. Sônia", "T002", 3500.0, 6);
        pt.exibirDados();
        pt.aumentarSalario(500);
        System.out.println("  Salário após aumento: R$ " + String.format("%.2f", pt.getSalario()));
        pt.encerrarContrato();
        pt.aumentarSalario(500);  
 
        sep("Disciplina com lista de alunos");
 
        Disciplina disc = new Disciplina("Programação Orientada a Objetos", pe);
        disc.adicionarAluno(a1);
        disc.adicionarAluno(p1);
        disc.adicionarAluno(a1);  
        disc.listarAlunos();
 
        sep("Polimorfismo; verificarAprovacao via referência Aluno");
 
        Aluno[] turma = { a1, a2, p1, p2 };
        for (Aluno a : turma) {
            System.out.printf("  %-15s -> %s%n",
                    a.getNome(), a.verificarAprovacao() ? "Aprovado" : "Reprovado");
        }
    }
 
    static void sep(String titulo) {
        System.out.println("\n" + "=".repeat(55));
        System.out.println("  " + titulo);
        System.out.println("=".repeat(55));
    }
}