import "./App.css"
import {Title} from "./Title.jsx"
// import Title from "./Title.jsx"
import { Product } from "./product.jsx";
import { ProductTab } from "./ProductTab.jsx";
import { MessageProps } from "./MessageProps.jsx";
import { BoxForm } from "./BoxForm.jsx";
import {Button} from "./button.jsx"


function App() {

  return  (
     <>
        <MessageProps userName="saurabh" textColor="green"/>
        <BoxForm Name="Saurabh" Age="23" textColor="yellow"/>
      <Title/> 
      <ProductTab/>

      <Button/>
     
      
      
    </>


  
);
}

export default App;
