import { Component, signal } from '@angular/core';
import {NewsCalculatorComponent} from './features/news-calculator/news-calculator.component';

@Component({
  selector: 'app-root',
  imports: [NewsCalculatorComponent],
  templateUrl: './app.html',
})
export class App {
}
