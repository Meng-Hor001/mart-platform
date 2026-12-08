package kh.edu.istad.platform.business.application.mapper;

import kh.edu.istad.platform.business.application.dto.BusinessResponse;
import kh.edu.istad.platform.business.application.dto.ProductCommand;
import kh.edu.istad.platform.business.application.dto.ProductResponse;
import kh.edu.istad.platform.business.application.dto.RegisterBusinessCommand;
import kh.edu.istad.platform.business.domain.entity.Business;
import kh.edu.istad.platform.business.domain.entity.Product;
import kh.edu.istad.platform.business.domain.valueobject.BusinessContact;
import kh.edu.istad.platform.business.domain.valueobject.BusinessName;
import kh.edu.istad.platform.domain.valueobject.Money;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface BusinessDataMapper {
    @Mapping(target = "id",          source = "id.id")
    @Mapping(target = "legalName",   source = "name.legalName")
    @Mapping(target = "displayName", source = "name.displayName")
    @Mapping(target = "email",       source = "contact.email")
    @Mapping(target = "phoneNumber", source = "contact.phoneNumber")
    @Mapping(target = "active",      source = "active")
    @Mapping(target = "products",    source = "products")
    BusinessResponse businessToBusinessResponse(Business business);

    @Mapping(target = "id",    source = "id.id")
    @Mapping(target = "price", source = "price.amount")
    ProductResponse productToProductResponse(Product product);

    default Business registerCommandToBusiness(RegisterBusinessCommand command) {
        return Business.register(
                new BusinessName(command.legalName(), command.displayName()),
                new BusinessContact(command.email(), command.phoneNumber()),
                productCommandsToProducts(command.products())
        );
    }

    default List<Product> productCommandsToProducts(List<ProductCommand> commands) {
        return commands.stream()
                .map(this::productCommandToProduct)
                .toList();
    }

    default Product productCommandToProduct(ProductCommand command) {
        return Product.create(
                command.name(),
                Money.of(command.price()),
                command.quantity()
        );
    }
}
