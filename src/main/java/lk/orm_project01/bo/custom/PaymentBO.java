package lk.orm_project01.bo.custom;

import lk.orm_project01.dto.PaymentDTO;

import java.util.List;

public interface PaymentBO extends SuperBO {
    List<PaymentDTO> getAllPayment()throws Exception;
}
