import React from 'react'

const Card = (props) => {
  return (
    <div className='bg-white text-black inline-block mr-2 p-6 text-center'>
      <h1> {props.name}</h1>
      <h2>{props.city} , {props.age}</h2>
      <button> Add friend </button>
    </div>
  )
}

export default Card
