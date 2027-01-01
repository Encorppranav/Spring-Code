import { useState } from 'react'
import reactLogo from './assets/react.svg'
import viteLogo from './assets/vite.svg'
import heroImg from './assets/hero.png'
import './App.css'
import { CustomerInfo } from './components/CustomerInfo'
import { BrowserRouter, Route, Routes } from 'react-router-dom'
import { AddCustomerInfo } from './components/AddCustomerInfo'

function App() {
    const [customerData, setCustomerData] = useState([]);
    
        const [form,setForm] = useState({});

  return (
    <BrowserRouter>

      <Routes>

      <Route path ="/" element = {<CustomerInfo 
      customerData = {customerData}
       setCustomerData = {setCustomerData} 
       form = {form}
       setForm = {setForm}
       />}
        />

      <Route path = "/add-customer-info" element = {<AddCustomerInfo 
      customerData = {customerData} 
      setCustomerData = {setCustomerData}
      form = {form}
      setForm = {setForm}
      />
      } 
         />

      

      </Routes>
   
   </BrowserRouter>
   
    
  )
}

export default App
