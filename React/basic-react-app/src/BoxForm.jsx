function BoxForm({Name, Age , textColor}){
    let styles={color : textColor};
    return (

        <>
                  <h3 style={styles}>hii my NAme is {Name} And Age is {Age}</h3>
        </>
    );
}
export {BoxForm};