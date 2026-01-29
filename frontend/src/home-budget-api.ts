import * as z from 'zod'

const productSchema = z.object({
    id: z.number(),
    productName: z.string(),
    productCategory: z.string()
})

export async function getAllProducts() {
    const response = await fetch(
        "http://localhost:8080/api/products"
    )

    const data = await response.json();
    console.log(data);
    return z.array(productSchema).parse(data);
}