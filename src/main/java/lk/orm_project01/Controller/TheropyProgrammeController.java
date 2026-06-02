package lk.orm_project01.Controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import lk.orm_project01.bo.BOFactory;
import lk.orm_project01.bo.custom.TheropyProgrammeBO;
import lk.orm_project01.dto.TheropyProgrammeDTO;

import java.net.URL;
import java.util.ResourceBundle;

public class TheropyProgrammeController implements Initializable {
    String numberRegex= "^[0-9]+$";
    private final TheropyProgrammeBO theropyProgrammeBO=(TheropyProgrammeBO) BOFactory.getInstance().getBO((BOFactory.BO.TheropyProgramme));
    @FXML
    private TextField txtProgrammeId;
    @FXML
    private TextField txtProgrammeName;
    @FXML
    private TextField txtDuration;
    @FXML
    private TextField txtFee;
    @FXML
    private TableView<TheropyProgrammeDTO> programmeTable;
    @FXML
    private TableColumn colProgrammeId;
    @FXML
    private TableColumn colProgrammeName;
    @FXML
    private TableColumn colDuration;
    @FXML
    private TableColumn colFee;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        try {
            loadTable();
        }catch (Exception e){
            e.printStackTrace();
        }

    }
    @FXML
    private void addProgramme() {
        String programmeName = txtProgrammeName.getText();
        String programmeDuration = txtDuration.getText();
        double programmeFee = Integer.parseInt(txtFee.getText());
        if(programmeName.equals("")){
           new Alert(Alert.AlertType.ERROR,"enter valid programme Name").show();
        }else if(programmeDuration.equals("")){
            new Alert(Alert.AlertType.ERROR,"enter valid programme Duration").show();
        }else if(programmeFee < 0){
            new Alert(Alert.AlertType.ERROR,"enter valid programme fee").show();
        }else {
            try{
                boolean result=theropyProgrammeBO.addProgramme(new TheropyProgrammeDTO(programmeName,programmeDuration,programmeFee));
                if (result){
                    new Alert(Alert.AlertType.INFORMATION,"programme added successfully").show();
                    loadTable();
                    btnReset();
                }
            }catch(Exception e){
                e.printStackTrace();
            }
        }



    }
    @FXML
    private void deleteProgramme() {
        int id=Integer.parseInt(txtProgrammeId.getText());
        String programmeName = txtProgrammeName.getText();
        String programmeDuration = txtDuration.getText();
        double programmeFee = Integer.parseInt(txtFee.getText());
        if(programmeName.equals("")){
            new Alert(Alert.AlertType.ERROR,"enter valid programme Name").show();
        }else if(programmeDuration.equals("")){
            new Alert(Alert.AlertType.ERROR,"enter valid programme Duration").show();
        }else if(programmeFee < 0){
            new Alert(Alert.AlertType.ERROR,"enter valid programme fee").show();
        } else if (!txtProgrammeId.getText().matches(numberRegex)) {
            new Alert(Alert.AlertType.ERROR,"enter valid programme Id").show();
        }else {
            try{
                TheropyProgrammeDTO theropyProgrammeDTO=new TheropyProgrammeDTO();
                theropyProgrammeDTO.setProgrammeId(id);
                theropyProgrammeDTO.setProgrammeName(programmeName);
                theropyProgrammeDTO.setDuration(programmeDuration);
                theropyProgrammeDTO.setFee(programmeFee);
                boolean result=theropyProgrammeBO.deleteProgramme(theropyProgrammeDTO);
                if (result){
                    new Alert(Alert.AlertType.INFORMATION,"programme deleted successfully").show();
                    loadTable();
                    btnReset();
                }
            }catch(Exception e){

            }
        }

    }
    @FXML
    private void updateProgramme() {
        int id=Integer.parseInt(txtProgrammeId.getText());
        String programmeName = txtProgrammeName.getText();
        String programmeDuration = txtDuration.getText();
        double programmeFee = Integer.parseInt(txtFee.getText());
        if(programmeName.equals("")){
            new Alert(Alert.AlertType.ERROR,"enter valid programme Name").show();
        }else if(programmeDuration.equals("")){
            new Alert(Alert.AlertType.ERROR,"enter valid programme Duration").show();
        }else if(programmeFee < 0){
            new Alert(Alert.AlertType.ERROR,"enter valid programme fee").show();
        } else if (!txtProgrammeId.getText().matches(numberRegex)) {
            new Alert(Alert.AlertType.ERROR,"enter valid programme Id").show();
        }else{
            try{
                boolean result=theropyProgrammeBO.updateProgramme(new TheropyProgrammeDTO(id,programmeName,programmeDuration,programmeFee,"Active"));
                if (result){
                    new Alert(Alert.AlertType.INFORMATION,"programme updated successfully").show();
                    loadTable();
                    btnReset();
                }
            }catch(Exception e){

            }
        }

    }
    @FXML
    private void searchProgramme(KeyEvent keyEvent) {
        if (keyEvent.getCode() == KeyCode.ENTER) {
            int id=Integer.parseInt(txtProgrammeId.getText());
            if(!txtProgrammeId.getText().matches(numberRegex)) {
                new Alert(Alert.AlertType.ERROR,"enter valid programme Id").show();
            }else {
                try{
                    lk.orm_project01.dto.TheropyProgrammeDTO theropyProgrammeDTO =theropyProgrammeBO.searchProgramme(id);
                    txtProgrammeName.setText(theropyProgrammeDTO.getProgrammeName());
                    txtDuration.setText(theropyProgrammeDTO.getDuration());
                    txtFee.setText(theropyProgrammeDTO.getFee()+"");

                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

        }
    }
    private void loadTable(){
       try{
           ObservableList<TheropyProgrammeDTO> patientDTOObservableList = FXCollections.observableList(theropyProgrammeBO.getAllTheropyProgramme());
           programmeTable.setItems(patientDTOObservableList);
           colProgrammeId.setCellValueFactory(new PropertyValueFactory<>("programmeId"));
           colProgrammeName.setCellValueFactory(new PropertyValueFactory<>("programmeName"));
           colDuration.setCellValueFactory(new PropertyValueFactory<>("duration"));
           colFee.setCellValueFactory(new PropertyValueFactory<>("fee"));
       }catch(Exception e){
           e.printStackTrace();
       }
    }
    @FXML
    private void btnReset(){

        txtProgrammeId.setText("");
        txtProgrammeName.setText("");
        txtDuration.setText("");
        txtFee.setText("");
    }
}
