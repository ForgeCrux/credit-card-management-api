package com.probestack.forgestudio.design.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.math.BigDecimal;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;
import java.util.*;
import jakarta.annotation.Generated;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * RequestLimitIncreaseRequest
 */
@JsonTypeName("requestLimitIncrease_request")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-07-31T11:38:11.204776861Z[GMT]")
@Document(collection = "credit_card_management_api_credit_cards")
public class RequestLimitIncreaseRequest {

    private BigDecimal requestedLimit;

    public RequestLimitIncreaseRequest requestedLimit(BigDecimal requestedLimit) {
        this.requestedLimit = requestedLimit;
        return this;
    }

    /**
     * Get requestedLimit
     * @return requestedLimit
     */
    @Valid
    @Schema(name = "requestedLimit", example = "200000", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("requestedLimit")
    public BigDecimal getRequestedLimit() {
        return requestedLimit;
    }

    public void setRequestedLimit(BigDecimal requestedLimit) {
        this.requestedLimit = requestedLimit;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        RequestLimitIncreaseRequest requestLimitIncreaseRequest = (RequestLimitIncreaseRequest) o;
        return Objects.equals(this.requestedLimit, requestLimitIncreaseRequest.requestedLimit);
    }

    @Override
    public int hashCode() {
        return Objects.hash(requestedLimit);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class RequestLimitIncreaseRequest {\n");
        sb.append("    requestedLimit: ").append(toIndentedString(requestedLimit)).append("\n");
        sb.append("}");
        return sb.toString();
    }

    /**
     * Convert the given object to string with each line indented by 4 spaces
     * (except the first line).
     */
    private String toIndentedString(Object o) {
        if (o == null) {
            return "null";
        }
        return o.toString().replace("\n", "\n    ");
    }

    @Id()
    private String id;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}
