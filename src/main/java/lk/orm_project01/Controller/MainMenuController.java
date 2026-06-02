package lk.orm_project01.Controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import lk.orm_project01.HelloApplication;
import lk.orm_project01.bo.impl.LoginBOImpl;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class MainMenuController implements Initializable {


    @FXML
    private AnchorPane mainContent;
    @FXML
    private Button patientMng;
    @FXML
    private Button poManage;
    @FXML
    private Button paymentMng;
    @FXML
    private Button theropist;
    @FXML
    private Button session;
    @FXML
    private Button register;
    @FXML
    private Button signOut;
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        hideButtons();
    }
    private void hideButtons(){
        if(("Receptionist").equalsIgnoreCase(LoginBOImpl.userType)){
            poManage.setVisible(false);
            register.setVisible(false);
            theropist.setVisible(false);
        }
    }


    @FXML
    private  void patientMng()throws IOException {
        Parent loadFXML= HelloApplication.loadFXML("PatientManagement2");
        mainContent.getChildren().setAll(loadFXML);
    }
    @FXML
    private  void programmeMng()throws IOException {
        Parent loadFXML= HelloApplication.loadFXML("TherapyProgrammeManage (1)");
        mainContent.getChildren().setAll(loadFXML);
    }
    @FXML
    private  void paymentMng()throws IOException {
        Parent loadFXML= HelloApplication.loadFXML("PaymentManage");
        mainContent.getChildren().setAll(loadFXML);
    }
    @FXML
    private  void therapistMng()throws IOException {
        Parent loadFXML= HelloApplication.loadFXML("TherapistManage");
        mainContent.getChildren().setAll(loadFXML);
    }
    @FXML
    private  void theropySessionMng()throws IOException {
        Parent loadFXML= HelloApplication.loadFXML("TherapySessionManage");
        mainContent.getChildren().setAll(loadFXML);
    }
    @FXML
    private  void registerMng()throws IOException {
        Parent loadFXML= HelloApplication.loadFXML("RegisterManage");
        mainContent.getChildren().setAll(loadFXML);
    }
    @FXML
    private  void signOut()throws IOException {
        Stage stage = (Stage)signOut.getScene().getWindow();
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/lk/orm_project01/login (2).fxml"));
        Parent root = loader.load();

        stage.setScene(new Scene(root));
//                    stage.getIcons().add(new Image(getClass().getResourceAsStream("/images/pallet.png")));
        stage.setTitle("Health Therapy Management System");
        LoginBOImpl.userType=null;

        stage.show();
        stage.setResizable(false);
    }
}
