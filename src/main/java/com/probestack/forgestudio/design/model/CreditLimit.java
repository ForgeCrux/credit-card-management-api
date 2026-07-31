package com.probestack.forgestudio.design.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import java.math.BigDecimal;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * CreditLimit
 */
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-07-31T11:38:11.204776861Z[GMT]")public class CreditLimit {

  private BigDecimal totalLimit;

  private BigDecimal availableLimit;

  private BigDecimal usedLimit;

  public CreditLimit totalLimit(BigDecimal totalLimit) {
    this.totalLimit = totalLimit;
    return this;
  }

  /**
   * Get totalLimit
   * @return totalLimit
  */
  @Valid   @Schema(name = "totalLimit", example = "100000", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("totalLimit")
  public BigDecimal getTotalLimit() {
    return totalLimit;
  }

  public void setTotalLimit(BigDecimal totalLimit) {
    this.totalLimit = totalLimit;
  }

  public CreditLimit availableLimit(BigDecimal availableLimit) {
    this.availableLimit = availableLimit;
    return this;
  }

  /**
   * Get availableLimit
   * @return availableLimit
  */
  @Valid   @Schema(name = "availableLimit", example = "75000", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("availableLimit")
  public BigDecimal getAvailableLimit() {
    return availableLimit;
  }

  public void setAvailableLimit(BigDecimal availableLimit) {
    this.availableLimit = availableLimit;
  }

  public CreditLimit usedLimit(BigDecimal usedLimit) {
    this.usedLimit = usedLimit;
    return this;
  }

  /**
   * Get usedLimit
   * @return usedLimit
  */
  @Valid   @Schema(name = "usedLimit", example = "25000", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("usedLimit")
  public BigDecimal getUsedLimit() {
    return usedLimit;
  }

  public void setUsedLimit(BigDecimal usedLimit) {
    this.usedLimit = usedLimit;
  }
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CreditLimit creditLimit = (CreditLimit) o;
    return Objects.equals(this.totalLimit, creditLimit.totalLimit) &&
        Objects.equals(this.availableLimit, creditLimit.availableLimit) &&
        Objects.equals(this.usedLimit, creditLimit.usedLimit);
  }

  @Override
  public int hashCode() {
    return Objects.hash(totalLimit, availableLimit, usedLimit);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CreditLimit {\n");
    sb.append("    totalLimit: ").append(toIndentedString(totalLimit)).append("\n");
    sb.append("    availableLimit: ").append(toIndentedString(availableLimit)).append("\n");
    sb.append("    usedLimit: ").append(toIndentedString(usedLimit)).append("\n");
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
}

