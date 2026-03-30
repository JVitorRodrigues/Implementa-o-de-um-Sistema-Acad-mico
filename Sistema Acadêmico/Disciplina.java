import java.util.ArrayList;
import java.util.List;

class Disciplina {
 
    private String         nome;
    private Professor      professor;
    private List<Aluno>    alunos;
 
    public Disciplina(String nome, Professor professor) {
        if (professor == null) {
            throw new IllegalArgumentException("A disciplina precisa de um professor válido.");
        }
        this.nome      = nome;
        this.professor = professor;
        this.alunos    = new ArrayList<>();
    }
 
    public void adicionarAluno(Aluno aluno) {
        if (alunos.contains(aluno)) {
            System.out.println("  Aluno " + aluno.getNome() + " já está cadastrado.");
        } else {
            alunos.add(aluno);
            System.out.println("  Aluno " + aluno.getNome() + " adicionado.");
        }
    }
 
    public void listarAlunos() {
        System.out.println("=== Disciplina: " + nome + " ===");
        System.out.println("    Professor: " + professor.getNome());
        if (alunos.isEmpty()) {
            System.out.println("  Nenhum aluno cadastrado.");
            return;
        }
        for (Aluno a : alunos) {
            System.out.println("---");
            a.exibirDados();
        }
    }
}
 