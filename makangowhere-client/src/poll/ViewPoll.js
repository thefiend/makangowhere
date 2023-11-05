import React, { Component } from 'react';
import { notification } from 'antd';
import { getPoll, endPoll } from '../util/APIUtils';
import Poll from './Poll';
import { castVote } from '../util/APIUtils';
import LoadingIndicator from '../common/LoadingIndicator';
import { APP_NAME } from '../constants';
import { withRouter } from 'react-router-dom';
import './ViewPoll.css';

class ViewPoll extends Component {
    constructor(props) {
        super(props);
        this.state = {
            poll: null,
            currentVote: null,
            isLoading: false
        };
        this.loadPoll = this.loadPoll.bind(this);
        this.handlePollEnd = this.handlePollEnd.bind(this);
    }

    pollId() {
        return this.props.match.params
    }

    loadPoll(pollId) {
        let promise = getPoll(pollId);

        if (!promise) {
            return;
        }

        this.setState({
            isLoading: true
        });

        promise
            .then(response => {
                this.setState({
                    poll: response,
                    isLoading: false
                })
            }).catch(error => {
                this.setState({
                    isLoading: false
                })
            });

    }

    componentDidMount() {
        const { pollId } = this.props.match.params;
        this.loadPoll(pollId);
    }


    componentDidUpdate(nextProps) {
        if (this.props.isAuthenticated !== nextProps.isAuthenticated) {
            // Reset State
            this.setState({
                polls: null,
                currentVote: null,
                isLoading: false
            });
            const { pollId } = this.props.match.params;
            this.loadPoll(pollId);
        }
    }

    handleVoteChange(event) {
        this.setState({
            currentVote: event.target.value
        });
    }


    handleVoteSubmit(event) {
        event.preventDefault();
        if (!this.props.isAuthenticated) {
            this.props.history.push("/login");
            notification.info({
                message: APP_NAME,
                description: "Please login to vote.",
            });
            return;
        }

        const { poll, currentVote } = this.state;

        const voteData = {
            pollId: poll.id,
            choiceId: currentVote
        };

        castVote(voteData)
            .then(response => {
                this.setState({
                    poll: response
                });
            }).catch(error => {
                if (error.status === 401) {
                    this.props.handleLogout('/login', 'error', 'You have been logged out. Please login to vote');
                } else {
                    notification.error({
                        message: APP_NAME,
                        description: error.message || 'Sorry! Something went wrong. Please try again!'
                    });
                }
            });
    }

    handlePollEnd(event) {
        event.preventDefault();
        if (!this.props.isAuthenticated) {
            this.props.history.push("/login");
            notification.info({
                message: APP_NAME,
                description: "Please login to vote.",
            });
            return;
        }

        const { poll } = this.state;

        endPoll(poll.id)
            .then(response => {
                const poll = this.state.poll;
                poll.expired = true;
                this.setState({
                    poll: poll
                });
                notification.success({
                    message: APP_NAME,
                    description: 'Successfully ended poll!'
                });
            }).catch(error => {
                if (error.status === 401) {
                    this.props.handleLogout('/login', 'error', 'You have been logged out. Please login to vote');
                } else {
                    notification.error({
                        message: APP_NAME,
                        description: error.message || 'Sorry! Something went wrong. Please try again!'
                    });
                }
            });
    }

    render() {
        const { poll, isLoading, currentVote } = this.state;
        return (
            <div className="polls-container">
                {isLoading && <LoadingIndicator />}
                {!isLoading && poll &&
                    <Poll
                        isAuthenticated={this.props.isAuthenticated}
                        key={poll.id}
                        poll={poll}
                        currentVote={currentVote}
                        currentUser={this.props.currentUser}
                        handleVoteChange={(event) => this.handleVoteChange(event)}
                        handleVoteSubmit={(event) => this.handleVoteSubmit(event)}
                        handlePollEnd={(event) => this.handlePollEnd(event)} />
                }
            </div>
        );
    }
}

export default withRouter(ViewPoll);