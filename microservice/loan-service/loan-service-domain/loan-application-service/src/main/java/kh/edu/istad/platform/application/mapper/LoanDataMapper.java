package kh.edu.istad.platform.application.mapper;

import kh.edu.istad.platform.application.dto.CreateLoanCommand;
import kh.edu.istad.platform.application.dto.CreateLoanResponse;
import kh.edu.istad.platform.application.dto.LoanItemResponse;
import kh.edu.istad.platform.application.dto.LoanResponse;
import kh.edu.istad.platform.domain.valueobject.BookId;
import kh.edu.istad.platform.domain.valueobject.CopyId;
import kh.edu.istad.platform.domain.valueobject.MemberId;
import kh.edu.istad.platform.loan.domain.entity.Book;
import kh.edu.istad.platform.loan.domain.entity.BookCopy;
import kh.edu.istad.platform.loan.domain.entity.Loan;
import kh.edu.istad.platform.loan.domain.entity.LoanItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface LoanDataMapper {
    @Mapping(target = "loanId",     source = "id.id")
    @Mapping(target = "memberId",   source = "memberId.id")
    @Mapping(target = "borrowedOn", source = "period.borrowedOn")
    @Mapping(target = "dueOn",      source = "period.dueOn")
    @Mapping(target = "fine",       source = "fine.amount")
    LoanResponse loanToLoanResponse(Loan loan);

    @Mapping(target = "itemId", source = "id.id")
    @Mapping(target = "bookId", source = "bookCopy.bookId.id")
    @Mapping(target = "copyId", source = "bookCopy.id.id")
    @Mapping(target = "title",  source = "bookCopy.title")
    LoanItemResponse loanItemToLoanItemResponse(LoanItem item);

    List<LoanResponse> loansToLoanResponses(List<Loan> loans);

    @Mapping(target = "loanId",     source = "loan.id.id")
    @Mapping(target = "loanStatus", source = "loan.status")
    @Mapping(target = "dueOn",      source = "loan.period.dueOn")
    @Mapping(target = "message",    source = "message")
    CreateLoanResponse loanToCreateLoanResponse(Loan loan, String message);

    default Loan createLoanCommandToLoan(CreateLoanCommand command, List<Book> books) {
        Map<BookId, Book> bookById = books.stream()
                .collect(Collectors.toMap(Book::getId, Function.identity(), (first, second) -> first));

        List<LoanItem> items = command.items().stream()
                .map(item -> {
                    BookId bookId = BookId.of(item.bookId());
                    Book book = bookById.get(bookId);
                    BookCopy copy = new BookCopy(CopyId.of(item.copyId()), bookId, book.getTitle());
                    return new LoanItem(copy);
                })
                .toList();

        return Loan.builder()
                .memberId(MemberId.of(command.memberId()))
                .items(items)
                .build();
    }
}
