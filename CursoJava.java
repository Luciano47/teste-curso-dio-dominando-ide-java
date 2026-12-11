// Curso de Java - Programacao Orientada a Objetos
// Classe Aluno com atributos, metodos, media e situacao.

class Aluno {
    private final String nome;
    private final double[] notas;

    Aluno(String nome, double[] notas) {
        this.nome = nome;
        this.notas = notas;
    }

    String getNome() {
        return nome;
    }

    double media() {
        double soma = 0;
        for (double n : notas) soma += n;
        return soma / notas.length;
    }

    String situacao() {
        double m = media();
        if (m >= 7.0) return "Aprovado";
        if (m >= 5.0) return "Recuperacao";
        return "Reprovado";
    }

    void exibir() {
        System.out.printf("%-12s media: %5.2f  situacao: %s%n",
                nome, media(), situacao());
    }
}

public class CursoJava {
    public static void main(String[] args) {
        Aluno[] turma = {
            new Aluno("Luciano", new double[]{8.0, 9.0, 7.5}),
            new Aluno("Maria",   new double[]{6.0, 5.5, 7.0}),
            new Aluno("Joao",    new double[]{4.0, 5.0, 3.5}),
            new Aluno("Ana",     new double[]{10.0, 9.5, 9.0}),
        };

        System.out.println("=== Curso Java: POO com a classe Aluno ===");
        double somaMedias = 0;
        int aprovados = 0;
        for (Aluno aluno : turma) {
            aluno.exibir();
            somaMedias += aluno.media();
            if (aluno.situacao().equals("Aprovado")) aprovados++;
        }
        System.out.printf("Media geral da turma: %.2f%n", somaMedias / turma.length);
        System.out.println("Aprovados: " + aprovados + " de " + turma.length);

        boolean ok = turma[0].situacao().equals("Aprovado")
                && turma[1].situacao().equals("Recuperacao")
                && turma[2].situacao().equals("Reprovado")
                && aprovados == 2;
        System.out.println(ok ? "TESTE OK" : "TESTE FALHOU");
        if (!ok) System.exit(1);
    }
}
