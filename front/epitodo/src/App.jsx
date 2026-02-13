import { useState } from 'react'
import './App.css'
import CompCard from './components/Compcard';
import TodoCard from './components/TodoCard';

function App() {
  const [todos,setTodos]=useState([{}]);
  const [task,setTask]= useState("");
  const [description,setDescription]=useState(""); 
  const [isStarted, setIsStarted]= useState(false);
  const [isGoing, setIsGoing]= useState(false);

  function handleTodo(task, description, isStarted, isGoing){
  setTodos({task,description,isStarted,isGoing});
fetch("http://localhost:8080/todos", {
  method: "POST",
  headers: {
    "Content-Type": "application/json"
  },
  body: JSON.stringify({
    task: task,
    description: description,
    isStarted: false,
    isGoingOn: false
  })
});

  }
  return (
   <>
   <div className='Input'>
    <p>Task:</p>
    <input type="text" onChange={e=>setTask(e.target.value)}/>
    <p>description</p>
    <input type='text' onChange={e=>setDescription(e.target.value)}/>
   <button onClick={()=>handleTodo(task, description, isStarted, isGoing)}>Submit</button>
   </div>
   <TodoCard/>
   <CompCard/>
   </>
  );
}

export default App
