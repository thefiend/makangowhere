import React, { Component } from 'react';
import { Link } from 'react-router-dom';
import { Avatar, Form, Icon, Radio, Button, Input, notification } from 'antd';
import { APP_NAME, MAX_CHOICES } from '../constants';
import { getAvatarColor } from '../util/Colors';
import { formatDateTime } from '../util/Helpers';
import { isFormInvalid, validateChoice } from '../util/PollUtils'
import { getPoll, addChoice } from '../util/APIUtils';
import PollChoice from './PollChoice';
import './Poll.css';

const RadioGroup = Radio.Group;
const FormItem = Form.Item;
const { Search } = Input;

class Poll extends Component {
    constructor(props) {
        super(props);
        this.state = {
            newChoices: [],
            validateStatus: 'success'
        };

        this.addChoice = this.addChoice.bind(this);
        this.removeChoice = this.removeChoice.bind(this);
        this.handleSuggest = this.handleSuggest.bind(this);
        this.handleChoiceChange = this.handleChoiceChange.bind(this);
        this.handleCopyShareUrl = this.handleCopyShareUrl.bind(this);
    }

    calculatePercentage = (choice) => {
        if (this.props.poll.totalVotes === 0) {
            return 0;
        }
        return (choice.voteCount * 100) / (this.props.poll.totalVotes);
    };

    isSelected = (choice) => {
        return this.props.poll.selectedChoice === choice.id;
    }

    getWinningChoice = () => {
        return this.props.poll.choices.reduce((prevChoice, currentChoice) =>
            currentChoice.voteCount > prevChoice.voteCount ? currentChoice : prevChoice,
            { voteCount: -Infinity }
        );
    }

    getTimeRemaining = (poll) => {
        const expirationTime = new Date(poll.expirationDateTime).getTime();
        const currentTime = new Date().getTime();

        var difference_ms = expirationTime - currentTime;
        var seconds = Math.floor((difference_ms / 1000) % 60);
        var minutes = Math.floor((difference_ms / 1000 / 60) % 60);
        var hours = Math.floor((difference_ms / (1000 * 60 * 60)) % 24);
        var days = Math.floor(difference_ms / (1000 * 60 * 60 * 24));

        let timeRemaining;

        if (days > 0) {
            timeRemaining = days + " days left";
        } else if (hours > 0) {
            timeRemaining = hours + " hours left";
        } else if (minutes > 0) {
            timeRemaining = minutes + " minutes left";
        } else if (seconds > 0) {
            timeRemaining = seconds + " seconds left";
        } else {
            timeRemaining = "less than a second left";
        }

        return timeRemaining;
    }

    isOwner = () => {
        return this.props.poll.createdBy.id === this.props.currentUser.id
    }

    addChoice() {
        const newChoices = this.state.newChoices.slice();
        this.setState({
            newChoices: newChoices.concat([{
                text: ''
            }])
        });
    }

    removeChoice(choiceNumber) {
        const newChoiceNumber = choiceNumber - this.props.poll.choices.length
        const newChoices = this.state.newChoices.slice();
        this.setState({
            newChoices: [...newChoices.slice(0, newChoiceNumber), ...newChoices.slice(newChoiceNumber + 1)]
        });
    }

    handleChoiceChange(event, index) {
        const newChoices = this.state.newChoices;
        const allChoices = this.props.poll.choices.concat(newChoices)
        const value = event.target.value;
        newChoices[index - this.props.poll.choices.length] = {
            text: value,
            ...validateChoice(value, allChoices)
        }

        this.setState({
            newChoices: newChoices.slice()
        });
    }

    handleSuggest(event) {
        const { newChoices } = this.state;
        const { poll } = this.props;

        event.preventDefault();

        const choicesData = {
            pollId: poll.id,
            choices: newChoices.map(choice => {
                return { text: choice.text }
            })
        };

        addChoice(choicesData)
            .then(response => {
                getPoll(poll.id).then(response => {
                    poll.choices = response.choices;
                    this.setState({
                        isLoading: false,
                        newChoices: []
                    })
                    notification.success({
                        message: APP_NAME,
                        description: 'Choices successfully added.'
                    });
                });
            }).catch(error => {
                if (error.status === 401) {
                    this.props.handleLogout('/login', 'error', 'You have been logged out. Please login create poll.');
                } else {
                    notification.error({
                        message: APP_NAME,
                        description: error.message || 'Sorry! Something went wrong. Please try again!'
                    });
                }
            });
    }

    handleCopyShareUrl() {
        navigator.clipboard.writeText(this.props.poll.shareLink);
        notification.success({
            message: APP_NAME,
            description: 'Copied share link.'
        });
    }

    render() {
        const { newChoices, validateStatus } = this.state;
        const { isAuthenticated, poll, currentVote, handleVoteChange, handleVoteSubmit, handlePollEnd } = this.props;
        const pollChoices = [];
        const newChoicesViews = [];

        if (poll.selectedChoice || poll.expired) {
            const winningChoice = poll.expired ? this.getWinningChoice() : null;

            poll.choices.forEach(choice => {
                pollChoices.push(<CompletedOrVotedPollChoice
                    key={choice.id}
                    choice={choice}
                    isWinner={winningChoice && choice.id === winningChoice.id}
                    isSelected={this.isSelected(choice)}
                    percentVote={this.calculatePercentage(choice)}
                />);
            });
        } else {
            poll.choices.forEach(choice => {
                pollChoices.push(<Radio className="poll-choice-radio" key={choice.id} value={choice.id}>{choice.text}</Radio>)
            })
        }

        this.state.newChoices.forEach((choice, index) => {
            newChoicesViews.push(<PollChoice key={index} choice={choice} choiceNumber={index + poll.choices.length} removeChoice={this.removeChoice} handleChoiceChange={this.handleChoiceChange} isOptional />);
        });

        return (
            <React.Fragment>
                <div className="poll-content">
                    <div className="poll-header">
                        <div className="poll-creator-info">
                            <Link className="creator-link" to={`/users/${poll.createdBy.username}`}>
                                <Avatar className="poll-creator-avatar"
                                    style={{ backgroundColor: getAvatarColor(poll.createdBy.name) }} >
                                    {poll.createdBy.name[0].toUpperCase()}
                                </Avatar>
                                <span className="poll-creator-name">
                                    {poll.createdBy.name}
                                </span>
                                <span className="poll-creator-username">
                                    @{poll.createdBy.username}
                                </span>
                                <span className="poll-creation-date">
                                    {formatDateTime(poll.creationDateTime)}
                                </span>
                            </Link>
                        </div>
                        <div className="poll-question">
                            {poll.question}
                        </div>
                    </div>
                    <div className="poll-choices">
                        <RadioGroup
                            className="poll-choice-radio-group"
                            onChange={handleVoteChange}
                            value={currentVote}>
                            {pollChoices}
                        </RadioGroup>

                        {!(poll.selectedChoice || poll.expired) &&
                            <React.Fragment>
                                {newChoicesViews}
                                <FormItem className="poll-form-row">
                                    <Button type="dashed" onClick={this.addChoice} disabled={(poll.choices.length + newChoicesViews.length) >= MAX_CHOICES}>
                                        <Icon type="plus" /> Add a choice
                                    </Button>
                                    {
                                        newChoicesViews.length > 0 &&
                                        <Button type="primary"
                                            disabled={isFormInvalid(newChoices, validateStatus)}
                                            className="suggest-button"
                                            onClick={this.handleSuggest}
                                        >Suggest</Button>
                                    }
                                </FormItem>
                            </React.Fragment>
                        }
                    </div>
                    <div className="poll-footer">
                        {console.log(currentVote)}
                        {
                            !(poll.selectedChoice || poll.expired) ?
                                (<Button data-testid="vote-btn" className="vote-button" disabled={!currentVote} onClick={handleVoteSubmit}>Vote</Button>) : null
                        }
                        <span className="total-votes">{poll.totalVotes} votes</span>
                        <span className="separator">•</span>
                        <span className="time-left">
                            {
                                poll.expired ? "Final results" :
                                    this.getTimeRemaining(poll)
                            }
                        </span>
                        {
                            !poll.expired && isAuthenticated && this.isOwner() &&
                            <React.Fragment>
                                <span className="separator">•</span>
                                <Button className="vote-button red-button" onClick={handlePollEnd}>End Voting</Button>
                            </React.Fragment>
                        }

                        <hr />
                        <Search
                            placeholder="Sharing Link"
                            enterButton="Copy"
                            value={poll.shareLink}
                            onSearch={this.handleCopyShareUrl}
                        />
                    </div>
                </div>
            </React.Fragment>
        );
    }
}

function CompletedOrVotedPollChoice(props) {
    return (
        <div className="cv-poll-choice">
            <span className="cv-poll-choice-details">
                <span className="cv-choice-percentage">
                    {Math.round(props.percentVote * 100) / 100}%
                </span>
                <span className="cv-choice-text">
                    {props.choice.text}
                </span>
                {
                    props.isSelected ? (
                        <Icon
                            className="selected-choice-icon"
                            type="check-circle-o"
                        />) : null
                }
                <span className="cv-choice-text">
                    {props.choice.voteCount + ' Votes'}
                </span>
            </span>
            <span className={props.isWinner ? 'cv-choice-percent-chart winner' : 'cv-choice-percent-chart'}
                style={{ width: props.percentVote + '%' }}>
            </span>
        </div>
    );
}


export default Poll;