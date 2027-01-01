import React, { useEffect, useState } from 'react'
import './customerInfo.css'
import axios from 'axios';
import { Link, useNavigate } from 'react-router-dom';

export const CustomerInfo = ({setCustomerData,customerData,setForm}) => {

  
    const navigate = useNavigate();

    useEffect(() => {
        const fetchData = async () => {
            const response = await axios.get("http://localhost:8484/CRMApp/customerpage")

          //  console.log(response);

             setCustomerData(response.data);
        }

        fetchData();
    }, [])
        
       
        

        
         const updateRecord = async (id)=>
        {
             await axios.get(`http://localhost:8484/CRMApp/customerpage/${id}`)
              .then((response)=> {
                  console.log(response.data)

                  setForm(response.data)
                  
              navigate("/add-customer-info");

              }
            )
            


        }

        
         const deleteRecord = async (id)=>
        {
             await axios.delete(`http://localhost:8484/CRMApp/deletecustomerrecord/${id}`)
              .then((response)=>  {
                    setCustomerData(customerData.filter((c) => c.id !== id))
              }
            )
              .catch((error) => console.log("Error",error))
                
            }

                  
                  
        

            






 console.log(customerData);


    return (
        <div className='customerPage'>
            <h1>Displaying Customer Details</h1>

            <div className="customerInfoTable">



                <Link to="/add-customer-info">
                <button className='addBtn'><span>Add Customer Details</span></button>
                </Link>

                <table>

                    <thead className='tableHeading'>

                

                
                        <tr>
                            <th>First Name</th>
                            <th>Last Name</th>
                            <th>City</th>
                        </tr>

                    </thead>
                    
                     <tbody className='tableContent'>

            {  customerData && (
                customerData.map((data)=>
                {
                    return (
                        
                        <tr key = {data.id}>
                            <td>{data.firstName}</td>
                            <td>{data.lastName}</td>
                            <td>{data.city}</td>
                            <td><button onClick={(e) => updateRecord(data.id)}>Update</button></td>
                            <td><button  onClick={(e) => deleteRecord(data.id)}>Delete</button></td>

                        </tr>

                        
                        

                
                    )
                }
                )
                   
            )
            }       
                </tbody>
                </table>
            </div>

        </div>
    )
}
