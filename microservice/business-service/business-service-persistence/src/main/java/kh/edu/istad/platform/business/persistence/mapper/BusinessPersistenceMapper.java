package kh.edu.istad.platform.business.persistence.mapper;

import kh.edu.istad.platform.business.domain.entity.Business;
import kh.edu.istad.platform.business.domain.entity.Product;
import kh.edu.istad.platform.business.domain.valueobject.BusinessContact;
import kh.edu.istad.platform.business.domain.valueobject.BusinessName;
import kh.edu.istad.platform.business.persistence.document.BusinessDocument;
import kh.edu.istad.platform.business.persistence.document.ProductDocument;
import kh.edu.istad.platform.domain.valueobject.BusinessId;
import kh.edu.istad.platform.domain.valueobject.Money;
import kh.edu.istad.platform.domain.valueobject.ProductId;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface BusinessPersistenceMapper {
    @Mapping(target = "id",          source = "id.id")
    @Mapping(target = "legalName",   source = "name.legalName")
    @Mapping(target = "displayName", source = "name.displayName")
    @Mapping(target = "email",       source = "contact.email")
    @Mapping(target = "phoneNumber", source = "contact.phoneNumber")
    @Mapping(target = "active",      source = "active")
    @Mapping(target = "products",    source = "products")
    BusinessDocument businessToBusinessDocument(Business business);

    @Mapping(target = "id",    source = "id.id")
    @Mapping(target = "price", source = "price.amount")
    ProductDocument productToProductDocument(Product product);

    default Business businessDocumentToBusiness(BusinessDocument document) {
        return Business.restore(
                BusinessId.of(document.getId()),
                new BusinessName(document.getLegalName(), document.getDisplayName()),
                new BusinessContact(document.getEmail(), document.getPhoneNumber()),
                document.isActive(),
                document.getProducts().stream()
                        .map(this::productDocumentToProduct)
                        .toList()
        );
    }

    default Product productDocumentToProduct(ProductDocument document) {
        return Product.restore(
                ProductId.of(document.getId()),
                document.getName(),
                Money.of(document.getPrice()),
                document.getQuantity(),
                document.isAvailable()
        );
    }
}
