import { validateChoice, isFormInvalid } from './PollUtils';
import { POLL_CHOICE_MAX_LENGTH } from '../constants';

describe('validateChoice function', () => {
  it('should return an error object if the choice text is empty', () => {
    const choiceText = '';
    const choices = [];

    const result = validateChoice(choiceText, choices);

    expect(result).toEqual({
      validateStatus: 'error',
      errorMsg: 'Please enter a choice!'
    });
  });

  it('should return an error object if the choice text is longer than the maximum length', () => {
    const choiceText = 'This is a very long choice text that is longer than the maximum length. This is a very long choice text that is longer than the maximum length.';
    const choices = [];

    const result = validateChoice(choiceText, choices);

    expect(result).toEqual({
      validateStatus: 'error',
      errorMsg: `Choice is too long (Maximum ${POLL_CHOICE_MAX_LENGTH} characters allowed)`
    });
  });

  it('should return an error object if the choice text already exists in the choices list', () => {
    const choiceText = 'This is a choice text';
    const choices = [{ text: choiceText }];

    const result = validateChoice(choiceText, choices);

    expect(result).toEqual({
      validateStatus: 'error',
      errorMsg: `Cannot have duplicated choices.`
    });
  });

  it('should return a success object if the choice text is valid', () => {
    const choiceText = 'This is a valid choice text.';
    const choices = [];

    const result = validateChoice(choiceText, choices);

    expect(result).toEqual({
      validateStatus: 'success',
      errorMsg: null
    });
  });
});

describe('isFormInvalid function', () => {
  it('should return true if the validate status is not success', () => {
    const choices = [{ validateStatus: 'error' }];
    const validateStatus = 'error';

    const result = isFormInvalid(choices, validateStatus);

    expect(result).toBe(true);
  });

  it('should return true if any of the choices in the list have a validate status of error', () => {
    const choices = [{ validateStatus: 'success' }, { validateStatus: 'error' }];
    const validateStatus = 'success';

    const result = isFormInvalid(choices, validateStatus);

    expect(result).toBe(true);
  });

  it('should return false if all of the choices in the list have a validate status of success', () => {
    const choices = [{ validateStatus: 'success' }, { validateStatus: 'success' }];
    const validateStatus = 'success';

    const result = isFormInvalid(choices, validateStatus);

    expect(result).toBe(false);
  });
});