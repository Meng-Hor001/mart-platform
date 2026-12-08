package kh.edu.istad.platform.business.application.usecase;

import kh.edu.istad.platform.business.application.dto.RegisterBusinessCommand;
import kh.edu.istad.platform.business.application.mapper.BusinessDataMapper;
import kh.edu.istad.platform.business.domain.entity.Business;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class InitiateBusinessUseCase {
    private final BusinessDataMapper businessDataMapper;

    public Business initiateBusiness(RegisterBusinessCommand command){
        return businessDataMapper.registerCommandToBusiness(command);
    }
}
