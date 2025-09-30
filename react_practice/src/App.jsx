import React, { useContext } from 'react'
import Hader from './conponents2/Hader'
import Body from './conponents2/Body'
import Footer from './conponents2/Footer'
import { DataContext } from './Context/UserContext'

const App = () => {

  const data = useContext(DataContext);
  console.log(data);

  return (
    <div>
      <h1>App.js - {data} </h1>
      <Hader />
      <Body />
      <Footer />
    </div>
  )
}

export default App
