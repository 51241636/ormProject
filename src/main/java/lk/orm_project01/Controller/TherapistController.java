package lk.orm_project01.Controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import lk.orm_project01.TM.TheraphistTM;
import lk.orm_project01.bo.BOFactory;
import lk.orm_project01.bo.custom.TherapistBO;
import lk.orm_project01.bo.custom.TheropyProgrammeBO;
import lk.orm_project01.dto.TheropistDTO;
import lk.orm_project01.dto.TheropyProgrammeDTO;

import java.net.URL;
import java.util.ResourceBundle;

public class TherapistController implements Initializable {
    String phoneRegex="^(\\\\+94|0)?7[0-9]{8}$";
    @FXML
    private TextField txtTherapistId;
    @FXML
    private TextField txtTherapistName;
    @FXML
    private TextField txtSpecialization;
    @FXML
    private TextField txtContact;
    @FXML
    private ComboBox<TheropyProgrammeDTO> theropyProgramme;
    @FXML
    private TableView<TheraphistTM> therapistTable;
    @FXML
    private TableColumn colTherapistId;
    @FXML
    private TableColumn colTherapistName;
    @FXML
    private TableColumn colSpecialization;
    @FXML
    private TableColumn colContact;
    @FXML
    private TableColumn colProgramme;
    private final TheropyProgrammeBO theropyProgrammeBO=(TheropyProgrammeBO) BOFactory.getInstance().getBO((BOFactory.BO.TheropyProgramme));
    private final TherapistBO therapistBO=(TherapistBO) BOFactory.getInstance().getBO((BOFactory.BO.TherapistBO));
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        try{
          loadTable();
//            colProgramme.setCellValueFactory(new PropertyValueFactory<>("ProgrammeName"));
        }catch (Exception e){
            e.printStackTrace();
        }
    }
    @FXML
    private void addTherapist(){
        String name = txtTherapistName.getText();
        String specialty = txtSpecialization.getText();
        String contact=txtContact.getText();
        int programmeId=theropyProgramme.getSelectionModel().getSelectedItem().getProgrammeId();
        if(name.equals("")){
            new Alert(Alert.AlertType.ERROR,"Please enter the name of the therapist",ButtonType.OK).show();
        }else if(specialty.equals("")){
            new Alert(Alert.AlertType.ERROR,"Please enter the Speciallity of the therapist",ButtonType.OK).show();
        }else if(!contact.matches(phoneRegex)){
            new Alert(Alert.AlertType.ERROR,"Please enter the valid Contact number of the therapist",ButtonType.OK).show();
        } else if (theropyProgramme.getSelectionModel().getSelectedItem()==null) {
            new Alert(Alert.AlertType.ERROR,"Please Select Programme of the therapist",ButtonType.OK).show();
        }else {
            try{
                boolean result=therapistBO.addTherapist(new TheropistDTO(0,programmeId,name,specialty,contact,null));
                if (result){
                    new Alert(Alert.AlertType.INFORMATION,"therapist added successfully").show();
                    loadTable();
                    btnReset();
                }
            }catch (Exception e){
                e.printStackTrace();
            }
        }


    }
    @FXML
    private void deleteTherapist(){
        int therapiestId=Integer.parseInt(txtTherapistId.getText());
        if(txtTherapistName.getText().equals("")){
            new Alert(Alert.AlertType.ERROR,"Enter therophist id for delete").show();
        }else {
            try{


                boolean result=therapistBO.deleteTheraphist(therapiestId);
                if (result){
                    new Alert(Alert.AlertType.INFORMATION,"therapist deleted successfully").show();
                    loadTable();
                    btnReset();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

    }
    @FXML
    private void updateTherapist(){
       int therapiestId=Integer.parseInt(txtTherapistId.getText());
        String name = txtTherapistName.getText();
        String specialty = txtSpecialization.getText();
        String contact=txtContact.getText();
        int programmeId=theropyProgramme.getSelectionModel().getSelectedItem().getProgrammeId();
        if(name.equals("")){
            new Alert(Alert.AlertType.ERROR,"Please enter the name of the therapist",ButtonType.OK).show();
        }else if(specialty.equals("")){
            new Alert(Alert.AlertType.ERROR,"Please enter the Speciallity of the therapist",ButtonType.OK).show();
        }else if(!contact.matches(phoneRegex)){
            new Alert(Alert.AlertType.ERROR,"Please enter the valid Contact number of the therapist",ButtonType.OK).show();
        } else if (theropyProgramme.getSelectionModel().getSelectedItem()==null) {
            new Alert(Alert.AlertType.ERROR,"Please Select Programme of the therapist",ButtonType.OK).show();
        }else{
            try{
                boolean result=therapistBO.updateTherapist(new TheropistDTO(therapiestId,programmeId,name,specialty,contact,null));
                if (result){
                    new Alert(Alert.AlertType.INFORMATION,"therapist updated successfully").show();
                    loadTable();
                    btnReset();
                }
            }catch (Exception e){
                e.printStackTrace();
            }
        }

    }
    @FXML
    private void searchTheraphist(KeyEvent keyEvent) throws Exception{
        if(keyEvent.getCode()== KeyCode.ENTER){
            int therapiestId=Integer.parseInt(txtTherapistId.getText());
            if(txtTherapistId.getText().equals("")){
                new Alert(Alert.AlertType.ERROR,"Enter therophist id for search").show();
            }else{
                lk.orm_project01.dto.TheropistDTO theropistDTO =therapistBO.searchThraphist(therapiestId);
                if(theropistDTO!=null){
                    txtTherapistName.setText(theropistDTO.getTheropistName());
                    txtSpecialization.setText(theropistDTO.getSpecialty());
                    txtContact.setText(theropistDTO.getContact());
                    theropyProgramme.setValue(theropistDTO.getTheropyProgrammeDTO());
                }else {
                    new Alert(Alert.AlertType.ERROR,"Therapist could not be found").show();
                }

            }

        }
    }

    @FXML
    private void btnReset(){
        txtTherapistId.setText("");
        txtTherapistName.setText("");
        txtSpecialization.setText("");
        txtContact.setText("");
        theropyProgramme.setValue(null);
    }
    private void loadTable(){
        try {
            java.util.List<TheropyProgrammeDTO> theropyProgrammeList =theropyProgrammeBO.getAllTheropyProgramme();

            ObservableList<TheropyProgrammeDTO> observableOdList= FXCollections.observableArrayList();
            observableOdList.addAll(theropyProgrammeList);
            theropyProgramme.setItems(observableOdList);

            ObservableList<TheraphistTM> therophistTMSObservableList = FXCollections.observableList(therapistBO.getAllTherapist());
            therapistTable.setItems(therophistTMSObservableList);
            colTherapistId.setCellValueFactory(new PropertyValueFactory<>("theropistId"));
            colTherapistName.setCellValueFactory(new PropertyValueFactory<>("theropistName"));
            colSpecialization.setCellValueFactory(new PropertyValueFactory<>("specialty"));
            colContact.setCellValueFactory(new PropertyValueFactory<>("contact"));
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
