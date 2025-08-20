import "./Product.css";
function Product({title,price,feature}){
    //connsole.log(props);
   // let isDiscount= price>30000  ?"Discount: 5%" : "";
   let styles=  { backgroundColor:price>30000? "blue": ""};
   let isDiscount=price>30000;
   
     return(
     
     <div className="Product" style={styles}>
    <h3>{title}</h3>
    <h5>Price : {price}</h5>
    <p>Feature: {feature}</p>
   {/* <p>{isDiscount}</p> */}
   {isDiscount?<p>Discount of 5%</p>:<a href="#">Get Discount</a>} 
     {/* // best way to do without creating variable */}



    </div>

    
     );
} 


export {Product};