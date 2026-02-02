package starter.ui.login;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class LoginPage {

    public static Target INPUT_USER_NAME = Target.the("input username").located(By.xpath("//input[@id='username']"));
    public static Target INPUT_PASSWORD = Target.the("input password").located(By.xpath("//input[@id='password']"));
    public static Target BUTTON_LOGIN = Target.the("button login").located(By.xpath("//button[contains (., 'Iniciar sesión')]"));
}
