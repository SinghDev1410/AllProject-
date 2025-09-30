// import React, { useState, useEffect } from "react";
// import "../CSS/ExpensePage.css";

// const ExpensePage = () => {
//   const [expenses, setExpenses] = useState([]);
//   const [formData, setFormData] = useState({
//     description: "",
//     amount: "",
//     createdBy: "",
//   });

//   useEffect(() => {
//     fetchExpenses();
//   }, []);

//   const fetchExpenses = async () => {
//     try {
//       const response = await fetch("http://localhost:8080/api/expenses");
//       const data = await response.json();
//       setExpenses(data);
//     } catch (error) {
//       console.error("Error fetching expenses", error);
//     }
//   };

//   const handleChange = (e) => {
//     setFormData({ ...formData, [e.target.name]: e.target.value });
//   };

//   const handleSubmit = async (e) => {
//     e.preventDefault();
//     try {
//       const response = await fetch("http://localhost:8080/api/expenses", {
//         method: "POST",
//         headers: {
//           "Content-Type": "application/json",
//         },
//         body: JSON.stringify(formData),
//       });
//       if (response.ok) {
//         fetchExpenses();
//         setFormData({ description: "", amount: "", createdBy: "" });
//       }
//     } catch (error) {
//       console.error("Error adding expense", error);
//     }
//   };

//   return (
//     <div className="expense-container">
//       <h2>Expenses</h2>
//       <form onSubmit={handleSubmit} className="expense-form">
//         <input
//           type="text"
//           name="description"
//           placeholder="Expense Description"
//           value={formData.description}
//           onChange={handleChange}
//           required
//         />
//         <input
//           type="number"
//           name="amount"
//           placeholder="Amount"
//           value={formData.amount}
//           onChange={handleChange}
//           required
//         />
//         <input
//           type="text"
//           name="createdBy"
//           placeholder="Created By"
//           value={formData.createdBy}
//           onChange={handleChange}
//           required
//         />
//         <button type="submit">Add Expense</button>
//       </form>
//       <ul className="expense-list">
//         {expenses.map((expense) => (
//           <li key={expense.id} className="expense-item">
//             {expense.description} - ${expense.amount}
//           </li>
//         ))}
//       </ul>
//     </div>
//   );
// };

// export default ExpensePage;



import React, { useState, useEffect } from "react";
import "../CSS/ExpensePage.css";

const ExpensePage = () => {
  const [expenses, setExpenses] = useState([]);
  const [formData, setFormData] = useState({
    description: "",
    amount: "",
    createdBy: "",
    participantIds: "",
    splitType: "EQUAL"
  });

  useEffect(() => {
    fetchExpenses();
  }, []);

  const fetchExpenses = async () => {
    try {
      const response = await fetch("http://localhost:8080/api/expenses");
      const data = await response.json();
      setExpenses(data);
    } catch (error) {
      console.error("Error fetching expenses", error);
    }
  };

  const handleChange = (e) => {
    setFormData({ ...formData, [e.target.name]: e.target.value });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      const response = await fetch("http://localhost:8080/api/expenses", {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
        },
        body: JSON.stringify({
          ...formData,
          participantIds: formData.participantIds.split(",").map(id => parseInt(id)),
        }),
      });
      if (response.ok) {
        fetchExpenses();
        setFormData({ description: "", amount: "", createdBy: "", participantIds: "", splitType: "EQUAL" });
      }
    } catch (error) {
      console.error("Error adding expense", error);
    }
  };

  return (
    <div className="expense-container">
      <h2>Expenses</h2>
      <form onSubmit={handleSubmit} className="expense-form">
      <input
          type="number"
          name="amount"
          placeholder="Amount"
          value={formData.amount}
          onChange={handleChange}
          required
        />
         <input
          type="text"
          name="createdBy"
          placeholder="Created By"
          value={formData.createdBy}
          onChange={handleChange}
          required
        />
        <input
          type="text"
          name="description"
          placeholder="Expense Description"
          value={formData.description}
          onChange={handleChange}
          required
        />
        
        <input
          type="text"
          name="participantIds"
          placeholder="Participant IDs (comma-separated)"
          value={formData.participantIds}
          onChange={handleChange}
          required
        />
        <select className="mt-1 mb-2" name="splitType" value={formData.splitType} onChange={handleChange} required>
          <option value="EQUAL">EQUAL </option>
          <option value="PERCENTAGE">PERCENTAGE</option>
          <option value="EXACT">EXACT</option>
        </select>
        <button type="submit">Add Expense</button>
      </form>
      <ul className="expense-list">
        {expenses.map((expense) => (
          <li key={expense.id} className="expense-item">
            {expense.description} - ${expense.amount}
          </li>
        ))}
      </ul>
    </div>
  );
};

export default ExpensePage;
