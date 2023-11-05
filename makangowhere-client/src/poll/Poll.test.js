import React from 'react';
import '@testing-library/jest-dom';
import { render, screen, fireEvent } from '@testing-library/react';
import { BrowserRouter as Router } from 'react-router-dom';
import Poll from './Poll';

const mockPoll = {
    id: 1,
    question: 'What is the best programming language?',
    choices: [
        { id: 1, text: 'JavaScript' },
        { id: 2, text: 'Python' },
        { id: 3, text: 'Java' }
    ],
    createdBy: {
        id: 1,
        name: "Test user",
        username: "testuser"
    },
    shareLink: "someUrl",
    selectedChoice: null,
    expired: false,
    expirationDateTime: new Date().getTime() + 9999
};

const mockUser = {
    id: 1,
    name: "Test user",
    username: "testuser"
}

test('Poll component renders correctly with poll data', () => {
    render(<Router>
        <Poll poll={mockPoll} />
    </Router>);

    expect(screen.getByText('Test user')).toBeTruthy();
    expect(screen.getByText('@testuser')).toBeTruthy();

    expect(screen.getByText('What is the best programming language?')).toBeTruthy();
    expect(screen.getByText('JavaScript')).toBeTruthy();
    expect(screen.getByText('Python')).toBeTruthy();
    expect(screen.getByText('Java')).toBeTruthy();

    expect(screen.getByDisplayValue('someUrl')).toBeTruthy();
    expect(screen.getByText('Copy')).toBeTruthy();
});

test('Poll component renders end voting button when user is creator', () => {
    render(<Router>
        <Poll poll={mockPoll} isAuthenticated={true} currentUser={mockUser} />
    </Router>);

    expect(screen.getByText('End Voting')).toBeTruthy();
});

test('Poll component allows users to vote for a choice', () => {
    render(<Router>
        <Poll poll={mockPoll} currentUser={mockUser} />
    </Router>);

    const voteBtn = screen.getByTestId('vote-btn')

    expect(voteBtn).toBeDisabled();

    const javascriptRadioButton = screen.getByText('JavaScript');
    fireEvent.click(javascriptRadioButton);
});