package com.example.massage.service.mappers;

import com.example.massage.service.creationrequestDTO.CreationRequestAppointmentDTO;
import com.example.massage.service.model.Appointment;
import com.example.massage.service.responseDTO.ResponseAppointmentDTO;
import com.example.massage.service.updaterequestDTO.RequestAppointmentDTO;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-21T09:57:27+0300",
    comments = "version: 1.6.3, compiler: javac, environment: Java 22.0.1 (Oracle Corporation)"
)
@Component
public class AppointmentMapperImpl extends AppointmentMapper {

    @Override
    public Appointment creationRequestAppointmentDTOToAppointment(CreationRequestAppointmentDTO appointmentDTO) {
        if ( appointmentDTO == null ) {
            return null;
        }

        Appointment.AppointmentBuilder appointment = Appointment.builder();

        appointment.massage( mapMassageIDToMassage( appointmentDTO.getMassageID() ) );
        appointment.client( mapClientEmailToClient( appointmentDTO.getClientEmail() ) );
        appointment.admin( mapAdminEmailToAdmin( appointmentDTO.getAdminEmail() ) );
        appointment.cabinet( mapCabinetIDToCabinet( appointmentDTO.getCabinetID() ) );
        appointment.master( mapMasterEmailToMaster( appointmentDTO.getMasterEmail() ) );
        appointment.salon( mapSalonIdToSalon( appointmentDTO.getSalonID() ) );
        appointment.date( dateDTOToDate( appointmentDTO.getDateDTO() ) );
        appointment.time( timeDTOToTime( appointmentDTO.getTimeDTO() ) );
        appointment.totalAmount( appointmentDTO.getTotalAmount() );

        return appointment.build();
    }

    @Override
    public CreationRequestAppointmentDTO appointmentToCreationRequestAppointmentDTO(Appointment appointment) {
        if ( appointment == null ) {
            return null;
        }

        CreationRequestAppointmentDTO.CreationRequestAppointmentDTOBuilder creationRequestAppointmentDTO = CreationRequestAppointmentDTO.builder();

        creationRequestAppointmentDTO.massageID( mapMassageToMassageID( appointment.getMassage() ) );
        creationRequestAppointmentDTO.cabinetID( mapCabinetToCabinetID( appointment.getCabinet() ) );
        creationRequestAppointmentDTO.clientEmail( mapClientToClientEmail( appointment.getClient() ) );
        creationRequestAppointmentDTO.adminEmail( mapAdminToAdminEmail( appointment.getAdmin() ) );
        creationRequestAppointmentDTO.masterEmail( mapMasterToMasterEmail( appointment.getMaster() ) );
        creationRequestAppointmentDTO.salonID( mapSalonToSalonId( appointment.getSalon() ) );
        creationRequestAppointmentDTO.dateDTO( dateToDateDTO( appointment.getDate() ) );
        creationRequestAppointmentDTO.timeDTO( timeToTimeDTO( appointment.getTime() ) );
        creationRequestAppointmentDTO.totalAmount( appointment.getTotalAmount() );

        return creationRequestAppointmentDTO.build();
    }

    @Override
    public Appointment requestAppointmentDTOToAppointment(RequestAppointmentDTO appointmentDTO) {
        if ( appointmentDTO == null ) {
            return null;
        }

        Appointment.AppointmentBuilder appointment = Appointment.builder();

        appointment.payments( mapPaymentsIDsToPayments( appointmentDTO.getPaymentsIDs() ) );
        appointment.massage( mapMassageIDToMassage( appointmentDTO.getMassageID() ) );
        appointment.client( mapClientEmailToClient( appointmentDTO.getClientEmail() ) );
        appointment.admin( mapAdminEmailToAdmin( appointmentDTO.getAdminEmail() ) );
        if ( appointmentDTO.getCabinetID() != null ) {
            appointment.cabinet( mapCabinetIDToCabinet( appointmentDTO.getCabinetID().longValue() ) );
        }
        appointment.master( mapMasterEmailToMaster( appointmentDTO.getMasterEmail() ) );
        appointment.salon( mapSalonIdToSalon( appointmentDTO.getSalonID() ) );
        appointment.date( dateDTOToDate( appointmentDTO.getDateDTO() ) );
        appointment.time( timeDTOToTime( appointmentDTO.getTimeDTO() ) );
        appointment.id( appointmentDTO.getId() );
        appointment.totalAmount( appointmentDTO.getTotalAmount() );

        return appointment.build();
    }

    @Override
    public RequestAppointmentDTO appoinymentToRequestAppointmentDTO(Appointment appointment) {
        if ( appointment == null ) {
            return null;
        }

        RequestAppointmentDTO.RequestAppointmentDTOBuilder requestAppointmentDTO = RequestAppointmentDTO.builder();

        requestAppointmentDTO.paymentsIDs( mapPaymentsToPaymentsIDs( appointment.getPayments() ) );
        requestAppointmentDTO.massageID( mapMassageToMassageID( appointment.getMassage() ) );
        if ( appointment.getCabinet() != null ) {
            requestAppointmentDTO.cabinetID( mapCabinetToCabinetID( appointment.getCabinet() ).intValue() );
        }
        requestAppointmentDTO.clientEmail( mapClientToClientEmail( appointment.getClient() ) );
        requestAppointmentDTO.adminEmail( mapAdminToAdminEmail( appointment.getAdmin() ) );
        requestAppointmentDTO.masterEmail( mapMasterToMasterEmail( appointment.getMaster() ) );
        requestAppointmentDTO.salonID( mapSalonToSalonId( appointment.getSalon() ) );
        requestAppointmentDTO.dateDTO( dateToDateDTO( appointment.getDate() ) );
        requestAppointmentDTO.timeDTO( timeToTimeDTO( appointment.getTime() ) );
        requestAppointmentDTO.id( appointment.getId() );
        requestAppointmentDTO.status( mapStatusToString( appointment.getStatus() ) );
        requestAppointmentDTO.totalAmount( appointment.getTotalAmount() );

        return requestAppointmentDTO.build();
    }

    @Override
    public Appointment responseAppoitnmentDTOToAppointment(ResponseAppointmentDTO appointmentDTO) {
        if ( appointmentDTO == null ) {
            return null;
        }

        Appointment.AppointmentBuilder appointment = Appointment.builder();

        appointment.payments( mapPaymentsIDsToPayments( appointmentDTO.getPaymentsIDs() ) );
        appointment.massage( mapMassageNameToMassage( appointmentDTO.getMassageName() ) );
        appointment.client( mapClientEmailToClient( appointmentDTO.getClientEmail() ) );
        appointment.admin( mapAdminEmailToAdmin( appointmentDTO.getAdminEmail() ) );
        if ( appointmentDTO.getCabinetID() != null ) {
            appointment.cabinet( mapCabinetIDToCabinet( appointmentDTO.getCabinetID().longValue() ) );
        }
        appointment.master( mapMasterEmailToMaster( appointmentDTO.getMasterEmail() ) );
        appointment.salon( mapSalonIdToSalon( appointmentDTO.getSalonID() ) );
        appointment.date( dateDTOToDate( appointmentDTO.getDateDTO() ) );
        appointment.time( timeDTOToTime( appointmentDTO.getTimeDTO() ) );
        appointment.id( appointmentDTO.getId() );
        appointment.totalAmount( appointmentDTO.getTotalAmount() );

        return appointment.build();
    }

    @Override
    public ResponseAppointmentDTO appointmentToResponseAppointmentDTO(Appointment appointment) {
        if ( appointment == null ) {
            return null;
        }

        ResponseAppointmentDTO.ResponseAppointmentDTOBuilder responseAppointmentDTO = ResponseAppointmentDTO.builder();

        responseAppointmentDTO.paymentsIDs( mapPaymentsToPaymentsIDs( appointment.getPayments() ) );
        responseAppointmentDTO.massageName( mapMassageToMassageName( appointment.getMassage() ) );
        if ( appointment.getCabinet() != null ) {
            responseAppointmentDTO.cabinetID( mapCabinetToCabinetID( appointment.getCabinet() ).intValue() );
        }
        responseAppointmentDTO.clientEmail( mapClientToClientEmail( appointment.getClient() ) );
        responseAppointmentDTO.adminEmail( mapAdminToAdminEmail( appointment.getAdmin() ) );
        responseAppointmentDTO.masterEmail( mapMasterToMasterEmail( appointment.getMaster() ) );
        responseAppointmentDTO.salonID( mapSalonToSalonId( appointment.getSalon() ) );
        responseAppointmentDTO.dateDTO( dateToDateDTO( appointment.getDate() ) );
        responseAppointmentDTO.timeDTO( timeToTimeDTO( appointment.getTime() ) );
        responseAppointmentDTO.id( appointment.getId() );
        responseAppointmentDTO.status( mapStatusToString( appointment.getStatus() ) );
        responseAppointmentDTO.totalAmount( appointment.getTotalAmount() );

        return responseAppointmentDTO.build();
    }
}
