package kh.edu.istad.platform.business.persistence.document;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
public class ProductDocument {
    private UUID id;
    private String name;

    @Field(targetType = FieldType.DECIMAL128)
    private BigDecimal price;

    private int quantity;
    private boolean available;
}
