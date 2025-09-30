
import ReactDOM from 'react-dom/client'
import './index.css'
import App from './App.jsx'
// import { BrowserRouter } from 'react-router-dom'
import UserContext from './Context/UserContext.jsx'

ReactDOM.createRoot(document.getElementById('root')).render(

  <UserContext>
    <App />
  </UserContext>

  // <BrowserRouter>
  //   <App />
  // </BrowserRouter>


)
