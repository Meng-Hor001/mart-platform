package kh.edu.istad.platform.restclient.adpater;

import kh.edu.istad.platform.application.ports.out.MemberPort;
import kh.edu.istad.platform.domain.valueobject.MemberId;
import kh.edu.istad.platform.loan.domain.entity.Member;
import kh.edu.istad.platform.restclient.client.MemberClient;
import kh.edu.istad.platform.restclient.mapper.RemoteResponseMapper;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClientException;

import java.util.Optional;

@Component
public class MemberAdapter implements MemberPort {
    private final MemberClient memberClient;
    private final RemoteResponseMapper remoteResponseMapper;

    public MemberAdapter(MemberClient memberClient, RemoteResponseMapper remoteResponseMapper) {
        this.memberClient = memberClient;
        this.remoteResponseMapper = remoteResponseMapper;
    }

    @Override
    public Optional<Member> findMember(MemberId memberId) {
        try {
            return Optional.of(remoteResponseMapper.toMember(memberClient.getMember(memberId.id()), memberId));
        } catch (HttpClientErrorException.NotFound e) {
            return Optional.empty();
        } catch (RestClientException e) {
            throw RemoteErrorMapper.map("member-service", e);
        }
    }
}
