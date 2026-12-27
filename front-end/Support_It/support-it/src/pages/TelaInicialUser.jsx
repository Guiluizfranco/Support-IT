
import Header from '../components/Header';
import Sidebar from '../components/Sidebar';
import Table from '../components/Table';
import '../styles/pages/telaInicialStyle.css';
import '../styles/components/header.css';
import '../styles/components/sidebar.css';
import { useState, useEffect} from 'react';
import { getUserCalls } from '../services/TelaInicialUserService'; 


function TelaInicialUser() {

  const [chamados, setChamados] = useState([]);

  async function dataTable(){

    try{

    const resultado = await getUserCalls(5);

    setChamados(resultado.content);

    }catch(erro){

       console.error('Falha ao buscar chamados:', erro);

    }

  } 

  useEffect(() =>{
    dataTable();
  }, []);


    return (

         <div className="telainicial-page">

          <Sidebar tipoUsuario="usuario" />

        <main className="main-content">

          <Header />

          <div className="filter-container">
            <div className="search-container">

                <input type="text" className="search-call" placeholder="Busque pelo nome e número da chamada..."></input>

            </div>

            <div className="filter-button">

                <button className="button-status">Todos os Status</button>
                <button className="button-categoria">Todas as Categorias</button>
                <button className="button-chamado">Novo Chamado +</button>

            </div>
            
          </div> 
          <div className="table-container">

            <Table tipoUsuario="usuario" chamados={chamados} />

          </div>
          

        </main>


       </div>

       
    )

}

export default TelaInicialUser