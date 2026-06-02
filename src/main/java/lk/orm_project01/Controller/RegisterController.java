package lk.orm_project01.Controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import lk.orm_project01.bo.BOFactory;
import lk.orm_project01.bo.custom.RegisterBO;
import lk.orm_project01.dto.RegisterDTO;
import lk.orm_project01.entity.Register;
import lk.orm_project01.exception.Register_Exceptions;

import java.net.URL;
import java.util.ResourceBundle;

public class RegisterController implements Initializable {
    private final RegisterBO registerBO= (RegisterBO) BOFactory.getInstance().getBO(BOFactory.BO.RegisterBO);
    String emailRegex="^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
    @FXML
    private TextField txtUserName;
    @FXML
    private TextField txtEmail;
    @FXML
    private ComboBox<String> userType;
    @FXML
    private TextField txtNewPassword;
    @FXML
    private TableView<RegisterDTO> registerTable;
    @FXML
    private TableColumn colRegisterId;
    @FXML
    private TableColumn colEmail;
    @FXML
    private TableColumn colPassword;
    @FXML
    private TableColumn coluserType;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
       loadTable();
        javafx.collections.ObservableList<String> userTypeList =FXCollections.observableArrayList("Admin","Receptionist");
        userType.setItems(userTypeList);
    }
    private void loadTable(){
        try{
            java.util.List<RegisterDTO> registerDTOList=registerBO.getAllUser();
            ObservableList<RegisterDTO> registerObservableList = FXCollections.observableList(registerDTOList);
            registerTable.setItems(registerObservableList);
            colRegisterId.setCellValueFactory(new PropertyValueFactory<>("userName"));
            colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
            colPassword.setCellValueFactory(new PropertyValueFactory<>("password"));
            coluserType.setCellValueFactory(new PropertyValueFactory<>("userType"));
        }catch(Exception e){
            e.printStackTrace();
        }


    }



    @FXML
    private void registerUser(){
        String userName=txtUserName.getText();
        String email=txtEmail.getText();
        String newPassword=txtNewPassword.getText();
        java.lang.String uType =userType.getSelectionModel().getSelectedItem();
        if(txtUserName.getText().equals("")){
            new Alert(Alert.AlertType.ERROR,"please eneter userName").show();
        } else if (!email.matches(emailRegex)) {
            new Alert(Alert.AlertType.ERROR,"please enter a valid email").show();
        } else if (txtNewPassword.getText().equals("")) {
            new Alert(Alert.AlertType.ERROR,"please enter valid password").show();

        } else if (userType.getSelectionModel().getSelectedItem() == null) {
            new Alert(Alert.AlertType.ERROR,"please select userType").show();
        }else {
            try {
                boolean result=registerBO.addUser(new RegisterDTO(userName,newPassword,email,uType));
                if(result){
                    loadTable();
                    new Alert(Alert.AlertType.INFORMATION,"success").show();
                }else {
                    new Alert(Alert.AlertType.ERROR,"fail").show();
                    throw new Register_Exceptions("user not registerd Successfully!");

                }

            }catch (Exception e){
                new Alert(Alert.AlertType.ERROR,"Something went Wrong!").show();
                e.printStackTrace();
            }
        }



    }
    @FXML
    private void updateUser(){
        String userName=txtUserName.getText();
        String email=txtEmail.getText();
        String newPassword=txtNewPassword.getText();
        java.lang.String uType =userType.getSelectionModel().getSelectedItem();
        if(txtUserName.getText().equals("")){
            new Alert(Alert.AlertType.ERROR,"please eneter userName").show();
        } else if (!email.matches(emailRegex)) {
            new Alert(Alert.AlertType.ERROR,"please enter a valid email").show();
        } else if (txtNewPassword.getText().equals("")) {
            new Alert(Alert.AlertType.ERROR,"please enter valid password").show();

        } else if (userType.getSelectionModel().getSelectedItem() == null) {
            new Alert(Alert.AlertType.ERROR,"please select userType").show();
        }else {
            try {
                boolean result=registerBO.updateUser(new RegisterDTO(userName,newPassword,email,uType));
                if(result){
                    loadTable();
                    new Alert(Alert.AlertType.INFORMATION,"success").show();
                }else {
                    new Alert(Alert.AlertType.ERROR,"fail").show();
                    throw new Register_Exceptions("user not registerd Successfully!");

                }
            }catch (Exception e){
                e.printStackTrace();
            }
            Register.builder().
        }


    }
    @FXML
    private void deleteUser(){
        String userName=txtUserName.getText();
        if(txtUserName.getText().equals("")){
            new Alert(Alert.AlertType.ERROR,"please eneter userName").show();
        }else {
            try {
                registerBO.deleteUser(new RegisterDTO(userName,null,null,null));
                loadTable();
            }catch (Exception e){
                e.printStackTrace();
            }
        }



    }
    @FXML
    private void searchUser(KeyEvent keyEvent){
        if(keyEvent.getCode()== KeyCode.ENTER){
            String userName=txtUserName.getText();
            if(txtUserName.getText().equals("")){
                new Alert(Alert.AlertType.ERROR,"please eneter userName").show();
            }else {
                try {
                    lk.orm_project01.dto.RegisterDTO registerDTO =registerBO.searchUser(userName);
                    if(registerDTO!=null){
                        txtUserName.setText(registerDTO.getUserName());
                        txtEmail.setText(registerDTO.getEmail());
                        txtNewPassword.setText(registerDTO.getPassword());
                    }

                }catch (Exception e){
                    e.printStackTrace();
                }
            }

        }


    }
}
