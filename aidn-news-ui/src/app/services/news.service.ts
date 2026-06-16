import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class NewsService {

  private apiUrl = 'http://localhost:8080/api/news/calculate';

  constructor(private http: HttpClient) {}

  calculateNews(measurement: any): Observable<any> {

    const payload = {
      measurements: [
        {
          type: 'TEMPERATURE',
          value: measurement.temperature
        },
        {
          type: 'HEART_RATE',
          value: measurement.heartRate
        },
        {
          type: 'RESPIRATORY_RATE',
          value: measurement.respiratoryRate
        }
      ]
    };

    return this.http.post<any>(this.apiUrl, payload);
  }
}
