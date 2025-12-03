import { Component, OnInit, inject, PLATFORM_ID, ChangeDetectorRef } from '@angular/core';
import { CommonModule, isPlatformBrowser } from '@angular/common';
import { ChartModule } from 'primeng/chart';
import { CardModule } from 'primeng/card';
import { ButtonModule } from 'primeng/button';
import { TooltipModule } from 'primeng/tooltip';
import { Misurazione } from '../../core/models/misurazione.model';
import { MisurazioneService } from '../../core/services/misurazione.service';

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [CommonModule, CardModule, ButtonModule, ChartModule, TooltipModule],
  templateUrl: './dashboard.component.html',
  styleUrl: './dashboard.component.css'
})
export class DashboardComponent implements OnInit {
  basicData: any;
  temperaturaData: any;
  umiditaData: any;
  luminositaData: any;
  basicOptions: any;
  misurazioni: Misurazione[] = [];
  
  platformId = inject(PLATFORM_ID);

  constructor(
    private cd: ChangeDetectorRef,
    private misurazioneService: MisurazioneService
  ) {}

  ngOnInit() {
    this.loadMisurazioni();
  }

  // Metodi per le statistiche
  getAvgTemperatura(): string {
    if (this.misurazioni.length === 0) return '0.0';
    const avg = this.misurazioni.reduce((sum, m) => sum + m.temperatura, 0) / this.misurazioni.length;
    return avg.toFixed(1);
  }

  getAvgUmidita(): string {
    if (this.misurazioni.length === 0) return '0.0';
    const avg = this.misurazioni.reduce((sum, m) => sum + m.umidita, 0) / this.misurazioni.length;
    return avg.toFixed(1);
  }

  getAvgLuminosita(): string {
    if (this.misurazioni.length === 0) return '0';
    const avg = this.misurazioni.reduce((sum, m) => sum + m.luminosita, 0) / this.misurazioni.length;
    return avg.toFixed(0);
  }

  loadMisurazioni() {
    // Carica tutte le misurazioni o quelle di una pianta specifica
    this.misurazioneService.getAllMisurazioni().subscribe({
      next: (data) => {
        this.misurazioni = data;
        this.initChart();
      },
      error: (err) => {
        console.error('Errore nel caricamento delle misurazioni:', err);
        // In caso di errore, inizializza i grafici con dati di esempio
        this.initChart();
      }
    });
  }

  initChart() {
    if (isPlatformBrowser(this.platformId)) {
      const documentStyle = getComputedStyle(document.documentElement);
      const textColor = documentStyle.getPropertyValue('--p-text-color');
      const textColorSecondary = documentStyle.getPropertyValue('--p-text-muted-color');
      const surfaceBorder = documentStyle.getPropertyValue('--p-content-border-color');

      // Prepara i dati per i grafici
      const labels = this.misurazioni.length > 0 
        ? this.misurazioni.slice(0, 20).reverse().map(m => 
            new Date(m.dataMisurazione).toLocaleDateString('it-IT', { 
              day: '2-digit', 
              month: '2-digit',
              hour: '2-digit',
              minute: '2-digit'
            })
          )
        : ['Q1', 'Q2', 'Q3', 'Q4'];

      const temperaturaValues = this.misurazioni.length > 0
        ? this.misurazioni.slice(0, 20).reverse().map(m => m.temperatura)
        : [22, 24, 23, 25];

      const umiditaValues = this.misurazioni.length > 0
        ? this.misurazioni.slice(0, 20).reverse().map(m => m.umidita)
        : [60, 65, 62, 68];

      const luminositaValues = this.misurazioni.length > 0
        ? this.misurazioni.slice(0, 20).reverse().map(m => m.luminosita)
        : [450, 500, 480, 520];

      // Grafico principale - Andamento generale (linee)
      this.basicData = {
        labels: labels,
        datasets: [
          {
            label: 'Temperatura (°C)',
            data: temperaturaValues,
            borderColor: 'rgb(249, 115, 22)',
            backgroundColor: 'rgba(249, 115, 22, 0.1)',
            tension: 0.4,
            fill: true
          },
          {
            label: 'Umidità (%)',
            data: umiditaValues,
            borderColor: 'rgb(6, 182, 212)',
            backgroundColor: 'rgba(6, 182, 212, 0.1)',
            tension: 0.4,
            fill: true
          },
          {
            label: 'Luminosità (lux)',
            data: luminositaValues,
            borderColor: 'rgb(139, 92, 246)',
            backgroundColor: 'rgba(139, 92, 246, 0.1)',
            tension: 0.4,
            fill: true
          }
        ]
      };

      // Grafico a barre - Temperature
      this.temperaturaData = {
        labels: labels.slice(-10),
        datasets: [
          {
            label: 'Temperatura (°C)',
            data: temperaturaValues.slice(-10),
            backgroundColor: 'rgba(249, 115, 22, 0.7)',
            borderColor: 'rgb(249, 115, 22)',
            borderWidth: 1
          }
        ]
      };

      // Grafico a torta - Media valori
      const avgTemperatura = temperaturaValues.reduce((a, b) => a + b, 0) / temperaturaValues.length;
      const avgUmidita = umiditaValues.reduce((a, b) => a + b, 0) / umiditaValues.length;
      const avgLuminosita = luminositaValues.reduce((a, b) => a + b, 0) / luminositaValues.length;

      this.umiditaData = {
        labels: ['Temperatura', 'Umidità', 'Luminosità'],
        datasets: [
          {
            data: [
              avgTemperatura.toFixed(1), 
              avgUmidita.toFixed(1), 
              (avgLuminosita / 10).toFixed(1) // Scala per bilanciare visivamente
            ],
            backgroundColor: [
              'rgba(249, 115, 22, 0.7)',
              'rgba(6, 182, 212, 0.7)',
              'rgba(139, 92, 246, 0.7)'
            ],
            borderColor: [
              'rgb(249, 115, 22)',
              'rgb(6, 182, 212)',
              'rgb(139, 92, 246)'
            ],
            borderWidth: 1
          }
        ]
      };

      // Grafico polare - Ultimi valori
      const lastValues = this.misurazioni.length > 0 ? this.misurazioni[0] : null;
      this.luminositaData = {
        labels: ['Temperatura', 'Umidità', 'Luminosità'],
        datasets: [
          {
            data: lastValues 
              ? [lastValues.temperatura, lastValues.umidita, lastValues.luminosita / 10]
              : [23, 65, 50],
            backgroundColor: [
              'rgba(249, 115, 22, 0.5)',
              'rgba(6, 182, 212, 0.5)',
              'rgba(139, 92, 246, 0.5)'
            ],
            borderColor: [
              'rgb(249, 115, 22)',
              'rgb(6, 182, 212)',
              'rgb(139, 92, 246)'
            ],
            borderWidth: 1
          }
        ]
      };

      this.basicOptions = {
        maintainAspectRatio: false,
        responsive: true,
        plugins: {
          legend: {
            labels: {
              color: textColor
            }
          }
        },
        scales: {
          x: {
            ticks: {
              color: textColorSecondary,
              maxRotation: 45,
              minRotation: 45
            },
            grid: {
              color: surfaceBorder
            }
          },
          y: {
            beginAtZero: true,
            ticks: {
              color: textColorSecondary
            },
            grid: {
              color: surfaceBorder
            }
          }
        }
      };
      
      this.cd.markForCheck();
    }
  }
}