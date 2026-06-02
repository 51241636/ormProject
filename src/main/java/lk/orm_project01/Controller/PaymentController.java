package lk.orm_project01.Controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import lk.orm_project01.bo.BOFactory;
import lk.orm_project01.bo.custom.PaymentBO;
import lk.orm_project01.dto.PaymentDTO;

import java.net.URL;
import java.util.ResourceBundle;

public class PaymentController implements Initializable {


    private final PaymentBO paymentBO= (PaymentBO) BOFactory.getInstance().getBO(BOFactory.BO.PaymentBO);
    @FXML
    private TableView<PaymentDTO> paymentTable;
    @FXML
    private TableColumn colPaymentId;
    @FXML
    private TableColumn PaymentProgrammeId;
    @FXML
    private TableColumn colAmount;

    @FXML
    private TableColumn colDate;
    @FXML
    private TableColumn colStatus;

    @FXML
    private TableColumn patientName;
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
      try{
          java.util.List<PaymentDTO> paymentList=paymentBO.getAllPayment();
          ObservableList<PaymentDTO> paymnetObservableList = FXCollections.observableList(paymentList);
          paymentTable.setItems(paymnetObservableList);
          colPaymentId.setCellValueFactory(new PropertyValueFactory<>("paymentId"));
          PaymentProgrammeId.setCellValueFactory(new PropertyValueFactory<>("paymentProgrammeId"));
          colAmount.setCellValueFactory(new PropertyValueFactory<>("amount"));
          colDate.setCellValueFactory(new PropertyValueFactory<>("date"));
          patientName.setCellValueFactory(new PropertyValueFactory<>("patientName"));
          colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

//          co


//          for (PaymentDTO paymentDTO:paymentBO.getAllPayment()){
//              System.out.println(paymentDTO.getPatientName());
//          }
      }catch(Exception e){
          e.printStackTrace();
      }
    }
}
