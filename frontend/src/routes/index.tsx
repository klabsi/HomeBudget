import { createFileRoute } from '@tanstack/react-router'
import logo from '../logo.svg'
import { useEffect, useState } from 'react'
import { getAllProducts } from '@/home-budget-api';

export const Route = createFileRoute('/')({
  component: App,
})

function App() {
  const [products, setProducts] = useState([]);
  async function refreshProducts () {
    const result = await getAllProducts();
    setProducts(result);
  }
  useEffect(() => {
    refreshProducts();
  }, []);

  return (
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
  )
}
