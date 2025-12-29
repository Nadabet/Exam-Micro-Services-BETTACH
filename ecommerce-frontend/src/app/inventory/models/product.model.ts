export interface Product {
  id?: string;
  name: string;
  description?: string;
  price: number;
  quantity: number;
  status: 'AVAILABLE' | 'OUT_OF_STOCK' | 'DISCONTINUED';
  categoryId: string;
  categoryName?: string;
}

export interface Category {
  id?: string;
  name: string;
  description?: string;
}

