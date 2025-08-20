import { useState } from "react";

function LudoCount(){


    let [Moves, setMoves]= useState({blue:0, red:0, yellow: 0, green:0});
    let [Arr, setArr]=useState(["no Moves"]);

    let updateBlue=()=>{
        Moves.blue+=1;
        //console.log(`Moves.blue=${Moves.blue}`);
        setMoves({...Moves});

        setArr([...Arr,"Blue Moves"]);
        console.log(Arr);

    };
    let updateYellow=()=>{
        Moves.blue+=1;
        //console.log(`Moves.blue=${Moves.blue}`);
        setMoves({...Moves});

    };
    return(
     <div>
        <h1>Basic Ludo Game</h1>
        <div className="Board">
            <p> Blue Moves={Moves.blue}</p>
            <button onClick={updateBlue}>+1</button>

            <p>Red Moves</p>
            <button >+1</button>

            <p>Yellow Moves</p>
            <button onClick={updateYellow}>+1</button>

            <p>Green Moves</p>
            <button>+1</button>
        </div>
     </div>
    );
}
export {LudoCount};