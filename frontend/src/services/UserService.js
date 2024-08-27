import axios from 'axios'

const USERS_API_BASE_URL = 'http://localhost:8081/api/users'

class UserService{
    login(user){
        const url = `${USERS_API_BASE_URL}/user-login`;
        return axios.post(url, user)
    }

    registerOwner(owner){
        const url = `${USERS_API_BASE_URL}/owner-registration`;
        return axios.post(url, owner)
    }

    registerPlayer(player){
        const url = `${USERS_API_BASE_URL}/player-registration`;
        return axios.post(url, player)
    }

    generateJWTToken(user){
        const url = `${USERS_API_BASE_URL}/generate-token`;
        return axios.post(url, user, {
            headers: {
                'Content-Type': 'application/json',
            }
        });
    }
}

export default new UserService()