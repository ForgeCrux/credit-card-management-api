package com.probestack.forgestudio.design.api;

import com.probestack.forgestudio.design.model.CreditCard;
import com.probestack.forgestudio.design.model.CreditCardRequest;
import com.probestack.forgestudio.design.model.CreditLimit;
import com.probestack.forgestudio.design.model.RequestLimitIncreaseRequest;
import com.probestack.forgestudio.design.model.UpdateCardStatusRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import jakarta.validation.constraints.*;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import jakarta.annotation.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.probestack.forgestudio.design.service.CreditCardsService;
import com.probestack.forgestudio.design.validation.GeneratedRequestValidator;

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-07-31T11:38:11.204776861Z[GMT]")
@Controller
@RequestMapping("${openapi.creditCardManagement.base-path:/v1}")
public class CreditCardsApiController implements CreditCardsApi {

    private static final Logger log = LoggerFactory.getLogger(CreditCardsApiController.class);

    private final CreditCardsService creditCardsService;

    private final GeneratedRequestValidator generatedRequestValidator;

    @Autowired()
    public CreditCardsApiController(CreditCardsService creditCardsService, GeneratedRequestValidator generatedRequestValidator) {
        this.creditCardsService = creditCardsService;
        this.generatedRequestValidator = generatedRequestValidator;
    }

    @Override()
    public ResponseEntity<Void> activateCard(@PathVariable() String cardId) {
        log.info("Processing activateCard request");
        try {
            var response = creditCardsService.activateCard(cardId);
            log.info("activateCard completed successfully");
            return response;
        } catch (Exception e) {
            log.error("Failed to process activateCard: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override()
    public ResponseEntity<CreditCard> createCreditCard(@RequestBody() CreditCardRequest creditCardRequest) {
        log.info("Processing createCreditCard request");
        try {
            generatedRequestValidator.validate("createCreditCard", creditCardRequest);
            var response = creditCardsService.createCreditCard(creditCardRequest);
            log.info("createCreditCard completed successfully");
            return ResponseEntity.status(HttpStatus.CREATED).body(response.getBody());
        } catch (Exception e) {
            log.error("Failed to process createCreditCard: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override()
    public ResponseEntity<CreditCard> getCreditCard(@PathVariable() String cardId) {
        log.info("Processing getCreditCard request");
        try {
            var response = creditCardsService.getCreditCard(cardId);
            log.info("getCreditCard completed successfully");
            return response;
        } catch (Exception e) {
            log.error("Failed to process getCreditCard: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override()
    public ResponseEntity<CreditLimit> getCreditLimit(@PathVariable() String cardId) {
        log.info("Processing getCreditLimit request");
        try {
            var response = creditCardsService.getCreditLimit(cardId);
            log.info("getCreditLimit completed successfully");
            return response;
        } catch (Exception e) {
            log.error("Failed to process getCreditLimit: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override()
    public ResponseEntity<Void> requestLimitIncrease(@PathVariable() String cardId, @RequestBody() RequestLimitIncreaseRequest requestLimitIncreaseRequest) {
        log.info("Processing requestLimitIncrease request");
        try {
            generatedRequestValidator.validate("requestLimitIncrease", requestLimitIncreaseRequest);
            var response = creditCardsService.requestLimitIncrease(cardId, requestLimitIncreaseRequest);
            log.info("requestLimitIncrease completed successfully");
            return response;
        } catch (Exception e) {
            log.error("Failed to process requestLimitIncrease: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override()
    public ResponseEntity<Void> updateCardStatus(@PathVariable() String cardId, @RequestBody() UpdateCardStatusRequest updateCardStatusRequest) {
        log.info("Processing updateCardStatus request");
        try {
            generatedRequestValidator.validate("updateCardStatus", updateCardStatusRequest);
            var response = creditCardsService.updateCardStatus(cardId, updateCardStatusRequest);
            log.info("updateCardStatus completed successfully");
            return response;
        } catch (Exception e) {
            log.error("Failed to process updateCardStatus: {}", e.getMessage(), e);
            throw e;
        }
    }
}
