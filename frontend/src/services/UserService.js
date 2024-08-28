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

    async generateJWTToken(user) {
        try {
            const response = await axios.post(`${USERS_API_BASE_URL}/generate-token`, user);
            return response;
        } catch (error) {
            console.error("Error in generateJWTToken:", error);
            throw error;
        }
    }
}

export default new UserService()