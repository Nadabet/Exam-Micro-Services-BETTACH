import { Component, OnInit } from '@angular/core';
import { InventoryService } from '../inventory/services/inventory.service';
import { OrderService } from '../orders/services/order.service';

@Component({
  selector: 'app-dashboard',
  templateUrl: './dashboard.component.html',
  styleUrls: ['./dashboard.component.scss']
})
export class DashboardComponent implements OnInit {
  productCount = 0;
  orderCount = 0;
  pendingOrders = 0;

  constructor(
    private inventoryService: InventoryService,
    private orderService: OrderService
  ) {}

  ngOnInit() {
    this.loadStats();
  }

  loadStats() {
    this.inventoryService.getProducts().subscribe(products => {
      this.productCount = products.length;
    });
    this.orderService.getOrders().subscribe(orders => {
      this.orderCount = orders.length;
      this.pendingOrders = orders.filter(o => o.status === 'PENDING').length;
    });
  }
}

