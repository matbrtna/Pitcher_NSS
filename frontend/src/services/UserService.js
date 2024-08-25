import axios from 'axios'

const USERS_API_BASE_URL = 'http://localhost:8081/api/users'

class UserService{
    login(){
        return axios.get(USERS_API_BASE_URL)
    }

    registerOwner(owner){
        const url = `${USERS_API_BASE_URL}/owner-registration`;
        return axios.post(url, owner)
    }

    registerPlayer(player){
        const url = `${USERS_API_BASE_URL}/player-registration`;
        return axios.post(url, player)
    }

    generateJWTToken(){
        const url = `${USERS_API_BASE_URL}/generate-token`;
        return axios.post(url)
    }
}

export default new UserService()