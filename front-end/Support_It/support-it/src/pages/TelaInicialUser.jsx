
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

  

const [stats, setAberto] = useState(false);

  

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
                <button className="button-chamado" onClick={() => setAberto(true)}>Novo Chamado +</button>

                

            </div>
            
          </div> 
          <div className="table-container">

            <Table tipoUsuario="usuario" chamados={chamados} />

          </div>

          {stats && (
           <div className="popup-overlay">

           <form className='popup'>
            <button type="submit" className="button-close" onClick={() => setAberto(false)}>X</button>
            <h3>Novo Chamado</h3>
          
             <p className="popup-description">
             Preencha as informações para registrar sua solicitação.
             </p>
             

             <div className="input-call">

                <label htmlFor="titulo">Titulo</label>
                <input type="text" id="titulo" name="titulo" placeholder="Digite o titulo" required/>

              </div>
              <div className="input-call">

                <label htmlFor="descricao">Descrição</label>
                <textarea type="text" id="descricao" name="descricao" placeholder="Digite a descrição" required/>

              </div>
              <div className="input-call">

                 <label htmlFor="categoria">Categoria</label>
                    <select
                      id="categoria"
                      name="categoria"
                      defaultValue=""
                      required
                    >
                   <option value="" disabled>
                      Selecione uma categoria
                   </option>
                   <option value="1">Hardware</option>
                   <option value="2">Software</option>
                   <option value="3">Rede</option>
                   <option value="4">Acesso e Permissão</option>
                   <option value="5">Infraestrutura</option>
                   <option value="6">Segurança</option>
                   <option value="7">Outro</option>
                   </select>

              </div>

              <button type="submit" className="button-submit">Abrir chamado</button>
              

           </form>
           </div>
              )}
          

        </main>


       </div>

       
    )

}

export default TelaInicialUser