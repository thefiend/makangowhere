package com.example.makangowhere.payload;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import javax.validation.ConstraintViolation;
import javax.validation.Validation;
import javax.validation.Validator;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class AddChoiceRequestTest {

    private final Validator validator = Validation.buildDefaultValidatorFactory().getValidator();

    @InjectMocks
    private AddChoiceRequest addChoiceRequest;

    @BeforeEach
    public void setup() {
        addChoiceRequest = new AddChoiceRequest();
    }

    @Test
    @DisplayName("Test AddChoiceRequest validation with null choices")
    public void testAddChoiceRequestValidationWithNullChoices() {
        List<ConstraintViolation<AddChoiceRequest>> constraintViolations = List.copyOf(validator.validate(addChoiceRequest));

        assertThat(constraintViolations).isNotEmpty();
        assertThat(constraintViolations.get(0).getMessage()).isEqualTo("must not be null");
    }

    @Test
    public void shouldGetAndSetChoices() {
        List<ChoiceRequest> choiceRequests = List.of(new ChoiceRequest(), new ChoiceRequest());
        addChoiceRequest.setChoices(choiceRequests);

        assertThat(addChoiceRequest.getChoices()).isEqualTo(choiceRequests);
    }
}
