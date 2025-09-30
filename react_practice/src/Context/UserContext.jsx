import React, { createContext } from 'react'

export const DataContext = createContext();

const UserContext = ({ children }) => {

  const userName = "Nikhil";

  return (
    <div className='text-amber-50'>

      <DataContext.Provider value={userName}>
        {children}
      </DataContext.Provider>

    </div>
  )
}

export default UserContext
