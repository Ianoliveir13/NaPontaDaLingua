public class Controller {
    private View view;
    private Repository repo;

    public Controller(View view, Repository repo) {
        this.view = view;
        this.repo = repo;
    }

    public void start() {
        System.out.println("Controller start");
        this.view.start();
    }
}
