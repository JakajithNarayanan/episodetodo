import React from "react";
import { useEffect,useState } from "react";

function TodoCard(){
const [todos,setTodos]= useState([{}]);
const [isStarted , setIsStarted] = useState(false);
const [isGoingOn , setIsGoingOn] = useState(false);
const [isCompleted , setIsCompleted] = useState(false);
useEffect(() => {
  fetch("http://localhost:8080/todos")
    .then(res => res.json())
    .then(data => setTodos(data))
    .catch(err => console.error(err));
}, []);


    function handlestart(){
      setIsStarted(!isStarted);
    }

    function handleGoingon(){
    setIsGoingOn(!isGoingOn);

    }

    function handleComplete(i,task){
fetch("http://localhost:8080/todos/completedtodos/{id}",{
    method:"POST",
    headers:{"Content-Type":"application/json"},
    body: JSON.stringify(task)
});
    }
return(<>
<div className="card">
{todos.map((t,i)=><li key={i}><div className="cardmain"><p>Task:{t.task}</p>
<p>Description:{t.description}</p>
{ isStarted ?
<button onClick={handleGoingon}>Going on</button>:<button onClick={handlestart}>Started</button>

}
{isGoingOn ?<button onClick={()=>handleComplete(i,t)}>Completed</button> : "null"}
</div></li>)}
</div>
</>);
}


export default TodoCard;