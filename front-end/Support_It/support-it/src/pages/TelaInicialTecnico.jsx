import Header from '../components/Header';
import Sidebar from '../components/Sidebar';
import Table from '../components/Table';
import '../styles/components/header.css';
import '../styles/pages/telaInicialTecnicoStyle.css';
import '../styles/components/table.css';

function TelaInicialTecnico(){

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
                
                 <Table tipoUsuario="tecnico" />

              </div>

            </div>

           </div>

       </main>
         


       </div> 
        


     )

}

export default TelaInicialTecnico;