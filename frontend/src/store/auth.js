import UserService from "@/services/UserService";
import {jwtDecode} from "jwt-decode";

const state = {
    token: localStorage.getItem('token') || '',
    user: localStorage.getItem('user') ? JSON.parse(localStorage.getItem('user')) : null,
    status: '',
};

const getters = {
    isAuthenticated: state => !!state.token,
    authStatus: state => state.status,
    getUser: state => state.user,
};

const actions = {
    async loginUser({ commit }, user) {
        commit('auth_request');
        try {
            const response = await UserService.generateJWTToken(user);
            console.log("Server response:", response);

            const token = response.data.token;
            const decoded = jwtDecode(token); // Decode the JWT token

            const userData = {
                id: decoded.userId,
                username: decoded.sub,  // Assuming "sub" is the username
                role: decoded.role      // Assuming "role" is part of the token
            };

            localStorage.setItem('token', token);
            localStorage.setItem('user', JSON.stringify(userData)); // Store the decoded user data

            commit('auth_success', { token, user: userData });
        } catch (error) {
            commit('auth_error');
            localStorage.removeItem('token');
            localStorage.removeItem('user');
            throw error;
        }
    },
    logoutUser({ commit }) {
        commit('logout');
        localStorage.removeItem('token');
        localStorage.removeItem('user');
    }
};

const mutations = {
    auth_request(state) {
        state.status = 'loading';
    },
    auth_success(state, { token, user }) {
        state.status = 'success';
        state.token = token;
        state.user = user;
    },
    auth_error(state) {
        state.status = 'error';
    },
    logout(state) {
        state.status = '';
        state.token = '';
        state.user = null;
    }
};

export default {
    state,
    getters,
    actions,
    mutations
};
