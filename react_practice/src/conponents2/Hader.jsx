import React, { useContext } from 'react'
import { DataContext } from '../Context/UserContext'

const Hader = () => {
    const name = useContext(DataContext);

  return (
    <div>
      <h1>Header {name}</h1>
    </div>
  )
}

export default Hader
