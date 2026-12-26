
import Header from '../components/Header';
import Sidebar from '../components/Sidebar';
import Table from '../components/Table';
import '../styles/pages/telaInicialStyle.css';
import '../styles/components/header.css';
import '../styles/components/sidebar.css';
import { useState, useEffect} from 'react';


function TelaInicialUser() {

    const [chamados, setChamados] = useState([]);
    
    async function tableData(){

      const id = 5;

      try{

      const response = await fetch( `http://localhost:8080/call/user/${id}?page=0&size=10`,{
        method: 'GET'
      });

      if (!response.ok){
        throw new Error(`Erro: ${response.status}`);
      }

    const resultado = await response.json();

    console.log('Resposta completa do Java:', resultado);
    console.log('Chamados recebidos:', resultado.content);

    setChamados(resultado.content);
      

    }catch(erro){

      console.error('Falha ao enviar:', erro);

    }
    }

    useEffect(() => {
        tableData();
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