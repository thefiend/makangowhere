import React from 'react';
import '@testing-library/jest-dom';
import { render, screen, fireEvent } from '@testing-library/react';
import PollChoice from './PollChoice';

describe('PollChoice component', () => {
  it('should render the correct placeholder text', () => {
    const choice = {
      text: '',
      validateStatus: '',
      errorMsg: '',
    };

    render(<PollChoice choice={choice} choiceNumber={0} />);

    expect(screen.getByPlaceholderText('Choice 1')).toBeTruthy();
  });

  it('should render an optional delete button if the `isOptional` prop is true', () => {
    const choice = {
      text: '',
      validateStatus: '',
      errorMsg: '',
    };

    render(<PollChoice choice={choice} choiceNumber={0} isOptional={true} />);

    expect(screen.getByRole('delete-btn')).toBeTruthy();
  });

  it('should not render an optional delete button if the `isOptional` prop is false', () => {
    const choice = {
      text: '',
      validateStatus: '',
      errorMsg: '',
    };

    render(<PollChoice choice={choice} choiceNumber={0} isOptional={false} />);

    expect(screen.queryAllByRole('delete-btn').length).toBe(0);
  });

  it('should call the `handleChoiceChange` callback prop when the input value changes', () => {
    const mockHandleChoiceChange = jest.fn();
    const choice = {
      text: '',
      validateStatus: '',
      errorMsg: '',
    };

    render(
      <PollChoice
        choice={choice}
        choiceNumber={0}
        handleChoiceChange={mockHandleChoiceChange}
      />
    );

    const input = screen.getByPlaceholderText('Choice 1');
    fireEvent.change(input, { target: { value: 'New choice text' } })

    expect(mockHandleChoiceChange).toHaveBeenCalled();
  });

  it('should call the `removeChoice` callback prop when the optional delete button is clicked', () => {
    const mockRemoveChoice = jest.fn();
    const choice = {
      text: '',
      validateStatus: '',
      errorMsg: '',
    };

    render(
      <PollChoice choice={choice} choiceNumber={0} isOptional={true} removeChoice={mockRemoveChoice} />
    );

    const deleteButton = screen.getByRole('delete-btn');
    deleteButton.click();

    expect(mockRemoveChoice).toHaveBeenCalled();
  });
});