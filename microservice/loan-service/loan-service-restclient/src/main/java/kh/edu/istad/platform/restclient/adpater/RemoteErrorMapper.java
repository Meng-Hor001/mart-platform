package kh.edu.istad.platform.restclient.adpater;

import kh.edu.istad.platform.application.exception.RemoteServiceUnavailableException;
import kh.edu.istad.platform.application.exception.RemoteValidationException;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClientException;

public class RemoteErrorMapper {
    private RemoteErrorMapper() {
    }

    static RuntimeException map(String service, RestClientException e) {
        if (e instanceof HttpClientErrorException clientError) {
            return new RemoteValidationException(
                    service + " rejected the request: " + clientError.getStatusCode(), e);
        }
        if (e instanceof HttpServerErrorException || e instanceof ResourceAccessException) {
            return new RemoteServiceUnavailableException(service + " is unavailable", e);
        }
        return new RemoteServiceUnavailableException(service + " call failed", e);
    }
}
