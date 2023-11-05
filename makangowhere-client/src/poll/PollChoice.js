import React, { Component } from 'react'
import { Form, Input, Icon } from 'antd';

const FormItem = Form.Item;

class PollChoice extends Component {
    render() {
        const { choice, choiceNumber, isOptional = false } = this.props;

        return (
            <FormItem validateStatus={choice.validateStatus}
                help={choice.errorMsg} className="poll-form-row">
                <Input
                    placeholder={'Choice ' + (choiceNumber + 1)}
                    size="large"
                    value={choice.text}
                    className={isOptional ? "optional-choice" : null}
                    onChange={(event) => this.props.handleChoiceChange(event, choiceNumber)} />

                {
                    isOptional ? (
                        <Icon
                            role="delete-btn"
                            className="dynamic-delete-button"
                            type="close"
                            disabled={!isOptional}
                            onClick={() => this.props.removeChoice(choiceNumber)}
                        />) : null
                }
            </FormItem>
        );
    }
}


export default PollChoice;