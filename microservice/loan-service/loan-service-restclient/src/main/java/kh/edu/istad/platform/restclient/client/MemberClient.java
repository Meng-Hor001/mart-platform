package kh.edu.istad.platform.restclient.client;

import kh.edu.istad.platform.restclient.dto.MemberResponse;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

import java.util.UUID;

@HttpExchange("/api/members")
public interface MemberClient {

    @GetExchange("/{memberId}")
    MemberResponse getMember(@PathVariable UUID memberId);
}
