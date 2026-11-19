import React,{ useState, useEffect } from 'react';

import { fetchHealthStatus } from '../api/healthApi';

export const HealthPage = () => {
    const [status, setStatus] = useState('Загрузка');
    const [error, setError] = useState(null);
    const checkHealth = async () => {
      try{
          setError(null);
          setStatus('Проверяем...');
          const data = await fetchHealthStatus();
          setStatus(typeof data === 'object'? JSON.stringify(data) : data);
      }catch(err){
          setError(err.message || 'Не удается связаться с сервером');
          setStatus('Ошибка подключения');
      }
    };
    useEffect(() => { checkHealth();}, []);
    return (
        <div style = {{ padding: '20px', fondFamily: 'sans-serif' }}>
            <h1>Проверка связи с Бэкендом</h1>
            <div style = {{ margin: '20px 0', padding: '15px', background: '#f0f0f0', borderRadius: '5px' }}>
                <strong>Статус бэкэнда:</strong> {status}
            </div>
            {error && (
                <div style={{color:'red', marginBottom: '15px'}}>
                    Ошибка: {error}
                </div>
            )}
            <button onClick={checkHealth}  style={{padding: '10px', cursor: 'pointer'}}>ПЕрепроверить статус</button>
        </div>
    );
};