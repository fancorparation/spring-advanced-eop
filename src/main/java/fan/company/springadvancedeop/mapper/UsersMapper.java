package fan.company.springadvancedeop.mapper;

import fan.company.springadvancedeop.entity.Users;
import fan.company.springadvancedeop.payload.UserCreateDto;
import org.mapstruct.*;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface UsersMapper {

    Users toEntity(UserCreateDto userCreateDto);

    UserCreateDto toDto(Users users);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    Users partialUpdate(UserCreateDto userCreateDto, @MappingTarget Users users);
}