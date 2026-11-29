package kh.edu.istad.platform.persistence.mapper;

import kh.edu.istad.platform.domain.valueobject.*;
import kh.edu.istad.platform.loan.domain.entity.BookCopy;
import kh.edu.istad.platform.loan.domain.entity.Loan;
import kh.edu.istad.platform.loan.domain.entity.LoanItem;
import kh.edu.istad.platform.loan.domain.valueobject.LoanItemId;
import kh.edu.istad.platform.persistence.entity.LoanEntity;
import kh.edu.istad.platform.persistence.entity.LoanItemEntity;
import org.mapstruct.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import java.util.regex.Pattern;

@Mapper(componentModel = "spring")
public interface LoanPersistenceMapper {
    @Mapping(target = "id",              source = "id.id")
    @Mapping(target = "memberId",        source = "memberId.id")
    @Mapping(target = "borrowedOn",      source = "period.borrowedOn")
    @Mapping(target = "dueOn",           source = "period.dueOn")
    @Mapping(target = "fine",            source = "fine.amount")
    @Mapping(target = "failureMessages", source = "failureMessages", qualifiedByName = "joinMessages")
    LoanEntity loanToLoanEntity(Loan loan);

    @Mapping(target = "id",     source = "id.id")
    @Mapping(target = "loan",   ignore = true)
    @Mapping(target = "copyId", source = "bookCopy.id.id")
    @Mapping(target = "bookId", source = "bookCopy.bookId.id")
    @Mapping(target = "title",  source = "bookCopy.title")
    LoanItemEntity loanItemToLoanItemEntity(LoanItem item);

    @AfterMapping
    default void linkItemsToLoan(@MappingTarget LoanEntity loanEntity) {
        loanEntity.getItems().forEach(item -> item.setLoan(loanEntity));
    }

    @Mapping(target = "period",
            expression = "java(new LoanPeriod(entity.getBorrowedOn(), entity.getDueOn()))"
    )
    @Mapping(target = "failureMessages",
            source = "failureMessages",
            qualifiedByName = "splitMessages")
    Loan loanEntityToLoan(LoanEntity entity);

    default LoanItem loanItemEntityToLoanItem(LoanItemEntity entity) {
        return LoanItem.restore(
                LoanItemId.of(entity.getId()),
                LoanId.of(entity.getLoan().getId()),
                new BookCopy(
                        CopyId.of(entity.getCopyId()),
                        BookId.of(entity.getBookId()),
                        entity.getTitle()),
                entity.getCondition(),
                entity.getDamagePhotoUrl());
    }

    default LoanId toLoanId(UUID id)           { return LoanId.of(id); }
    default MemberId toMemberId(UUID id)       { return MemberId.of(id); }
    default Money toMoney(BigDecimal amount)   { return Money.of(amount); }

    @Named("joinMessages")
    default String joinMessages(List<String> messages) {
        return String.join("|", messages);
    }

    @Named("splitMessages")
    default List<String> splitMessages(String messages) {
        if (messages == null || messages.isBlank()) {
            return List.of();
        }
        return List.of(messages.split(Pattern.quote("|")));
    }
}
