import Header from '../components/Header';
import Sidebar from '../components/Sidebar';
import Table from '../components/Table';
import '../styles/components/header.css';
import '../styles/pages/telaInicialTecnicoStyle.css';
import '../styles/components/table.css';
import { useState, useEffect} from 'react';
import { getAllTecnicoCall } from '../services/TelaInicialTecnicoService'; 

function TelaInicialTecnico(){

   const [ chamados, setChamados] = useState([]);

    async function tableData(){

      try{

      const resultado = await getAllTecnicoCall(4);

      setChamados(resultado.content);

      }catch(erro){

        console.error('Falha ao buscar chamados:', erro);

      }

    }

    useEffect(() => {tableData();}, []);

     return(
       
       <div className="telainicial-page">

        <Sidebar tipoUsuario="tecnico" />
       
       <main className="main-content">
       
           <Header />

           <div className="main-content">

            <div className="overview">
              <div className="overview-title">

                <h1>Resumo dos chamados</h1>

              </div>
              <div className="overview-itens">
               <div className="up-div">
                
                <div className="aberto">
                  <label id="abertos">999</label>
                </div>
                <div className="em-andamento">
                   <label id="em-andamento">999</label>
                </div>

               </div>
               <div className="down-div">

                <div className="concluidos">
                  <label id="concluidos">999</label>
                </div>
                <button id="abrir-chamado">+ Novo Chamado</button>
               
               </div> 
                

              </div>

            </div>
            <div className="recent-call">
              <div className="recent-call-title">

                <h1>Chamados recentes</h1>
                <a href="#" id="see-all">Ver todos &rarr;</a>

              </div>
              <div className="table-container">
                
                 <Table tipoUsuario="tecnico" chamados={chamados} />

              </div>

            </div>

           </div>

       </main>
         


       </div> 
        


     )

}

export default TelaInicialTecnico;