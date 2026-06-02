package lk.orm_project01.Controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import lk.orm_project01.TM.TherapySessionTM;
import lk.orm_project01.bo.custom.PatientProgrammeBO;
import lk.orm_project01.bo.custom.TheraphistSessionBO;
import lk.orm_project01.bo.custom.TherapistBO;
import lk.orm_project01.bo.BOFactory;
import lk.orm_project01.dto.PatientProgrammeDTO;
import lk.orm_project01.dto.TheraphySessionDTO;
import lk.orm_project01.dto.TheropistDTO;

import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;

public class TherapySessionController implements Initializable {
    private final PatientProgrammeBO patientProgrammeBO= (PatientProgrammeBO) BOFactory.getInstance().getBO(BOFactory.BO.PatientProgrammeBO);
    private final TherapistBO therapistBO= (TherapistBO) BOFactory.getInstance().getBO(BOFactory.BO.TherapistBO);
    private final TheraphistSessionBO theraphistSessionBO= (TheraphistSessionBO) BOFactory.getInstance().getBO(BOFactory.BO.TheraphistSessionBO);
    private int patientProgrammeId;
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
       try{
           java.util.List<PatientProgrammeDTO> patientProgrammes=patientProgrammeBO.getAllPatientProgramme();
           ObservableList<PatientProgrammeDTO> observableOdList= FXCollections.observableArrayList();
           observableOdList.addAll(patientProgrammes);
           cmbPatientProgramme.setItems(observableOdList);
           deleteSession();
           loadTable();

       }catch(Exception e){
           e.printStackTrace();
       }

    }

    @FXML
    private TextField txtTherapySessionId;
    @FXML
    private TextField paymentBalance;
    @FXML
    private TextField txtNote;
    @FXML
    private DatePicker assignDate;
    @FXML
    private ComboBox<PatientProgrammeDTO> cmbPatientProgramme;
    @FXML
    private ComboBox<TheropistDTO> cmbTherapist;
    @FXML
    private TableView<TherapySessionTM> tableTherapySessionProgramme;
    @FXML
    private TableColumn colSessionId;
    @FXML
    private TableColumn colPatientProgrammeId;
    @FXML
    private TableColumn colPatientName;
    @FXML
    private TableColumn colTherapistName;
    @FXML
    private TableColumn colAssignDate;
    @FXML
    private TableColumn colNote;
    @FXML
    private TableColumn programmeName;

    @FXML
    private void addSession(){
        LocalDate date=assignDate.getValue();
        PatientProgrammeDTO patientProgrammeDTO=cmbPatientProgramme.getSelectionModel().getSelectedItem();
        TheropistDTO theropistDTO=cmbTherapist.getSelectionModel().getSelectedItem();
        String note=txtNote.getText();
        if(date == null){
            new Alert(Alert.AlertType.ERROR, "Please Select a Date", ButtonType.OK).show();
        } else if (cmbPatientProgramme.getValue() == null) {
            new Alert(Alert.AlertType.ERROR, "Please Select a patient Programme Details", ButtonType.OK).show();

        }else if (cmbTherapist.getValue() == null) {
            new Alert(Alert.AlertType.ERROR, "Please Select theraphist details", ButtonType.OK).show();

        } else if (note .equals("")) {
            new Alert(Alert.AlertType.ERROR, "Please write a note please", ButtonType.OK).show();


        }else{
            try{
                boolean result=theraphistSessionBO.addSession(new TheraphySessionDTO(patientProgrammeDTO,theropistDTO,date,note,Double.parseDouble(paymentBalance.getText())));
                if (result){
                    new Alert(Alert.AlertType.INFORMATION, "Session has been added", ButtonType.OK).show();
                    btnReset();
                    loadTable();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

    }
    @FXML
    private void ProgramSelect(ActionEvent event) {
       try{
           if(cmbPatientProgramme.getValue()!=null){
               double balance=patientProgrammeBO.getAvailableBalance(cmbPatientProgramme.getSelectionModel().getSelectedItem().getPatientProgrammeId(),cmbPatientProgramme.getSelectionModel().getSelectedItem().getProgrammeId());
               paymentBalance.setText(balance+"");
               java.util.List<TheropistDTO> therapistsList =therapistBO.getAllUniqueTherapist(cmbPatientProgramme.getSelectionModel().getSelectedItem().getProgrammeId());
               ObservableList<TheropistDTO> observableOdList02= FXCollections.observableArrayList();
//           observableOdList02.add(therapistsList.)
               observableOdList02.addAll(therapistsList);
               cmbTherapist.setItems(observableOdList02);
           }
       }catch (Exception e){
           e.printStackTrace();
       }
    }

    private void deleteSession(){
            try{
                theraphistSessionBO.deleteSessions();
                loadTable();
            }catch(Exception e) {
                e.printStackTrace();
        }
    }
    @FXML
    private void updateSession(){

        int id=Integer.parseInt(txtTherapySessionId.getText());
        LocalDate date=assignDate.getValue();
        PatientProgrammeDTO patientProgrammeDTO=cmbPatientProgramme.getSelectionModel().getSelectedItem();
        TheropistDTO theropistDTO=cmbTherapist.getSelectionModel().getSelectedItem();
        String note=txtNote.getText();
        if(txtTherapySessionId.getText().equals("")){
            new Alert(Alert.AlertType.ERROR, "Please Select a theraphy session id", ButtonType.OK).show();
        }
        else if(date == null){
            new Alert(Alert.AlertType.ERROR, "Please Select a Date", ButtonType.OK).show();
        } else if (cmbPatientProgramme.getValue() == null) {
            new Alert(Alert.AlertType.ERROR, "Please Select a patient Programme Details", ButtonType.OK).show();

        }else if (cmbTherapist.getValue() == null) {
            new Alert(Alert.AlertType.ERROR, "Please Select theraphist details", ButtonType.OK).show();

        } else if (note .equals("")) {
            new Alert(Alert.AlertType.ERROR, "Please write a note please", ButtonType.OK).show();


        }else{
            try{
                theraphistSessionBO.updateSession(new TheraphySessionDTO(id,patientProgrammeDTO,theropistDTO,date,note,Double.parseDouble(paymentBalance.getText())),patientProgrammeId);
                btnReset();
                loadTable();
                new Alert(Alert.AlertType.INFORMATION, "Session Updated", ButtonType.OK).show();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

    }
    @FXML
    private void searchSession(KeyEvent keyEvent) {

        if(keyEvent.getCode() == KeyCode.ENTER){
            int id=Integer.parseInt(txtTherapySessionId.getText());
            if(txtTherapySessionId.getText().equals("")){
                new Alert(Alert.AlertType.ERROR,"plese enter valid id").show();
            }else {
                try{
                    lk.orm_project01.dto.TheraphySessionDTO theraphySessionDTO =theraphistSessionBO.searchSession(id);
                    if(theraphySessionDTO!=null){
                        cmbPatientProgramme.setValue(theraphySessionDTO.getPatientProgrammeDTO());
                        cmbTherapist.setValue(theraphySessionDTO.getTherapistDTO());
                        assignDate.setValue(theraphySessionDTO.getDate());
                        txtNote.setText(theraphySessionDTO.getNote());
                        paymentBalance.setText(theraphySessionDTO.getPaymentBalance().toString());
                        patientProgrammeId=theraphySessionDTO.getPatientProgrammeDTO().getPatientProgrammeId();
                    }else {
                        new Alert(Alert.AlertType.ERROR,"Invalid Session ID",ButtonType.OK).show();
                    }


                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

        }
    }
    private void loadTable(){
        try{
            java.util.List<TherapySessionTM> therapySessionTMList =theraphistSessionBO.getAll();
            ObservableList<TherapySessionTM> observableTSList= FXCollections.observableArrayList();
            observableTSList.addAll(therapySessionTMList);
            tableTherapySessionProgramme.setItems(observableTSList);
            colSessionId.setCellValueFactory(new PropertyValueFactory<>("sessionId"));
            colPatientProgrammeId.setCellValueFactory(new PropertyValueFactory<>("patientProgrammeId"));
            colPatientName.setCellValueFactory(new PropertyValueFactory<>("patientName"));
            colTherapistName.setCellValueFactory(new PropertyValueFactory<>("therapiestName"));
            colAssignDate.setCellValueFactory(new PropertyValueFactory<>("date"));
            colNote.setCellValueFactory(new PropertyValueFactory<>("note"));
            programmeName.setCellValueFactory(new PropertyValueFactory<>("ProgrammeName"));
        }catch (Exception e){
            e.printStackTrace();
        }
    }
    @FXML
    private void btnReset(){
        txtTherapySessionId.setText("");
        paymentBalance.setText("");
        txtNote.setText("");
        assignDate.setValue(null);
        cmbPatientProgramme.getSelectionModel().clearSelection();
        cmbTherapist.getSelectionModel().clearSelection();

    }
}
