
function MessageProps({userName,textColor}){

    let styles={color:textColor};
    return(

         <h1 style={styles}>Helllo,{userName}</h1>
    );    
}
export {MessageProps};