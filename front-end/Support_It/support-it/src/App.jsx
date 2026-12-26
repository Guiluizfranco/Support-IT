import { useState } from 'react'
import { BrowserRouter, Routes, Route } from 'react-router-dom';
import './App.css'
import Login from './pages/Login'
import TelaInicialTecnico from './pages/TelaInicialTecnico'
import TelaInicialUser from './pages/TelaInicialUser'

function App() {

  return (

    <BrowserRouter>

    <Routes>

         <Route path="/" element={<Login />} /> 
         <Route path="/inicio-usuario" element={<TelaInicialUser />} /> 
         <Route path="/inicio-tecnico" element={<TelaInicialTecnico />} /> 
    
    </Routes>

    
    
    </BrowserRouter>

  )
}

export default App
