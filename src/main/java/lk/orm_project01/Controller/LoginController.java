package lk.orm_project01.Controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import lk.orm_project01.bo.BOFactory;
import lk.orm_project01.bo.custom.LoginBo;
import lk.orm_project01.dto.LoginDTO;

import javax.security.auth.login.LoginException;

public class LoginController {
    private final LoginBo loginBo=(LoginBo) BOFactory.getInstance().getBO((BOFactory.BO.LoginBO));
    @FXML
    private AnchorPane mainContent;
    @FXML
    private TextField txtUsername;
    @FXML
    private PasswordField txtPassword;
    @FXML
    private Button btnLogin;
    private static Scene scene;
  @FXML
    private void handleLogin(){
      String username = txtUsername.getText();
        String password = txtPassword.getText();
        if(username.isEmpty() || password.isEmpty()){
            new Alert(Alert.AlertType.ERROR,"please enter user name and password").show();
        }else {
            try{
                boolean result=loginBo.checkLoginDt(new LoginDTO(username,password));
                if(result){
                    Stage stage = (Stage)btnLogin.getScene().getWindow();
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/lk/orm_project01/owner_main-menu-view.fxml"));
                    Parent root = loader.load();

                    stage.setScene(new Scene(root));
                    stage.setTitle("Health Therapy Management System");

                    stage.show();
                    stage.setResizable(false);
                    System.out.println("connected");
                }else{
                    new Alert(Alert.AlertType.ERROR,"Wrong username or password").show();
                    throw new LoginException("invalid username or password");
                }
            } catch (Exception e) {
                new Alert(Alert.AlertType.ERROR,"something went wrong").show();
                e.printStackTrace();
            }
        }
  }
}
