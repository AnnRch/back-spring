package com.example.massage.service.mappers;

import com.example.massage.service.creationrequestDTO.CreationRequestCabinetDTO;
import com.example.massage.service.model.Cabinet;
import com.example.massage.service.responseDTO.ResponseCabinetDTO;
import com.example.massage.service.updaterequestDTO.RequestCabinetDTO;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-16T13:33:48+0300",
    comments = "version: 1.6.3, compiler: javac, environment: Java 22.0.1 (Oracle Corporation)"
)
@Component
public class CabinetMapperImpl extends CabinetMapper {

    @Override
    public Cabinet creationRequestCabinetDTOToCabinet(CreationRequestCabinetDTO cabinetDTO) {
        if ( cabinetDTO == null ) {
            return null;
        }

        Cabinet.CabinetBuilder cabinet = Cabinet.builder();

        cabinet.salon( mapSalonIdToSalon( cabinetDTO.getSalonID() ) );
        cabinet.number( cabinetDTO.getNumber() );
        cabinet.bedSize( cabinetDTO.getBedSize() );

        return cabinet.build();
    }

    @Override
    public CreationRequestCabinetDTO cabinetToCreationRequestCabinetDTO(Cabinet cabinet) {
        if ( cabinet == null ) {
            return null;
        }

        CreationRequestCabinetDTO.CreationRequestCabinetDTOBuilder creationRequestCabinetDTO = CreationRequestCabinetDTO.builder();

        creationRequestCabinetDTO.salonID( mapSalonToSalonID( cabinet.getSalon() ) );
        creationRequestCabinetDTO.number( cabinet.getNumber() );
        creationRequestCabinetDTO.bedSize( cabinet.getBedSize() );

        return creationRequestCabinetDTO.build();
    }

    @Override
    public Cabinet requestCabinetDTOToCabinet(RequestCabinetDTO cabinetDTO) {
        if ( cabinetDTO == null ) {
            return null;
        }

        Cabinet.CabinetBuilder cabinet = Cabinet.builder();

        cabinet.salon( mapSalonIdToSalon( cabinetDTO.getSalonID() ) );
        cabinet.appointments( mapAppointmentsIDsToAppointments( cabinetDTO.getAppointmentsIDs() ) );
        cabinet.id( cabinetDTO.getId() );
        cabinet.number( cabinetDTO.getNumber() );
        cabinet.bedSize( cabinetDTO.getBedSize() );

        return cabinet.build();
    }

    @Override
    public RequestCabinetDTO cabinetToRequestCabinetDTO(Cabinet cabinet) {
        if ( cabinet == null ) {
            return null;
        }

        RequestCabinetDTO.RequestCabinetDTOBuilder requestCabinetDTO = RequestCabinetDTO.builder();

        requestCabinetDTO.salonID( mapSalonToSalonID( cabinet.getSalon() ) );
        requestCabinetDTO.appointmentsIDs( mapAppointmentsToAppointmentsIDs( cabinet.getAppointments() ) );
        requestCabinetDTO.id( cabinet.getId() );
        requestCabinetDTO.number( cabinet.getNumber() );
        requestCabinetDTO.bedSize( cabinet.getBedSize() );

        return requestCabinetDTO.build();
    }

    @Override
    public Cabinet reponseCabinetDTOToCabinet(ResponseCabinetDTO cabinetDTO) {
        if ( cabinetDTO == null ) {
            return null;
        }

        Cabinet.CabinetBuilder cabinet = Cabinet.builder();

        cabinet.salon( mapSalonIdToSalon( cabinetDTO.getSalonID() ) );
        cabinet.appointments( mapAppointmentsIDsToAppointments( cabinetDTO.getAppointmentsIDs() ) );
        cabinet.id( cabinetDTO.getId() );
        cabinet.number( cabinetDTO.getNumber() );
        cabinet.bedSize( cabinetDTO.getBedSize() );

        return cabinet.build();
    }

    @Override
    public ResponseCabinetDTO cabinetToResponseCabinetDTO(Cabinet cabinet) {
        if ( cabinet == null ) {
            return null;
        }

        ResponseCabinetDTO.ResponseCabinetDTOBuilder responseCabinetDTO = ResponseCabinetDTO.builder();

        responseCabinetDTO.salonID( mapSalonToSalonID( cabinet.getSalon() ) );
        responseCabinetDTO.appointmentsIDs( mapAppointmentsToAppointmentsIDs( cabinet.getAppointments() ) );
        responseCabinetDTO.id( cabinet.getId() );
        responseCabinetDTO.number( cabinet.getNumber() );
        responseCabinetDTO.bedSize( cabinet.getBedSize() );

        return responseCabinetDTO.build();
    }
}
