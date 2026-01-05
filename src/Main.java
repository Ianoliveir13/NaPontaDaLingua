import Models.Pergunta;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        View view = new View();
        Repository repo = new Repository("repo.csv");
        Controller controller = new Controller(view, repo);
        controller.start();
    }
}
