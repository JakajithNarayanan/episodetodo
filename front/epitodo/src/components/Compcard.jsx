import { useState, useEffect } from "react";

function CompCard() {
  const [compto, setCompTo] = useState([]);

  useEffect(() => {
    fetch("http://localhost:8080/todos/completedtodos")
      .then(res => res.json())
      .then(data => setCompTo(data))
      .catch(err => console.error(err));
  }, []);

  return (
    <div className="Card">
      <ul>
        {compto.map((c, i) => (
          <li key={i}>
            <div className="cardmain">
              <p>taskid: {c.taskid}</p>
              <p>task: {c.task}</p>
              <p>description: {c.description}</p>
            </div>
          </li>
        ))}
      </ul>
    </div>
  );
}

export default CompCard;
