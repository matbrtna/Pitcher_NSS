import axios from 'axios'

const FIELDS_API_BASE_URL = 'http://localhost:8080/api/fields'

class FieldService{
    getFields(){
        return axios.get(FIELDS_API_BASE_URL)
    }
}

export default new FieldService()