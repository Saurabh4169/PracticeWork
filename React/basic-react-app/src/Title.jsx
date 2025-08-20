
function Title(){
    let name="Saurabh";
  return <div><p>2*2={2*2}</p>
    <h1>Hi my name is {name.toUpperCase()}</h1>
  </div>
       
  //<h1>Kya  bhai kuch khila do</h1>;
}

//export default Title;
export {Title};  // use this to export multiple things
//  it is called as named export