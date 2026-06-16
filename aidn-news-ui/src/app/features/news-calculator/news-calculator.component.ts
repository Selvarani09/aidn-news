import {ChangeDetectorRef, Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { NewsService } from '../../services/news.service';


@Component({
  selector: 'app-news-calculator',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './news-calculator.component.html',
  styleUrls: ['./news-calculator.component.scss']
})
export class NewsCalculatorComponent {

  constructor(private newsService: NewsService,
              private cdr: ChangeDetectorRef) {}

  measurement = {
    temperature: null,
    heartRate: null,
    respiratoryRate: null
  };

  result: number | null = null;

  calculate(): void {
    this.newsService.calculateNews(this.measurement)
      .subscribe({
        next: (response: any) => {
          this.result = response.score;
          this.cdr.detectChanges();
        },
        error: (err: any) => {
          this.result = null;
         alert(err.error.message);
        }
      });
  }

  reset(): void {
    this.measurement = {
      temperature: null,
      heartRate: null,
      respiratoryRate: null
    };
    this.result = null;
  }
}
