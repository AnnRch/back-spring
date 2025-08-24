package com.example.massage.service.mappers;

import com.example.massage.service.creationrequestDTO.CreationRequestMassageDTO;
import com.example.massage.service.model.Massage;
import com.example.massage.service.responseDTO.ResponseMassageDTO;
import com.example.massage.service.updaterequestDTO.RequestMassageDTO;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-16T13:33:48+0300",
    comments = "version: 1.6.3, compiler: javac, environment: Java 22.0.1 (Oracle Corporation)"
)
@Component
public class MassageMapperImpl extends MassageMapper {

    @Override
    public Massage creationRequestMassageDTOToMassage(CreationRequestMassageDTO massageDTO) {
        if ( massageDTO == null ) {
            return null;
        }

        Massage.MassageBuilder massage = Massage.builder();

        massage.name( massageDTO.getName() );
        massage.duration( massageDTO.getDuration() );
        massage.price( massageDTO.getPrice() );

        return massage.build();
    }

    @Override
    public CreationRequestMassageDTO massageToCreationRequestMassageDTO(Massage massage) {
        if ( massage == null ) {
            return null;
        }

        CreationRequestMassageDTO.CreationRequestMassageDTOBuilder creationRequestMassageDTO = CreationRequestMassageDTO.builder();

        creationRequestMassageDTO.name( massage.getName() );
        creationRequestMassageDTO.duration( massage.getDuration() );
        creationRequestMassageDTO.price( massage.getPrice() );

        return creationRequestMassageDTO.build();
    }

    @Override
    public Massage requestMassageDTOToMassage(RequestMassageDTO massageDTO) {
        if ( massageDTO == null ) {
            return null;
        }

        Massage.MassageBuilder massage = Massage.builder();

        massage.masters( mapMastersIDsToMasters( massageDTO.getMastersIDs() ) );
        massage.id( massageDTO.getId() );
        massage.name( massageDTO.getName() );
        massage.duration( massageDTO.getDuration() );
        massage.price( massageDTO.getPrice() );

        return massage.build();
    }

    @Override
    public RequestMassageDTO massageToRequestMassageDTO(Massage massage) {
        if ( massage == null ) {
            return null;
        }

        RequestMassageDTO.RequestMassageDTOBuilder requestMassageDTO = RequestMassageDTO.builder();

        requestMassageDTO.mastersIDs( mapMastersToMastersIDs( massage.getMasters() ) );
        requestMassageDTO.id( massage.getId() );
        requestMassageDTO.name( massage.getName() );
        requestMassageDTO.duration( massage.getDuration() );
        requestMassageDTO.price( massage.getPrice() );

        return requestMassageDTO.build();
    }

    @Override
    public Massage responseMassageDTOToMassage(ResponseMassageDTO massageDTO) {
        if ( massageDTO == null ) {
            return null;
        }

        Massage.MassageBuilder massage = Massage.builder();

        massage.masters( mapMastersNamesToMasters( massageDTO.getMastersNames() ) );
        massage.id( massageDTO.getId() );
        massage.name( massageDTO.getName() );
        massage.duration( massageDTO.getDuration() );
        massage.price( massageDTO.getPrice() );

        return massage.build();
    }

    @Override
    public ResponseMassageDTO massageToResponseMassageDTO(Massage massage) {
        if ( massage == null ) {
            return null;
        }

        ResponseMassageDTO.ResponseMassageDTOBuilder responseMassageDTO = ResponseMassageDTO.builder();

        responseMassageDTO.mastersNames( mapMastersToMastersNames( massage.getMasters() ) );
        responseMassageDTO.id( massage.getId() );
        responseMassageDTO.name( massage.getName() );
        responseMassageDTO.duration( massage.getDuration() );
        responseMassageDTO.price( massage.getPrice() );

        return responseMassageDTO.build();
    }
}
