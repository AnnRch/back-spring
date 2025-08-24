package com.example.massage.service.mappers;

import com.example.massage.service.creationrequestDTO.CreationSalonDTO;
import com.example.massage.service.model.Address;
import com.example.massage.service.model.Salon;
import com.example.massage.service.responseDTO.ResponseSalonDTO;
import com.example.massage.service.updaterequestDTO.RequestSalonDTO;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-18T11:01:10+0300",
    comments = "version: 1.6.3, compiler: javac, environment: Java 22.0.1 (Oracle Corporation)"
)
@Component
public class SalonMapperImpl extends SalonMapper {

    @Override
    public Salon creationRequestSalonDTOToSalon(CreationSalonDTO salonDTO) {
        if ( salonDTO == null ) {
            return null;
        }

        Salon.SalonBuilder salon = Salon.builder();

        salon.address( creationSalonDTOToAddress( salonDTO ) );
        salon.name( salonDTO.getName() );
        salon.openTime( salonDTO.getOpenTime() );
        salon.closedTime( salonDTO.getClosedTime() );

        return salon.build();
    }

    @Override
    public CreationSalonDTO salonToCreationRequestSalonDTO(Salon salon) {
        if ( salon == null ) {
            return null;
        }

        CreationSalonDTO.CreationSalonDTOBuilder creationSalonDTO = CreationSalonDTO.builder();

        creationSalonDTO.city( salonAddressCity( salon ) );
        creationSalonDTO.street( salonAddressStreet( salon ) );
        creationSalonDTO.number( salonAddressNumber( salon ) );
        creationSalonDTO.name( salon.getName() );
        creationSalonDTO.openTime( salon.getOpenTime() );
        creationSalonDTO.closedTime( salon.getClosedTime() );

        return creationSalonDTO.build();
    }

    @Override
    public Salon requestSalonDTOToSalon(RequestSalonDTO salonDTO) {
        if ( salonDTO == null ) {
            return null;
        }

        Salon.SalonBuilder salon = Salon.builder();

        salon.address( requestSalonDTOToAddress( salonDTO ) );
        salon.cabinets( mapCabinetsIDsToCabinets( salonDTO.getCabinetsIDs() ) );
        salon.masters( mapMastersIDsToMasters( salonDTO.getMastersIDs() ) );
        salon.appointments( mapAppointmentsIDsToAppointments( salonDTO.getAppointmentsIDs() ) );
        salon.openTime( mapOpenTimeDTOToOpenTime( salonDTO.getOpenTimeDTO() ) );
        salon.closedTime( mapClosedTimeDTOToClosedTime( salonDTO.getClosedTimeDTO() ) );
        salon.id( salonDTO.getId() );
        salon.name( salonDTO.getName() );

        return salon.build();
    }

    @Override
    public RequestSalonDTO salonToRequestSalonDTO(Salon salon) {
        if ( salon == null ) {
            return null;
        }

        RequestSalonDTO.RequestSalonDTOBuilder requestSalonDTO = RequestSalonDTO.builder();

        requestSalonDTO.city( salonAddressCity( salon ) );
        requestSalonDTO.street( salonAddressStreet( salon ) );
        requestSalonDTO.number( salonAddressNumber( salon ) );
        requestSalonDTO.cabinetsIDs( mapCabinetsToCabinetsIDs( salon.getCabinets() ) );
        requestSalonDTO.mastersIDs( mapMastersToMastersIDs( salon.getMasters() ) );
        requestSalonDTO.appointmentsIDs( mapAppointmentsToAppointmentsIDs( salon.getAppointments() ) );
        requestSalonDTO.openTimeDTO( mapOpenTimeToOpenTimeDTO( salon.getOpenTime() ) );
        requestSalonDTO.closedTimeDTO( mapClosedTimeToClosedTimeDTO( salon.getClosedTime() ) );
        requestSalonDTO.id( salon.getId() );
        requestSalonDTO.name( salon.getName() );

        return requestSalonDTO.build();
    }

    @Override
    public Salon responseSalonDTOToSalon(ResponseSalonDTO salonDTO) {
        if ( salonDTO == null ) {
            return null;
        }

        Salon.SalonBuilder salon = Salon.builder();

        salon.address( responseSalonDTOToAddress( salonDTO ) );
        salon.cabinets( mapCabinetsIDsToCabinets( salonDTO.getCabinetsIDs() ) );
        salon.masters( mapMastersNamesToMasters( salonDTO.getMastersNames() ) );
        salon.appointments( mapAppointmentsIDsToAppointments( salonDTO.getAppointmentsIDs() ) );
        salon.openTime( mapOpenTimeDTOToOpenTime( salonDTO.getOpenTimeDTO() ) );
        salon.closedTime( mapClosedTimeDTOToClosedTime( salonDTO.getClosedTimeDTO() ) );
        salon.id( salonDTO.getId() );
        salon.name( salonDTO.getName() );

        return salon.build();
    }

    @Override
    public ResponseSalonDTO salonToResponseSalonDTO(Salon salon) {
        if ( salon == null ) {
            return null;
        }

        ResponseSalonDTO.ResponseSalonDTOBuilder responseSalonDTO = ResponseSalonDTO.builder();

        responseSalonDTO.city( salonAddressCity( salon ) );
        responseSalonDTO.street( salonAddressStreet( salon ) );
        Integer number = salonAddressNumber( salon );
        if ( number != null ) {
            responseSalonDTO.number( String.valueOf( number ) );
        }
        responseSalonDTO.cabinetsIDs( mapCabinetsToCabinetsIDs( salon.getCabinets() ) );
        responseSalonDTO.mastersNames( mapMastersToMastersNames( salon.getMasters() ) );
        responseSalonDTO.appointmentsIDs( mapAppointmentsToAppointmentsIDs( salon.getAppointments() ) );
        responseSalonDTO.openTimeDTO( mapOpenTimeToOpenTimeDTO( salon.getOpenTime() ) );
        responseSalonDTO.closedTimeDTO( mapClosedTimeToClosedTimeDTO( salon.getClosedTime() ) );
        responseSalonDTO.id( salon.getId() );
        responseSalonDTO.name( salon.getName() );

        return responseSalonDTO.build();
    }

    protected Address creationSalonDTOToAddress(CreationSalonDTO creationSalonDTO) {
        if ( creationSalonDTO == null ) {
            return null;
        }

        Address.AddressBuilder address = Address.builder();

        address.number( creationSalonDTO.getNumber() );
        address.city( creationSalonDTO.getCity() );
        address.street( creationSalonDTO.getStreet() );

        return address.build();
    }

    private String salonAddressCity(Salon salon) {
        Address address = salon.getAddress();
        if ( address == null ) {
            return null;
        }
        return address.getCity();
    }

    private String salonAddressStreet(Salon salon) {
        Address address = salon.getAddress();
        if ( address == null ) {
            return null;
        }
        return address.getStreet();
    }

    private Integer salonAddressNumber(Salon salon) {
        Address address = salon.getAddress();
        if ( address == null ) {
            return null;
        }
        return address.getNumber();
    }

    protected Address requestSalonDTOToAddress(RequestSalonDTO requestSalonDTO) {
        if ( requestSalonDTO == null ) {
            return null;
        }

        Address.AddressBuilder address = Address.builder();

        address.city( requestSalonDTO.getCity() );
        address.number( requestSalonDTO.getNumber() );
        address.street( requestSalonDTO.getStreet() );

        return address.build();
    }

    protected Address responseSalonDTOToAddress(ResponseSalonDTO responseSalonDTO) {
        if ( responseSalonDTO == null ) {
            return null;
        }

        Address.AddressBuilder address = Address.builder();

        address.city( responseSalonDTO.getCity() );
        if ( responseSalonDTO.getNumber() != null ) {
            address.number( Integer.parseInt( responseSalonDTO.getNumber() ) );
        }
        address.street( responseSalonDTO.getStreet() );

        return address.build();
    }
}
