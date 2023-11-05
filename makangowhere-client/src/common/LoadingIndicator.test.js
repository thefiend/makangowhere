import React from 'react';
import { render, screen } from '@testing-library/react';
import LoadingIndicator from './LoadingIndicator';

test('LoadingIndicator renders correctly', () => {
    render(<LoadingIndicator />);

    const loadingIndicator = screen.getByTestId('loadingIndicator');

    expect(loadingIndicator).toBeTruthy();
});

test('LoadingIndicator displays the loading icon', () => {
    render(<LoadingIndicator />);

    const loadingIndicator = screen.getByTestId('loadingIndicator');

    expect(loadingIndicator.classList.contains('ant-spin')).toBe(true);
});

test('LoadingIndicator has the correct styles', () => {
    render(<LoadingIndicator />);

    const loadingIndicator = screen.getByTestId('loadingIndicator');

    expect(loadingIndicator.style.display).toBe('block');
    expect(loadingIndicator.style.textAlign).toBe('center');
    expect(loadingIndicator.style.marginTop).toBe('30px');
});