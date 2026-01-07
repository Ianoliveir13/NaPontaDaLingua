public class Main {
    public static void main(String[] args) {
        // Swing deve rodar na Event Dispatch Thread
        javax.swing.SwingUtilities.invokeLater(() -> {
            View view = new View();
            Repository repo = new Repository("repo.csv");
            Controller controller = new Controller(view, repo);
            controller.start();
        });
    }
}