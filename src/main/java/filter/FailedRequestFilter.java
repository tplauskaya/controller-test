package filter;

import io.restassured.filter.Filter;
import io.restassured.filter.FilterContext;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.stream.Collectors;

public class FailedRequestFilter implements Filter {

    private static final Logger log = LoggerFactory.getLogger(FailedRequestFilter.class);
    private static final String NONE = "<none>";

    @Override
    public Response filter(FilterableRequestSpecification requestSpec,
                           FilterableResponseSpecification responseSpec,
                           FilterContext ctx) {
        Response response = ctx.next(requestSpec, responseSpec);
        if (response.statusCode() >= 400 && log.isErrorEnabled()) {
            log.error(buildErrorMessage(requestSpec, response));
        }
        return response;
    }

    private String buildErrorMessage(FilterableRequestSpecification requestSpec, Response response) {
        return """

                ============= FAILED API REQUEST ==============
                Request:  %s %s
                Headers:  %s
                Body:     %s

                Response: %s
                Body:     %s
                Time:     %d ms
                ================================================""".formatted(
                requestSpec.getMethod(),
                requestSpec.getURI(),
                formatHeaders(requestSpec.getHeaders()),
                formatBody(requestSpec.getBody()),
                response.getStatusLine(),
                response.getBody().asString(),
                response.getTime()
        );
    }

    private String formatHeaders(Headers headers) {
        if (headers.size() == 0) {
            return NONE;
        }
        return headers.asList().stream()
                .map(Header::toString)
                .collect(Collectors.joining("\n\t\t  "));
    }

    private String formatBody(String body) {
        return (body == null || body.isEmpty()) ? NONE : body;
    }
}
