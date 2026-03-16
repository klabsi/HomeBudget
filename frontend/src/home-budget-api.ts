import * as z from 'zod'

const productSchema = z.object({
    id: z.number(),
    productName: z.string(),
    productCategory: z.string()
})

export async function getAllProducts() {
    const response = await fetch(
        "http://localhost:8080/hb/api/products"
    )

    const data = await response.json();
    console.log(data);
    return z.array(productSchema).parse(data);
}

export async function saveProduct({productName, productCategory}: {productName: string, productCategory: string}) {
    const response = await fetch(
        "http://localhost:8080/hb/api/products", {
            method: "POST", 
            headers: {
                "Content-Type": "application/json",
            },
            body: JSON.stringify({productName, productCategory})
        }
    );

    const savedProduct = await response.json();
    return savedProduct;
}