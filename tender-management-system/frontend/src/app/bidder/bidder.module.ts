import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MatTableModule } from '@angular/material/table';
import { MatButtonModule } from '@angular/material/button';
import { MatCardModule } from '@angular/material/card';
import { MatPaginatorModule } from '@angular/material/paginator';
import { NgChartsModule } from 'ng2-charts';

import { BidderRoutingModule } from './bidder-routing.module';

@NgModule({
  declarations: [],
  imports: [
    CommonModule,
    BidderRoutingModule,
    MatTableModule,
    MatButtonModule,
    MatCardModule,
    MatPaginatorModule,
    NgChartsModule
  ]
})
export class BidderModule { }
