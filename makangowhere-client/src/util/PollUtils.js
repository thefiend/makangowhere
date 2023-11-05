import { POLL_CHOICE_MAX_LENGTH } from '../constants';

export function validateChoice(choiceText, choices) {
    if (choiceText.length === 0) {
        return {
            validateStatus: 'error',
            errorMsg: 'Please enter a choice!'
        }
    } else if (choiceText.length > POLL_CHOICE_MAX_LENGTH) {
        return {
            validateStatus: 'error',
            errorMsg: `Choice is too long (Maximum ${POLL_CHOICE_MAX_LENGTH} characters allowed)`
        }
    } else if (choices.some(choice => choice.text === choiceText)) {
        return {
            validateStatus: 'error',
            errorMsg: `Cannot have duplicated choices.`
        }
    } else {
        return {
            validateStatus: 'success',
            errorMsg: null
        }
    }
}

export function isFormInvalid(choices, validateStatus) {
    return validateStatus !== 'success' || choices.some(choice => choice.validateStatus !== 'success');
}