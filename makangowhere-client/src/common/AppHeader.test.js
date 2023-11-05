import React from 'react';
import { BrowserRouter as Router } from 'react-router-dom';
import { render, screen, fireEvent } from '@testing-library/react';
import AppHeader from './AppHeader';

const mockOnLogout = jest.fn();

test('AppHeader renders correctly when the user is not logged in', () => {
    render(
        <Router>
            <AppHeader currentUser={null} onLogout={mockOnLogout} />
        </Router>
    );

    expect(screen.getByText('MakanGoWhere')).toBeTruthy;
    expect(screen.getByText('Login')).toBeTruthy;
    expect(screen.getByText('Signup')).toBeTruthy;
});
