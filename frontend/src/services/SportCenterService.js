import axios from 'axios'

const SPORT_CENTER_API_BASE_URL = 'http://localhost:8081/api/sport-centers'

class SportCenterService{
    getAllSportCenters(){
        return axios.get(SPORT_CENTER_API_BASE_URL)
    }

    addSportCenter(newSportCenter){
        return axios.post(SPORT_CENTER_API_BASE_URL, newSportCenter)
    }

    addFieldToSportCenter(sportCenterId, width, length){
        const url = `${SPORT_CENTER_API_BASE_URL}/${sportCenterId}/addField`;
        const fieldData = {
            width: width,
            length: length
        };
        return axios.post(url, fieldData)
    }

    removeFieldFromSportCenter(sportCenterId, fieldId) {
        const url = `${SPORT_CENTER_API_BASE_URL}/${sportCenterId}/removeField/${fieldId}`;
        return axios.delete(url);
    }

}

export default new SportCenterService()