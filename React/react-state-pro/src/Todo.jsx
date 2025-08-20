import { useState } from "react";
import { v4 as uuidv4 } from 'uuid';


function Todo(){
    let [todos, setTodos]=useState([{task:"sample task", id:uuidv4(), isDone:false}]);
    let [newTodo , setNewTodo]= useState("");
    let styles={height:'40px'};
    let addNewTask=()=>{
        setTodos((prevtodo)=>{
            return [...prevtodo,{task:newTodo, id:uuidv4(), isDone:false}]
        });
        setNewTodo("");
    }
           

    let updateTask=(event)=>{
            setNewTodo(event.target.value);
    }

    let deleteTodo=(id)=>{
       // console.log(id);
       setTodos(todos.filter((todo)=>todo.id!=id));
             
    } 
    let UpdateOneUpperCase=(id)=>{
        setTodos(todos.map((todo)=>{
            if(todo.id==id){
                return {
                    ...todo, task: todo.task.toUpperCase(),
                }
            } else{
                return todo;
            }
        }));

    }
    let UpperCase=()=>{
        setTodos(todos.map((todo)=>{
          return {
            ...todo, task: todo.task.toUpperCase(),
          };
        }));
        
    }
    let MarkOneDone=(id)=>{
        setTodos(todos.map((todo)=>{
            if(todo.id==id){ 
                return {
             ...todo, isDone:true,             
            }}
            else{
                return todo;
            }
           
        }))
    }
    
    
    return (<>
    <div>
        <input placeholder="Enter Activity" style={styles} value={newTodo} onChange={updateTask}></input> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
        <button onClick={addNewTask}>Submit</button>
        <br></br>
        <br></br>
        <br></br>
        <hr></hr>
        <h2>To do List</h2>
        <ul>
            {todos.map((todo)=>{
                return <li key={todo.id}>

                    <span style={todo.isDone?{textDecorationLine:"line-through"}:{}}>{todo.task}</span>

                &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                <button onClick={()=>deleteTodo(todo.id)}>Delete</button> &nbsp;&nbsp;&nbsp;
                <button onClick={()=>UpdateOneUpperCase(todo.id)}>UpperCase One Todo</button>
                &nbsp;&nbsp;&nbsp;
                <button onClick={()=>MarkOneDone(todo.id)}>Mark as Done</button>
                </li>
                

            })}
        </ul>
        <br/>
        <button onClick={UpperCase}>UpperCaseAll</button>

    </div>
    </>)
}

export {Todo};