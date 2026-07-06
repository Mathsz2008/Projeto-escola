public class Main {

    public static void main(String[] args) {


        Aluno aluno = new Aluno();
        aluno.setNome("Matheus");
        aluno.setCpf("11111111111");
        aluno.setDataNascimento("15/04/2008");
        aluno.setEndereco("Rua A");
        aluno.setTelefone("99999-9999");
        aluno.setMatricula("2026001");


        Professor professor = new Professor();
        professor.setNome("Carlos");
        professor.setCpf("22222222222");
        professor.setDataNascimento("10/05/1985");
        professor.setEndereco("Rua B");
        professor.setTelefone("98888-8888");
        professor.setSalario(4500);

   
        Disciplina disciplina = new Disciplina();
        disciplina.setNome("Programação Orientada a Objetos");
        disciplina.setCargaHoraria(80);
        disciplina.setProfessor(professor);

  
        Turma turma = new Turma();
        turma.setCodigo("3B");
        turma.setAno("2026");
        turma.setProfessor(professor);

        turma.adicionarAluno(aluno);
        turma.adicionarDisciplina(disciplina);

   
        aluno.setTurma(turma);


        Avaliacao avaliacao = new Avaliacao();
        avaliacao.setTipo("Prova");
        avaliacao.setNota(8.5);
        avaliacao.setPeso(2);

   
        aluno.getBoletim().adicionarAvaliacao(avaliacao);

  
        Mensalidade mensalidade = new Mensalidade();
        mensalidade.setValor(800);
        mensalidade.setDataVencimento("10/07/2026");

        aluno.setMensalidade(mensalidade);



        System.out.println("===== ALUNO =====");
        System.out.println("Nome: " + aluno.getNome());
        System.out.println("CPF: " + aluno.getCpf());
        System.out.println("Matrícula: " + aluno.getMatricula());

        System.out.println();

        System.out.println("===== TURMA =====");
        System.out.println("Código: " + turma.getCodigo());
        System.out.println("Ano: " + turma.getAno());

        System.out.println();

        System.out.println("===== PROFESSOR =====");
        System.out.println("Nome: " + professor.getNome());

        System.out.println();

        System.out.println("===== DISCIPLINA =====");
        System.out.println("Nome: " + disciplina.getNome());

        System.out.println();

        System.out.println("===== BOLETIM =====");
        System.out.println("Média: " + aluno.getBoletim().calcularMedia());

        System.out.println();

        System.out.println("===== MENSALIDADE =====");
        System.out.println("Valor: R$ " + aluno.getMensalidade().getValor());
        System.out.println("Pago: " + aluno.getMensalidade().isPaga());

    }

}