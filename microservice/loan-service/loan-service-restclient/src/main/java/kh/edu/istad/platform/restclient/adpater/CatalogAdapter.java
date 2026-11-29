package kh.edu.istad.platform.restclient.adpater;

import kh.edu.istad.platform.application.ports.out.CatalogPort;
import kh.edu.istad.platform.domain.valueobject.BookId;
import kh.edu.istad.platform.domain.valueobject.CopyId;
import kh.edu.istad.platform.loan.domain.entity.Book;
import kh.edu.istad.platform.loan.domain.exception.CopyNotAvailableException;
import kh.edu.istad.platform.restclient.client.CatalogClient;
import kh.edu.istad.platform.restclient.dto.MarkCopiesRequest;
import kh.edu.istad.platform.restclient.mapper.RemoteResponseMapper;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClientException;

import java.util.List;

@Component
public class CatalogAdapter implements CatalogPort {
    private final CatalogClient catalogClient;
    private final RemoteResponseMapper remoteResponseMapper;

    public CatalogAdapter(CatalogClient catalogClient, RemoteResponseMapper remoteResponseMapper) {
        this.catalogClient = catalogClient;
        this.remoteResponseMapper = remoteResponseMapper;
    }

    @Override
    public List<Book> findAvailableBooks(List<BookId> bookIds) {
        try {
            var ids = bookIds.stream().map(BookId::id).toList();
            return remoteResponseMapper.toBooks(catalogClient.search(ids, true), bookIds);
        } catch (HttpClientErrorException.NotFound e) {
            return List.of();
        } catch (RestClientException e) {
            throw RemoteErrorMapper.map("catalog-service", e);
        }
    }

    @Override
    public void markCopiesBorrowed(List<CopyId> copyIds) {
        try {
            var ids = copyIds.stream().map(CopyId::id).toList();
            catalogClient.markCopies(new MarkCopiesRequest(ids, "BORROWED"));
        } catch (HttpClientErrorException.Conflict | HttpClientErrorException.NotFound e) {
            throw new CopyNotAvailableException("Copies not available: " + copyIds.stream().map(CopyId::id).toList());
        } catch (RestClientException e) {
            throw RemoteErrorMapper.map("catalog-service", e);
        }
    }
}
