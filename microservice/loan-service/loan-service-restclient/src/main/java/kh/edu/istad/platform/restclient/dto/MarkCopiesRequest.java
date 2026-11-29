package kh.edu.istad.platform.restclient.dto;

import java.util.List;
import java.util.UUID;

public record MarkCopiesRequest(
        List<UUID> copyIds,
        String status
) {
}
