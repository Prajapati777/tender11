import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MatDashboardModule } from '@angular/material/dashboard';
import { MatTableModule } from '@angular/material/table';
import { MatTabsModule } from '@angular/material/tabs';
import { MatButtonModule } from '@angular/material/button';
import { MatCardModule } from '@angular/material/card';
import { NgChartsModule } from 'ng2-charts';

import { AdminRoutingModule } from './admin-routing.module';

@NgModule({
  declarations: [],
  imports: [
    CommonModule,
    AdminRoutingModule,
    MatDashboardModule,
    MatTableModule,
    MatTabsModule,
    MatButtonModule,
    MatCardModule,
    NgChartsModule
  ]
})
export class AdminModule { }
