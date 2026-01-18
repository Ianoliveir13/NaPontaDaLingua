import Models.Dificuldade;
import Models.Pergunta;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Repository {
    private final String caminhoArquivo;

    public Repository(String caminhoArquivo) {
        this.caminhoArquivo = caminhoArquivo;
    }

    public List<Pergunta> buscarPerguntass() {
        List<Pergunta> perguntas = new ArrayList<>();
        //Abertura do arquivo
        try (BufferedReader br = new BufferedReader(new FileReader(this.caminhoArquivo))) {

            String linha;
            // Leitura linha por linha até o acaber
            boolean primeiraLinha = true;

            while ((linha = br.readLine()) != null) {
                if (primeiraLinha) {
                    primeiraLinha = false;
                    continue;
                }

                Pergunta pergunta = parseLinha(linha);
                perguntas.add(pergunta);
            }

        } catch (IOException e) {
            throw new RuntimeException("Erro ao ler arquivo CSV", e);
        }

        return perguntas;
    }

    private Pergunta parseLinha(String linha) {
        String[] campos = linha.split(";");

        int id = Integer.parseInt(campos[0]);
        String enunciado = campos[1];

        String[] respostas = new String[] {
                campos[2],
                campos[3],
                campos[4],
                campos[5]
        };

        int indiceResposta = Integer.parseInt(campos[6]);
        Dificuldade dificuldade = Dificuldade.valueOf(campos[7].toUpperCase());

        return new Pergunta(
                id,
                enunciado,
                respostas,
                indiceResposta,
                dificuldade
        );
    }

}
