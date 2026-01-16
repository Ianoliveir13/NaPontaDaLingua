public class Main {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            View view = new View();
            Repository repo = new Repository("repo.csv");
            Controller controller = new Controller(view, repo);
            controller.start();
        });
    }
}