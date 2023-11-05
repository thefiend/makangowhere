import React from 'react';
import { BrowserRouter as Router } from 'react-router-dom';
import { render, screen } from '@testing-library/react';
import NotFound from './NotFound';

test('renders the NotFound component correctly', () => {
    render(
        <Router>
            <NotFound />
        </Router>);

    const title = screen.getByText('404');
    const desc = screen.getByText('The Page you\'re looking for was not found.');
    const goBackButton = screen.getByText('Go Back');

    expect(title).toBeTruthy();
    expect(desc).toBeTruthy();
    expect(goBackButton).toBeTruthy();
});

test('go-back button navigates to the home page', () => {
    render(
        <Router>
            <NotFound />
        </Router>);

    const goBackButton = screen.getByText('Go Back');
    goBackButton.click();

    expect(window.location.pathname).toBe('/');
});