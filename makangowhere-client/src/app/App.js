import React, { Component } from 'react';
import './App.css';
import {
  Route,
  withRouter,
  Switch
} from 'react-router-dom';

import { getCurrentUser } from '../util/APIUtils';
import { ACCESS_TOKEN, APP_NAME } from '../constants';

import ViewPoll from '../poll/ViewPoll';
import PollList from '../poll/PollList';
import NewPoll from '../poll/NewPoll';
import Login from '../user/login/Login';
import Signup from '../user/signup/Signup';
import Profile from '../user/profile/Profile';
import AppHeader from '../common/AppHeader';
import NotFound from '../common/NotFound';
import LoadingIndicator from '../common/LoadingIndicator';
import PrivateRoute from '../common/PrivateRoute';

import { Layout, notification } from 'antd';
const { Content } = Layout;

class App extends Component {
  constructor(props) {
    super(props);
    this.state = {
      currentUser: null,
      isAuthenticated: false,
      isLoading: true
    }
    this.handleLogout = this.handleLogout.bind(this);
    this.loadCurrentUser = this.loadCurrentUser.bind(this);
    this.handleLogin = this.handleLogin.bind(this);

    notification.config({
      placement: 'topRight',
      top: 70,
      duration: 3,
    });
  }

  loadCurrentUser(_callback = () => null) {
    getCurrentUser()
      .then(response => {
        this.setState({
          currentUser: response,
          isAuthenticated: true,
          isLoading: false
        });
      }).catch(error => {
        this.setState({
          isLoading: false
        });
      });
    _callback();
  }

  componentDidMount() {
    this.loadCurrentUser();
  }

  handleLogout(redirectTo = "/", notificationType = "success", description = "You're successfully logged out.") {
    localStorage.removeItem(ACCESS_TOKEN);

    this.setState({
      currentUser: null,
      isAuthenticated: false
    });

    this.props.history.push(redirectTo);

    notification[notificationType]({
      message: APP_NAME,
      description: description,
    });
  }

  handleLogin() {
    const { history } = this.props;
    const { isAuthenticated } = this.state;
    notification.success({
      message: APP_NAME,
      description: "You're successfully logged in.",
    });
    this.loadCurrentUser(function () {
      isAuthenticated ? history.goBack() : history.push("/");
    });
  }

  render() {
    const { currentUser, isAuthenticated, isLoading } = this.state;
    if (isLoading) {
      return <LoadingIndicator />
    }

    return (
      <Layout className="app-container">
        <AppHeader isAuthenticated={isAuthenticated}
          currentUser={currentUser}
          onLogout={this.handleLogout} />

        <Content className="app-content">
          <div className="container">
            <Switch>
              <Route exact path="/"
                render={(props) => isAuthenticated ?
                  <PollList isAuthenticated={isAuthenticated}
                    currentUser={currentUser} handleLogout={this.handleLogout} {...props} />
                  : <Login onLogin={this.handleLogin} {...props} />} />
              <Route path="/login"
                render={(props) => <Login onLogin={this.handleLogin} {...props} />} />
              <Route path="/signup"
                render={(props) => <Signup isAuthenticated={isAuthenticated} currentUser={currentUser} {...props} />} />
              <Route path="/users/:username"
                render={(props) => <Profile isAuthenticated={isAuthenticated} currentUser={currentUser} {...props} />} />
              <PrivateRoute authenticated={isAuthenticated} path="/poll/new" component={NewPoll} handleLogout={this.handleLogout} />
              <Route authenticated={isAuthenticated}
                path="/poll/:pollId"
                render={(props) => <ViewPoll isAuthenticated={isAuthenticated} currentUser={currentUser} {...props} />} />
              <Route component={NotFound} />
            </Switch>
          </div>
        </Content>
      </Layout>
    );
  }
}

export default withRouter(App);
