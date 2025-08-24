package com.example.massage.service.mappers;

import com.example.massage.service.creationrequestDTO.CreationRequestClientDTO;
import com.example.massage.service.model.Client;
import com.example.massage.service.responseDTO.ResponseClientDTO;
import com.example.massage.service.updaterequestDTO.RequestClientDTO;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-16T13:33:48+0300",
    comments = "version: 1.6.3, compiler: javac, environment: Java 22.0.1 (Oracle Corporation)"
)
@Component
public class ClientMapperImpl extends ClientMapper {

    @Override
    public Client creationRequestClientDTOToClient(CreationRequestClientDTO clientDTO) {
        if ( clientDTO == null ) {
            return null;
        }

        Client.ClientBuilder client = Client.builder();

        client.name( clientDTO.getName() );
        client.email( clientDTO.getEmail() );
        client.password( clientDTO.getPassword() );
        client.phone( clientDTO.getPhone() );
        client.gender( clientDTO.getGender() );

        return client.build();
    }

    @Override
    public CreationRequestClientDTO clientToCreationRequestClientDTO(Client client) {
        if ( client == null ) {
            return null;
        }

        CreationRequestClientDTO creationRequestClientDTO = new CreationRequestClientDTO();

        return creationRequestClientDTO;
    }

    @Override
    public Client requestClientDTOToClient(RequestClientDTO clientDTO) {
        if ( clientDTO == null ) {
            return null;
        }

        Client.ClientBuilder client = Client.builder();

        client.appointments( mapAppointmentsIDsToAppointments( clientDTO.getAppointmentsIDs() ) );
        client.id( clientDTO.getId() );
        client.name( clientDTO.getName() );
        client.email( clientDTO.getEmail() );
        client.password( clientDTO.getPassword() );
        client.phone( clientDTO.getPhone() );
        client.gender( clientDTO.getGender() );
        client.notes( clientDTO.getNotes() );

        return client.build();
    }

    @Override
    public RequestClientDTO clientToRequestClientDTO(Client client) {
        if ( client == null ) {
            return null;
        }

        RequestClientDTO requestClientDTO = new RequestClientDTO();

        if ( requestClientDTO.getAppointmentsIDs() != null ) {
            List<Long> list = mapAppointmentsToAppointmentsIDs( client.getAppointments() );
            if ( list != null ) {
                requestClientDTO.getAppointmentsIDs().addAll( list );
            }
        }

        return requestClientDTO;
    }

    @Override
    public Client responseClientDTOToClient(ResponseClientDTO clientDTO) {
        if ( clientDTO == null ) {
            return null;
        }

        Client.ClientBuilder client = Client.builder();

        client.appointments( mapAppointmentsIDsToAppointments( clientDTO.getAppointmentsIDs() ) );
        client.role( mapStringToRole( clientDTO.getRole() ) );
        client.id( clientDTO.getId() );
        client.name( clientDTO.getName() );
        client.email( clientDTO.getEmail() );
        client.phone( clientDTO.getPhone() );
        client.gender( clientDTO.getGender() );
        client.notes( clientDTO.getNotes() );

        return client.build();
    }

    @Override
    public ResponseClientDTO clientToResponseClientDTO(Client client) {
        if ( client == null ) {
            return null;
        }

        ResponseClientDTO.ResponseClientDTOBuilder responseClientDTO = ResponseClientDTO.builder();

        responseClientDTO.appointmentsIDs( mapAppointmentsToAppointmentsIDs( client.getAppointments() ) );
        responseClientDTO.role( mapRoleToString( client.getRole() ) );
        responseClientDTO.id( client.getId() );
        responseClientDTO.name( client.getName() );
        responseClientDTO.email( client.getEmail() );
        responseClientDTO.phone( client.getPhone() );
        responseClientDTO.gender( client.getGender() );
        responseClientDTO.notes( client.getNotes() );

        return responseClientDTO.build();
    }
}
