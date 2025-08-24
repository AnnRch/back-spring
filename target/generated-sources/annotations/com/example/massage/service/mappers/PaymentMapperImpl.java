package com.example.massage.service.mappers;

import com.example.massage.service.creationrequestDTO.CreationPaymentDTO;
import com.example.massage.service.model.Payment;
import com.example.massage.service.responseDTO.ResponsePaymentDTO;
import com.example.massage.service.updaterequestDTO.RequestPaymentDTO;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-16T13:33:48+0300",
    comments = "version: 1.6.3, compiler: javac, environment: Java 22.0.1 (Oracle Corporation)"
)
@Component
public class PaymentMapperImpl extends PaymentMapper {

    @Override
    public Payment creationRequestPaymentDTOToPayment(CreationPaymentDTO paymentDTO) {
        if ( paymentDTO == null ) {
            return null;
        }

        Payment.PaymentBuilder payment = Payment.builder();

        payment.appointment( mapAppointmentIdToAppointment( paymentDTO.getAppointmentId() ) );
        payment.method( paymentDTO.getMethod() );
        payment.amount( paymentDTO.getAmount() );
        payment.date( paymentDTO.getDate() );
        payment.time( paymentDTO.getTime() );

        return payment.build();
    }

    @Override
    public CreationPaymentDTO paymentToCreationRequestPaymentDTO(Payment payment) {
        if ( payment == null ) {
            return null;
        }

        CreationPaymentDTO.CreationPaymentDTOBuilder creationPaymentDTO = CreationPaymentDTO.builder();

        creationPaymentDTO.appointmentId( mapAppointmentToAppointmentId( payment.getAppointment() ) );
        creationPaymentDTO.method( payment.getMethod() );
        creationPaymentDTO.amount( payment.getAmount() );
        creationPaymentDTO.date( payment.getDate() );
        creationPaymentDTO.time( payment.getTime() );

        return creationPaymentDTO.build();
    }

    @Override
    public Payment requestPaymentDTOToPayment(RequestPaymentDTO paymentDTO) {
        if ( paymentDTO == null ) {
            return null;
        }

        Payment.PaymentBuilder payment = Payment.builder();

        payment.appointment( mapAppointmentIdToAppointment( paymentDTO.getAppointmentId() ) );
        payment.id( paymentDTO.getId() );
        payment.method( paymentDTO.getMethod() );
        payment.amount( paymentDTO.getAmount() );
        payment.date( paymentDTO.getDate() );
        payment.time( paymentDTO.getTime() );

        return payment.build();
    }

    @Override
    public RequestPaymentDTO paymentToRequestPaymentDTO(Payment payment) {
        if ( payment == null ) {
            return null;
        }

        RequestPaymentDTO.RequestPaymentDTOBuilder requestPaymentDTO = RequestPaymentDTO.builder();

        requestPaymentDTO.appointmentId( mapAppointmentToAppointmentId( payment.getAppointment() ) );
        requestPaymentDTO.id( payment.getId() );
        requestPaymentDTO.method( payment.getMethod() );
        requestPaymentDTO.amount( payment.getAmount() );
        requestPaymentDTO.date( payment.getDate() );
        requestPaymentDTO.time( payment.getTime() );

        return requestPaymentDTO.build();
    }

    @Override
    public Payment responsePaymentDTOToPayment(ResponsePaymentDTO paymentDTO) {
        if ( paymentDTO == null ) {
            return null;
        }

        Payment.PaymentBuilder payment = Payment.builder();

        payment.appointment( mapAppointmentIdToAppointment( paymentDTO.getAppointmentId() ) );
        payment.id( paymentDTO.getId() );
        payment.method( paymentDTO.getMethod() );
        payment.amount( paymentDTO.getAmount() );
        payment.date( paymentDTO.getDate() );
        payment.time( paymentDTO.getTime() );

        return payment.build();
    }

    @Override
    public ResponsePaymentDTO paymentToResponsePaymentDTO(Payment payment) {
        if ( payment == null ) {
            return null;
        }

        ResponsePaymentDTO.ResponsePaymentDTOBuilder responsePaymentDTO = ResponsePaymentDTO.builder();

        responsePaymentDTO.appointmentId( mapAppointmentToAppointmentId( payment.getAppointment() ) );
        responsePaymentDTO.id( payment.getId() );
        responsePaymentDTO.method( payment.getMethod() );
        responsePaymentDTO.amount( payment.getAmount() );
        responsePaymentDTO.date( payment.getDate() );
        responsePaymentDTO.time( payment.getTime() );

        return responsePaymentDTO.build();
    }
}
