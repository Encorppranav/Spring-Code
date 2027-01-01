import React, { useEffect, useState } from 'react'
import "./AddCustomerInfo.css"
import axios from 'axios';
import { useNavigate } from 'react-router-dom';

export const AddCustomerInfo = ({form,setForm}) => {

    const navigate = useNavigate();

    console.log(form)
        const updateRecord = ()=>
        {

        }

        const HandleSubmit = (e)=>
            {
                e.preventDefault();

            axios.post("http://localhost:8484/CRMApp/addcustomerinfo",form)
            .then((response) =>{
                setForm({})
                console.log("Success")
                navigate("/")                         
            }
        ).catch((error) => console.log("Error",error))
                                                        
        
        }


        const HandleChange = (e) =>{

            const {name,value} = e.target

            {
                setForm((prevState) => (

                    {...prevState,[name] : value}
                )
                )
            }

           
        

        }

        //  useEffect(()=>{
        //         console.log(form)
        //     },[form])
       

  return (
   
    <form className='customerForm' onSubmit={HandleSubmit} >

        <label>First-Name</label>
          <input type='text' name = "firstName" value={form.firstName}  onChange={HandleChange}  />  
          <label>Last-Name</label>
          <input type='text'  name = "lastName" value={form.lastName}  onChange={HandleChange}  /> 
          <label>City</label> 
          <input type='text'  name = "city" value={form.city}  onChange={HandleChange}  />  

          <button className = "submitBtn" type='submit' onClick={(e) => console.log(form)}>Add Customer Detail</button>


    </form>

  )
}
