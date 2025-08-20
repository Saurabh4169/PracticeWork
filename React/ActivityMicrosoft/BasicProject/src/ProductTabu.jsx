import { ProductSecond } from "./ProductSecond";

function ProductTabu(){

    let styles={
        display: "flex",
        flexWrap:"wrap",
        justifyContent:"center",
        alignItems:"center",
    };
    return(
                <div style={styles} >
                   

         <ProductSecond title="Apple" idx={0}/>
          <ProductSecond title="xebronics"idx={1}/>
           <ProductSecond title="Patronics" idx={2}/>
           
        </div>
       
    );
}
export {ProductTabu};