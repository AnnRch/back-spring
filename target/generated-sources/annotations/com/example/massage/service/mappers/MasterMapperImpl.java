package com.example.massage.service.mappers;

import com.example.massage.service.creationrequestDTO.CreationMasterDTO;
import com.example.massage.service.model.Master;
import com.example.massage.service.responseDTO.ResponseMasterDTO;
import com.example.massage.service.updaterequestDTO.RequestMasterDTO;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-16T13:33:48+0300",
    comments = "version: 1.6.3, compiler: javac, environment: Java 22.0.1 (Oracle Corporation)"
)
@Component
public class MasterMapperImpl extends MasterMapper {

    @Override
    public Master creationRequestDTOToMaster(CreationMasterDTO masterDTO) {
        if ( masterDTO == null ) {
            return null;
        }

        Master.MasterBuilder master = Master.builder();

        master.name( masterDTO.getName() );
        master.email( masterDTO.getEmail() );
        master.password( masterDTO.getPassword() );
        master.phone( masterDTO.getPhone() );
        master.gender( masterDTO.getGender() );

        return master.build();
    }

    @Override
    public CreationMasterDTO masterToCreationRequestMasterDTO(Master master) {
        if ( master == null ) {
            return null;
        }

        CreationMasterDTO creationMasterDTO = new CreationMasterDTO();

        return creationMasterDTO;
    }

    @Override
    public Master requestMasterDTOToMaster(RequestMasterDTO masterDTO) {
        if ( masterDTO == null ) {
            return null;
        }

        Master.MasterBuilder master = Master.builder();

        master.massages( mapMassagesIDsToMassages( masterDTO.getMassagesIDs() ) );
        master.appointments( mapAppointmentsIDsToAppointments( masterDTO.getAppointmentsIDs() ) );
        master.id( masterDTO.getId() );
        master.name( masterDTO.getName() );
        master.email( masterDTO.getEmail() );
        master.password( masterDTO.getPassword() );
        master.phone( masterDTO.getPhone() );
        master.gender( masterDTO.getGender() );

        return master.build();
    }

    @Override
    public RequestMasterDTO masterToRequestMasterDTO(Master master) {
        if ( master == null ) {
            return null;
        }

        RequestMasterDTO requestMasterDTO = new RequestMasterDTO();

        if ( requestMasterDTO.getMassagesIDs() != null ) {
            List<Long> list = mapMassagesToMassagesIDs( master.getMassages() );
            if ( list != null ) {
                requestMasterDTO.getMassagesIDs().addAll( list );
            }
        }
        if ( requestMasterDTO.getAppointmentsIDs() != null ) {
            List<Long> list1 = mapAppointmentsToAppointmentsIDs( master.getAppointments() );
            if ( list1 != null ) {
                requestMasterDTO.getAppointmentsIDs().addAll( list1 );
            }
        }

        return requestMasterDTO;
    }

    @Override
    public Master responseMasterDTOToMaster(ResponseMasterDTO masterDTO) {
        if ( masterDTO == null ) {
            return null;
        }

        Master.MasterBuilder master = Master.builder();

        master.massages( mapMassagesNamesToMassages( masterDTO.getMassagesNames() ) );
        master.appointments( mapAppointmentsIDsToAppointments( masterDTO.getAppointmentsIDs() ) );
        master.role( mapStringToRole( masterDTO.getRole() ) );
        master.id( masterDTO.getId() );
        master.name( masterDTO.getName() );
        master.email( masterDTO.getEmail() );
        master.phone( masterDTO.getPhone() );
        master.gender( masterDTO.getGender() );

        return master.build();
    }

    @Override
    public ResponseMasterDTO masterToResponseMasterDTO(Master master) {
        if ( master == null ) {
            return null;
        }

        ResponseMasterDTO.ResponseMasterDTOBuilder responseMasterDTO = ResponseMasterDTO.builder();

        responseMasterDTO.massagesNames( mapMassagesToMassagesNames( master.getMassages() ) );
        responseMasterDTO.appointmentsIDs( mapAppointmentsToAppointmentsIDs( master.getAppointments() ) );
        responseMasterDTO.role( mapRoleToString( master.getRole() ) );
        responseMasterDTO.id( master.getId() );
        responseMasterDTO.name( master.getName() );
        responseMasterDTO.email( master.getEmail() );
        responseMasterDTO.phone( master.getPhone() );
        responseMasterDTO.gender( master.getGender() );

        return responseMasterDTO.build();
    }
}
