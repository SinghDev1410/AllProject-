
import { Route, Routes } from 'react-router-dom';
import './App.css';
import Navbar from './Component/Navbar';
import Login from './Component/Login'
import Register from './Component/Register';

function App() {
  return (
    <>
     <Navbar /> 
     <Routes>
      <Route path='/login' element={<Login />}></Route>
      <Route path='/register' element={<Register />}></Route>
     </Routes>
    </>
  );
}

export default App;
