import React from 'react';
import '@testing-library/jest-dom';
import { render, screen, fireEvent } from '@testing-library/react';
import NewPoll from './NewPoll';

describe('NewPoll', () => {
    it('should render the poll creation form', () => {
        render(<NewPoll />);

        expect(screen.getByText('New Poll')).toBeTruthy();
        expect(screen.getByPlaceholderText('Enter your question')).toBeTruthy();
        expect(screen.getByPlaceholderText('Choice 1')).toBeTruthy();
        expect(screen.getByPlaceholderText('Choice 2')).toBeTruthy();
        expect(screen.getByText('Add a choice')).toBeTruthy();
        expect(screen.getByText('Poll length:')).toBeTruthy();
        expect(screen.getByText('Days')).toBeTruthy();
        expect(screen.getByText('Hours')).toBeTruthy();
        expect(screen.getByText('Create Poll')).toBeTruthy();
    });

    it('should validate the question field', () => {
        render(<NewPoll />);
        const questionInput = screen.getByPlaceholderText('Enter your question');

        fireEvent.change(questionInput, { target: { value: '123' } });
        fireEvent.change(questionInput, { target: { value: '' } });
        expect(screen.getByText('Please enter your question!')).toBeTruthy();

        fireEvent.change(questionInput, { target: { value: 'This is a very long question that is longer than the maximum allowed length. This is a very long question that is longer than the maximum allowed length.' } });
        expect(screen.getByText('Question is too long (Maximum 140 characters allowed)')).toBeTruthy();
    });

    it('should validate the choice fields', () => {
        render(<NewPoll />);

        const choiceInput = screen.getByPlaceholderText('Choice 1');
        fireEvent.change(choiceInput, { target: { value: '123' } });
        fireEvent.change(choiceInput, { target: { value: '' } });

        expect(screen.getByText('Please enter a choice!')).toBeTruthy();

        fireEvent.change(choiceInput, { target: { value: 'This is a very long question that is longer than the maximum allowed length. This is a very long question that is longer than the maximum allowed length.' } });

        expect(screen.getByText('Choice is too long (Maximum 40 characters allowed)')).toBeTruthy();
    });

    it('should disable the Create Poll button if the form is invalid', () => {
        render(<NewPoll />);

        const createPollButton = screen.getByTestId('create-btn');

        expect(createPollButton).toHaveAttribute('disabled')
        expect(createPollButton).toBeDisabled();

        const questionInput = screen.getByPlaceholderText('Enter your question');
        fireEvent.change(questionInput, { target: { value: 'This is a valid question.' } });

        const choiceInput1 = screen.getByPlaceholderText('Choice 1');
        fireEvent.change(choiceInput1, { target: { value: 'This is a valid choice 1.' } });

        const choiceInput2 = screen.getByPlaceholderText('Choice 2');
        fireEvent.change(choiceInput2, { target: { value: 'This is a valid choice 2.' } });

        expect(createPollButton).not.toHaveAttribute('disabled')
        expect(createPollButton).not.toBeDisabled();
    });
});