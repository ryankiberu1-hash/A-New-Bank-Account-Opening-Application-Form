import javafx.application.Application;
import javafx.stage.Stage;
import ui.BankForm;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {
        BankForm form = new BankForm();
        form.start(primaryStage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
