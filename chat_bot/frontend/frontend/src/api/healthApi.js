const BASE_URL = 'http://localhost:8080/api';

export const fetchHealthStatus = async () => {
    try{
        const response =  await fetch(`${BASE_URL}/health`);
        if(!response.ok){
            throw new Error(`Ошибка сервера: ${response.status}`);
        }
        const data = await response.text();
        return data;
    }catch(error){
        console.error('Ошибка при вызове Health API:', error);
        throw error;
    }
};