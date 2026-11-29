package kh.edu.istad.platform.restclient.client;

import kh.edu.istad.platform.restclient.dto.BookResponse;
import kh.edu.istad.platform.restclient.dto.MarkCopiesRequest;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
import org.springframework.web.service.annotation.PatchExchange;

import java.util.List;
import java.util.UUID;

@HttpExchange("/api/catalog")
public interface CatalogClient {

    @GetExchange("/books")
    List<BookResponse> search(@RequestParam List<UUID> ids,
                              @RequestParam boolean available);

    @PatchExchange("/copies/status")
    void markCopies(@RequestBody MarkCopiesRequest request);
}
