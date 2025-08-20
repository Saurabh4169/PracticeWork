function Price({oldPrice,newPrice}){
    let stylesone={
        textDecorationLine:"line-through",
    };

    let fontstyle={
        fontWeight: "bold",
    }
    let styles={
        backgroundColor:"#e0c367",
        height:"40px",
        borderBottomLeftRadius:"14px",
        borderBottomRightRadius : "14px"
    }
    return (
    
        <div style={styles}>
        <span style={stylesone}>oldPrice : {oldPrice}</span>
        &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
        <span style={fontstyle}>newPrice: {newPrice}</span>
        </div>
    );
}
export {Price};