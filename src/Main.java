import static java.lang.IO.*;
void main() {
    int limitador = 0;
    String[] nomes = new String[10];
    int[] idades = new int[10];
    String[] cursos = new String[10];
    int opcao = 0;
    while (opcao != 5) {
        opcao = Integer.parseInt(readln("===== SISTEMA DE CADASTRO DE ALUNOS =====\n\n1 - Cadastrar aluno\n2 - Listar alunos\n3 - Buscar aluno pelo nome\n4 - Remover aluno\n5 -Sair\n \nEscolha uma opção:"));
        if (opcao == 1) {
            if (limitador == 10) {
                println("LISTA CHEIA");
                continue;
            }
            nomes[limitador] = readln("insira seu nome");
            idades[limitador] = Integer.parseInt(readln("insira sua idade"));
            cursos[limitador] = readln("insira seu curso");
            limitador++;
        }
        if (opcao == 2) {
            for (int i = 0; i < limitador; i++) {
                println("aluno:  " + nomes[i]);
                println("idade:  " + idades[i]);
                println("Curso:  " + cursos[i]);
            }
        }
        if (opcao == 3) {
            {
                String buscar = readln(("Informe o nome do aluno para busca: "));

                for (int i = 0; i < limitador; i++) {
                    if (buscar.equalsIgnoreCase(nomes[i])) {
                        println("ALUNO ENCONTRADO ");
                        println("Nome: " + nomes[i]);
                        println("Idade: " + idades[i]);
                        println("Curso: " + cursos[i]);
                    }
                }
            }
        }
        if (opcao == 4) {
            String remover = readln("qual aluno deseja remover");
            boolean encontrado = false;

            for (int i = 0; i < limitador; i++) {
                if (remover.equalsIgnoreCase(nomes[i])) {

                    for (int j = i; j < limitador - 1; j++) {
                        nomes[j] = nomes[j + 1];
                        idades[j] = idades[j + 1];
                        cursos[j] = cursos[j + 1];
                    }

                    nomes[limitador - 1] = null;
                    idades[limitador - 1] = 0;
                    cursos[limitador - 1] = null;

                    limitador--;

                    println("Aluno removido ");
                    encontrado = true;
                    break;
                }
                if (!encontrado) {
                    println("Aluno não encontrado!");

                }
            }
        }
    }
    println("desligando");
}