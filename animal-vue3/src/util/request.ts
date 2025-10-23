import axios from "axios";
const baseURL = "http://localhost:9090/"

const request = axios.create({
    baseURL:baseURL
})
export default request