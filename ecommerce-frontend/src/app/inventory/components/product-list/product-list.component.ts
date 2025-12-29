import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { InventoryService } from '../../services/inventory.service';
import { Product } from '../../models/product.model';

@Component({
  selector: 'app-product-list',
  templateUrl: './product-list.component.html',
  styleUrls: ['./product-list.component.scss']
})
export class ProductListComponent implements OnInit {
  products: Product[] = [];
  filteredProducts: Product[] = [];
  filterStatus = '';

  constructor(private inventoryService: InventoryService, private router: Router) {}

  ngOnInit() {
    this.loadProducts();
  }

  loadProducts() {
    this.inventoryService.getProducts().subscribe(data => {
      this.products = data;
      this.filteredProducts = data;
    });
  }

  filterByStatus() {
    if (this.filterStatus) {
      this.filteredProducts = this.products.filter(p => p.status === this.filterStatus);
    } else {
      this.filteredProducts = this.products;
    }
  }

  editProduct(id: string) {
    this.router.navigate(['/inventory/edit', id]);
  }

  createProduct() {
    this.router.navigate(['/inventory/new']);
  }
}

