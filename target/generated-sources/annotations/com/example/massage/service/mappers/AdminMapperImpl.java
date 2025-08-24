package com.example.massage.service.mappers;

import com.example.massage.service.creationrequestDTO.CreationRequestAdminDTO;
import com.example.massage.service.model.Admin;
import com.example.massage.service.responseDTO.ResponseAdminDTO;
import com.example.massage.service.updaterequestDTO.RequestAdminDTO;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-16T13:33:47+0300",
    comments = "version: 1.6.3, compiler: javac, environment: Java 22.0.1 (Oracle Corporation)"
)
@Component
public class AdminMapperImpl extends AdminMapper {

    @Override
    public Admin creationRequestAdminDTOToAdmin(CreationRequestAdminDTO adminDTO) {
        if ( adminDTO == null ) {
            return null;
        }

        Admin.AdminBuilder admin = Admin.adminBuilder();

        admin.name( adminDTO.getName() );
        admin.email( adminDTO.getEmail() );
        admin.password( adminDTO.getPassword() );
        admin.phone( adminDTO.getPhone() );
        admin.gender( adminDTO.getGender() );
        admin.whatsApp( adminDTO.getWhatsApp() );

        return admin.build();
    }

    @Override
    public CreationRequestAdminDTO adminToCreationRequestAdminDTO(Admin admin) {
        if ( admin == null ) {
            return null;
        }

        CreationRequestAdminDTO.CreationRequestAdminDTOBuilder creationRequestAdminDTO = CreationRequestAdminDTO.builder();

        creationRequestAdminDTO.name( admin.getName() );
        creationRequestAdminDTO.email( admin.getEmail() );
        creationRequestAdminDTO.password( admin.getPassword() );
        creationRequestAdminDTO.phone( admin.getPhone() );
        creationRequestAdminDTO.gender( admin.getGender() );
        creationRequestAdminDTO.whatsApp( admin.getWhatsApp() );

        return creationRequestAdminDTO.build();
    }

    @Override
    public Admin requestAdminDTOToAdmin(RequestAdminDTO adminDTO) {
        if ( adminDTO == null ) {
            return null;
        }

        Admin.AdminBuilder admin = Admin.adminBuilder();

        admin.appointments( mapAppointmentsIDToAppointments( adminDTO.getAppointmentsIDs() ) );
        admin.id( adminDTO.getId() );
        admin.name( adminDTO.getName() );
        admin.email( adminDTO.getEmail() );
        admin.password( adminDTO.getPassword() );
        admin.phone( adminDTO.getPhone() );
        admin.whatsApp( adminDTO.getWhatsApp() );

        return admin.build();
    }

    @Override
    public RequestAdminDTO adminToRequestAdminDTO(Admin admin) {
        if ( admin == null ) {
            return null;
        }

        RequestAdminDTO requestAdminDTO = new RequestAdminDTO();

        if ( requestAdminDTO.getAppointmentsIDs() != null ) {
            List<Long> list = mapAppointmentsToAppointmentsIDs( admin.getAppointments() );
            if ( list != null ) {
                requestAdminDTO.getAppointmentsIDs().addAll( list );
            }
        }

        return requestAdminDTO;
    }

    @Override
    public Admin responseAdminDTOToAdmin(ResponseAdminDTO adminDTO) {
        if ( adminDTO == null ) {
            return null;
        }

        Admin.AdminBuilder admin = Admin.adminBuilder();

        admin.appointments( mapAppointmentsIDToAppointments( adminDTO.getAppointmentsIDs() ) );
        admin.role( mapStringToRole( adminDTO.getRole() ) );
        admin.id( adminDTO.getId() );
        admin.name( adminDTO.getName() );
        admin.email( adminDTO.getEmail() );
        admin.phone( adminDTO.getPhone() );
        admin.whatsApp( adminDTO.getWhatsApp() );

        return admin.build();
    }

    @Override
    public ResponseAdminDTO adminToResponseAdminDTO(Admin admin) {
        if ( admin == null ) {
            return null;
        }

        ResponseAdminDTO.ResponseAdminDTOBuilder responseAdminDTO = ResponseAdminDTO.builder();

        responseAdminDTO.appointmentsIDs( mapAppointmentsToAppointmentsIDs( admin.getAppointments() ) );
        responseAdminDTO.role( mapRoleToString( admin.getRole() ) );
        responseAdminDTO.id( admin.getId() );
        responseAdminDTO.name( admin.getName() );
        responseAdminDTO.email( admin.getEmail() );
        responseAdminDTO.phone( admin.getPhone() );
        responseAdminDTO.whatsApp( admin.getWhatsApp() );

        return responseAdminDTO.build();
    }
}
