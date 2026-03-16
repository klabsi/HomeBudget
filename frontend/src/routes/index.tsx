import { createFileRoute } from '@tanstack/react-router'
import logo from '../logo.svg'
import { useEffect, useState } from 'react'
import { getAllProducts, saveProduct } from '@/home-budget-api';

export const Route = createFileRoute('/')({
  component: App,
})

function App() {
  const [products, setProducts] = useState([]);
  const [newProduct, setNewProduct] = useState({
    productName: '',
    productCategory: '',
  })

  async function refreshProducts() {
    const result = await getAllProducts();
    setProducts(result);
  }

  useEffect(() => {
    refreshProducts();
  }, []);

  async function handleSubmit(event: React.FormEvent) {
    event.preventDefault();
    const savedProduct = await saveProduct(newProduct);
    setProducts([...products, savedProduct]);
    setNewProduct({
      productName: '',
      productCategory: '',
    });
  }

  return (
    <div>
      <div className="text-center">
        <ol>
          {products.map(product => {
            return (
              <li>{product.productName}</li>
            )
          })
          }
        </ol>
      </div>

      <div>
        Podaj nowy produkt
        <form onSubmit={handleSubmit}>
          <label id="product-name">Nazwa produktu</label>
          <input id="product-name" value={newProduct.productName} onChange={(event) => {
            setNewProduct({
              ...newProduct,
              productName: event.target.value,
            })
          }}>
          </input>
          <label id="product-category">Kategoria produktu</label>
          <input id="product-category" value={newProduct.productCategory} onChange={(event) => {
            setNewProduct({
              ...newProduct,
              productCategory: event.target.value,
            })
          }}>
          </input>
          <button type="submit">Zapisz</button>
        </form>
      </div>
    </div>
  );
}
