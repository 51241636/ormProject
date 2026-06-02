package lk.orm_project01.bo.impl;

import lk.orm_project01.bo.custom.PaymentBO;
import lk.orm_project01.dao.DAOFactory;
import lk.orm_project01.dao.custom.PaymentDAO;
import lk.orm_project01.dto.PaymentDTO;
import lk.orm_project01.entity.Payment;

import java.util.ArrayList;
import java.util.List;

public class PaymentBOImpl implements PaymentBO {
    PaymentDAO paymentDAO= (PaymentDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.PaymentDAO);

    @Override
    public List<PaymentDTO> getAllPayment() throws Exception {
        List<PaymentDTO> paymentDTOS=new ArrayList<PaymentDTO>();
        for(Payment payment :paymentDAO.getAll() ){
            paymentDTOS.add ( new PaymentDTO(payment.getPaymentId(),payment.getPatientProgramme().getPatientProgrammeId(),payment.getAmount(),payment.getDate(),payment.getName(),payment.getStatus(),payment.getPatientProgramme().getPatient().getName()));
        }

        return paymentDTOS;

    }
}
