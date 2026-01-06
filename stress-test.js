import http from 'k6/http';
import { sleep, check } from 'k6';

export const options = {
  stages: [
    { duration: '5s', target: 50 },
    { duration: '20s', target: 100 },
    { duration: '5s', target: 0 },
  ],
};

export default function () {
  // ATENÇÃO: Mudamos para 'nginx', que é o nome do serviço no docker-compose
  const res = http.get('http://nginx/api/products/1');

  check(res, {
    'status é 200': (r) => r.status === 200,
    'tempo de resposta < 200ms': (r) => r.timings.duration < 200,
  });

  sleep(0.1);
}