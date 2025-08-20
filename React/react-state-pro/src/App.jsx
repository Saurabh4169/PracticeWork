import { useState } from 'react'
import reactLogo from './assets/react.svg'
import viteLogo from '/vite.svg'
import './App.css'
import{Counter} from "./Counter.jsx"
import { LudoCount } from './LudoCount.jsx'
import { Todo } from './todo.jsx'

function App() {

  
  

  return (
    <div>
    <h1>State in react</h1>
    <Counter/>
    <LudoCount/><br/><br/><br/><br/><hr></hr><br/><br/><br/><br/>
    <Todo/>
      </div>
  );
}

export default App
