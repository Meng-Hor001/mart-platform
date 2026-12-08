package kh.edu.istad.platform.business.persistence.document;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@Document(collection = "businesses")
public class BusinessDocument {

    @Id
    private UUID id;

    @Indexed(unique = true)
    private String legalName;

    private String displayName;
    private String email;
    private String phoneNumber;
    private boolean active;
    private List<ProductDocument> products = new ArrayList<>();
}
