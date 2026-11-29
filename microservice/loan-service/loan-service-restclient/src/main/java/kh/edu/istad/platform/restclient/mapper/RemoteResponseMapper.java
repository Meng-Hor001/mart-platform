package kh.edu.istad.platform.restclient.mapper;

import kh.edu.istad.platform.application.exception.RemoteValidationException;
import kh.edu.istad.platform.domain.valueobject.BookId;
import kh.edu.istad.platform.domain.valueobject.CopyId;
import kh.edu.istad.platform.domain.valueobject.MemberId;
import kh.edu.istad.platform.domain.valueobject.Money;
import kh.edu.istad.platform.loan.domain.entity.Book;
import kh.edu.istad.platform.loan.domain.entity.Member;
import kh.edu.istad.platform.restclient.dto.BookResponse;
import kh.edu.istad.platform.restclient.dto.MemberResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.math.BigDecimal;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface RemoteResponseMapper {
    default Member toMember(MemberResponse response, MemberId requestedId) {
        if (response == null) {
            throw new RemoteValidationException("member-service returned an empty body");
        }
        if (response.memberId() == null || response.active() == null
                || response.borrowLimit() == null || response.unpaidFines() == null) {
            throw new RemoteValidationException("member-service response is missing required fields");
        }
        if (!response.memberId().equals(requestedId.id())) {
            throw new RemoteValidationException("member-service returned a different member");
        }
        return mapMember(response);
    }

    default List<Book> toBooks(List<BookResponse> responses, List<BookId> requestedIds) {
        if (responses == null) {
            return List.of();
        }
        Set<UUID> requested = requestedIds.stream().map(BookId::id).collect(Collectors.toSet());
        for (BookResponse response : responses) {
            if (response == null || response.bookId() == null
                    || response.title() == null || response.replacementCost() == null) {
                throw new RemoteValidationException("catalog-service response is missing required fields");
            }
            if (!requested.contains(response.bookId())) {
                throw new RemoteValidationException("catalog-service returned a book that was not requested: "
                        + response.bookId());
            }
        }
        return mapBooks(responses);
    }

    @Mapping(target = "id", ignore = true)
    Member mapMember(MemberResponse response);

    @Mapping(target = "id", ignore = true)
    Book mapBook(BookResponse response);

    List<Book> mapBooks(List<BookResponse> responses);

    default MemberId toMemberId(UUID id)   { return MemberId.of(id); }
    default BookId toBookId(UUID id)       { return BookId.of(id); }
    default CopyId toCopyId(UUID id)       { return CopyId.of(id); }
    default Money toMoney(BigDecimal v)    { return Money.of(v); }
}
