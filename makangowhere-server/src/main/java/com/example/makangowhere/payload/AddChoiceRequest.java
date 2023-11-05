package com.example.makangowhere.payload;

import java.util.List;
import javax.validation.constraints.NotNull;

public class AddChoiceRequest {
    @NotNull
    private List<ChoiceRequest> choices;

    public List<ChoiceRequest> getChoices() {
        return this.choices;
    }

    public void setChoices(List<ChoiceRequest> choices) {
        this.choices = choices;
    }
}
