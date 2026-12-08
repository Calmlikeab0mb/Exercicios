public class Exercicio06 {

    public static int buscarPorNome(Aluno[] alunos, String nome) {
        for (int i = 0; i < alunos.length; i++) {
            if (alunos[i].getNome().equals(nome)) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Aluno[] alunos = {
            new Aluno("Luiz", 8.0, 9.0),
            new Aluno("Patrícia", 5.0, 6.0),
            new Aluno("Severino", 7.0, 7.5),
            new Aluno("Jackson", 9.5, 8.5)
        };

        String[] buscas = {"Severino", "Fernanda"};

        for (int i = 0; i < buscas.length; i++) {
            String nomeBuscado = buscas[i];
            int pos = buscarPorNome(alunos, nomeBuscado);

            if (pos != -1) {
                System.out.println(alunos[pos].getNome() + " | média: " + alunos[pos].calcularMedia());
            } else {
                System.out.println(nomeBuscado + ": aluno não encontrado.");
            }
        }
    }
}