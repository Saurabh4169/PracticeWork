 function printHello(){
    console.log("hello");
 }
 function onDoubleClickEvent(){
    console.log("double clicked");
 }

 function OnMouse(){
    console.log("Mouse hovered");
 }
 
 function Button(){

    let styles={
        backgroundColor:"black",

    }

    
    return(<div>
        
<button style={styles} onClick={printHello}>CLick Me:::: </button>
       
        <button onDoubleClick={onDoubleClickEvent}>hello mr saurabh</button>
        <p onMouseOver={OnMouse}> heloo  sir sirrrr</p>

         </div>) ;

}
export{Button};