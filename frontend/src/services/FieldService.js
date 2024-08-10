import axios from 'axios'

const FIELDS_API_BASE_URL = 'http://localhost:8081/api/fields'

class FieldService{
    getAllFields(){
        return axios.get(FIELDS_API_BASE_URL)
    }

    addField(newField){
        return axios.post(FIELDS_API_BASE_URL, newField)
    }
}

export default new FieldService()