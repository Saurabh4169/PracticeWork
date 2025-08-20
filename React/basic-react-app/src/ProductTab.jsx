import { Product } from "./product.jsx";

    let option=["ase" , "acs"];
function ProductTab(){
    return <div>

    <Product title="Laptop" price={30000} feature={option}/>
        <Product title="Phone" price ={40000}/>
        <Product title="Pen" price={10}/>


    </div>
}
export {ProductTab};