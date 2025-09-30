
import { BrowserRouter as  Routes, Route } from 'react-router-dom';
import './App.css';
import Home from './Component/Home';
import Navbar from './Component/Navbar';
import AddProduct from './Component/AddProduct';
import EditProduct from './Component/EditProduct';

function App() {
  return (
    <>

      <Navbar />
      <Routes>
        <Route path='/' element={<Home/>} ></Route>
        <Route path='/addProduct' element={<AddProduct/>} ></Route>
        <Route path='/editProduct' element={<EditProduct/>} ></Route>
      </Routes>
    </>
  );
}

export default App;
