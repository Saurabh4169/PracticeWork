//import { ProductTabu } from "./ProductTabu";
import { Price } from "./Price";
import "./ProductSecond.css";

function ProductSecond({title,idx}){
    let oldPrice=["12","21","31"];
    let newPrice=["212","232","123"];
   let Description = [
  ["Smartphone", "A high-end device with AMOLED display."],
  ["Laptop", "Lightweight laptop with 16GB RAM.."],
  ["Smartwatch", "Fitness tracking, heart rate monitor, and Bluetooth."]
];

    return(
        <div className="Product">
        <h2>{title}</h2>
        <p>{Description[idx][0]}</p>
        <p>{Description[idx][1]}</p>
        <p>{Description[idx][2]}</p>
        <Price oldPrice={oldPrice[idx]} newPrice={newPrice[idx]}/>
        
        </div>
    );
}
export {ProductSecond};