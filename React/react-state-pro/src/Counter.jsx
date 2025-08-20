import  {useState} from "react";

function Counter(){
   // let [stateVariable, setStateVariable]=useState(10);
    let [count, setCount]=useState(0);
   // console.log(arr);
   function incCount(){
    setCount(count+1);
    console.log(count);
   }

    

    return(
        <div>
        <h3>count={count}</h3>
        <button onClick={incCount}>Increase Count</button>
        
        </div>
    );
}
export  {Counter};