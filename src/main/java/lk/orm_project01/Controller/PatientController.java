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
import lk.orm_project01.bo.custom.PatientBO;
import lk.orm_project01.bo.custom.TheropyProgrammeBO;
import lk.orm_project01.dto.PatientDTO;
import lk.orm_project01.dto.TheropyProgrammeDTO;

import java.net.URL;
import java.util.ResourceBundle;

public class PatientController implements Initializable {
    String phoneRegex="^(\\\\+94|0)?7[0-9]{8}$";
    String ageRegex= "^[0-9]+$";
    @FXML
    private TextField txtPatientId;
    @FXML
    private TextField txtPatientName;
    @FXML
    private TextField txtPatientNumber;
    @FXML
    private TextField medicalHistory;
    @FXML
    private TextField txtAge;
    @FXML
    private ComboBox<TheropyProgrammeDTO> theropyProgramme;
    @FXML
    private TextField downPayment;
    @FXML
    private TableView<PatientDTO> patientTable;
    @FXML
    private TableColumn colPatientId;
    @FXML
    private TableColumn colPatientName;
    @FXML
    private TableColumn colAge;

    @FXML
    private TableColumn colContact;
    @FXML
    private TableColumn colMedicalHistory;
    @FXML
    private TableColumn ProgrameName;
    private final TheropyProgrammeBO theropyProgrammeBO=(TheropyProgrammeBO) BOFactory.getInstance().getBO((BOFactory.BO.TheropyProgramme));

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
       try{
           loadTable();

       }catch (Exception e){
           e.printStackTrace();
       }
    }

    private final PatientBO patientBO= (PatientBO) BOFactory.getInstance().getBO(BOFactory.BO.PATIENTBO);

    @FXML
    private void addPatient(){
       String patientName=txtPatientName.getText().trim();
       String patientNumber=txtPatientNumber.getText();
       String medicalHis=medicalHistory.getText();
       String age=txtAge.getText();
       int programmeId=theropyProgramme.getSelectionModel().getSelectedItem().getProgrammeId();
       java.lang.String downPaymentText =downPayment.getText();
       double downPayment=Integer.parseInt(downPaymentText);
       if (patientName.equals("")){
           new Alert(Alert.AlertType.ERROR,"Please enter patient name").show();
       }else if (!patientNumber.matches(phoneRegex)){
           new Alert(Alert.AlertType.ERROR,"Please enter valid patient Contact Number").show();
       }else if (medicalHis.equals("")){
           new Alert(Alert.AlertType.ERROR,"Please enter medical History").show();
       }else if (!age.matches(ageRegex)){
           new Alert(Alert.AlertType.ERROR,"Please enter valid age").show();
       } else if (theropyProgramme.getSelectionModel().getSelectedItem().equals(null)) {
           new Alert(Alert.AlertType.ERROR,"Please Select Programme").show();
       }else if(downPayment==0){
           new Alert(Alert.AlertType.ERROR,"must paid downPayment").show();
       }else{
           try{
               if(downPayment<=theropyProgramme.getSelectionModel().getSelectedItem().getFee()){
                   boolean value=patientBO.addPatient(new PatientDTO(patientName,age,patientNumber,medicalHis,programmeId,downPayment,"Active"));
                   if(value){
                       new Alert(Alert.AlertType.INFORMATION,"Patient added successfully").show();
                       btnReset();
                       loadTable();
                   }
               }else {
                   new Alert(Alert.AlertType.ERROR,"please input invalid fee",ButtonType.OK).show();
               }
           } catch (Exception e) {
               e.printStackTrace();
           }
       }

    }
    @FXML
    private void updatePatient(){
        int id=Integer.parseInt(txtPatientId.getText());
        String patientName=txtPatientName.getText().trim();
        String patientNumber=txtPatientNumber.getText();
        String medicalHis=medicalHistory.getText();
        String age=txtAge.getText();

        if (patientName.equals("")){
            new Alert(Alert.AlertType.ERROR,"Please enter patient name").show();
        }else if (!patientNumber.matches(phoneRegex)){
            new Alert(Alert.AlertType.ERROR,"Please enter valid patient Contact Number").show();
        }else if (medicalHis.equals("")){
            new Alert(Alert.AlertType.ERROR,"Please enter medical History").show();
        }else if (!age.matches(ageRegex)){
            new Alert(Alert.AlertType.ERROR,"Please enter valid age").show();
        } else if (theropyProgramme.getSelectionModel().getSelectedItem()==(null)) {
            new Alert(Alert.AlertType.ERROR,"Please Select Programme").show();
        }else {
            try{
                   boolean result= patientBO.updatePatient(new PatientDTO(id,patientName,age,patientNumber,medicalHis,0,0,"Active",null));
                    if (result){
                        new Alert(Alert.AlertType.INFORMATION,"Patient updated successfully").show();
                        loadTable();
                        btnReset();
                    }


            }catch (Exception e){
                e.printStackTrace();
            }
        }




    }
    @FXML
    private void deletePatient(){
        int id=Integer.parseInt(txtPatientId.getText());
        String patientName=txtPatientName.getText().trim();
        String patientNumber=txtPatientNumber.getText();
        String medicalHis=medicalHistory.getText();
        String age=txtAge.getText();


        PatientDTO patientDTO=new PatientDTO();
        patientDTO.setPatientId(id);
        patientDTO.setName(patientName);
        patientDTO.setAge(age);
        patientDTO.setMedicalHistory(medicalHis);
        patientDTO.setContact(patientNumber);
        try{
            boolean result=patientBO.deletePatient(patientDTO);
            if (result){
                new Alert(Alert.AlertType.INFORMATION,"Patient deleted successfully").show();
                loadTable();
                btnReset();
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    @FXML
    private void searchPatient(KeyEvent event){

        if(event.getCode() == KeyCode.ENTER){
            String patientId=txtPatientId.getText();
            try{
                if(!patientId.equals("") && patientId.matches(ageRegex)){
                    lk.orm_project01.dto.PatientDTO patient =patientBO.searchPatient(Integer.parseInt(patientId));
                    if(patient!=null){
                        txtPatientName.setText(patient.getName());
                        txtPatientNumber.setText(patient.getContact());
                        medicalHistory.setText(patient.getMedicalHistory());
                        txtAge.setText(patient.getAge());
                        downPayment.setText(patient.getDownPayment()+"");
                        theropyProgramme.setValue(patient.getTheropyProgrammeDTO());
                        theropyProgramme.setDisable(true);
                        downPayment.setDisable(true);
                    }else {
                        new Alert(Alert.AlertType.ERROR,"Invalid patientId",ButtonType.OK).show();
                    }

                }else {
                    new  Alert(Alert.AlertType.ERROR,"Enter valid patient id").show();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

        }
    }
    @FXML
    private void btnReset(){
        txtPatientName.setText("");
        txtPatientNumber.setText("");
        medicalHistory.setText("");
        txtAge.setText("");
        downPayment.setText("");
        theropyProgramme.getSelectionModel().clearSelection();
        theropyProgramme.setDisable(false);
        downPayment.setDisable(false);
    }
    private  void loadTable(){
        try {
            java.util.List<TheropyProgrammeDTO> theropyProgrammeList =theropyProgrammeBO.getAllTheropyProgramme();
            ObservableList<TheropyProgrammeDTO> observableOdList= FXCollections.observableArrayList();
            observableOdList.addAll(theropyProgrammeList);
            theropyProgramme.setItems(observableOdList);


            ObservableList<PatientDTO> patientDTOObservableList = FXCollections.observableList(patientBO.getAllPatient());
            patientTable.setItems(patientDTOObservableList);
            colPatientId.setCellValueFactory(new PropertyValueFactory<>("patientId"));
            colPatientName.setCellValueFactory(new PropertyValueFactory<>("name"));
            colAge.setCellValueFactory(new PropertyValueFactory<>("age"));
            colContact.setCellValueFactory(new PropertyValueFactory<>("contact"));
            colMedicalHistory.setCellValueFactory(new PropertyValueFactory<>("medicalHistory"));
            ProgrameName.setCellValueFactory(new PropertyValueFactory<>("medicalHistory"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
