
import Header from '../components/Header';
import Sidebar from '../components/Sidebar';
import '../styles/pages/telaInicialStyle.css';
import '../styles/components/header.css';
import '../styles/components/sidebar.css';

function TelaInicial() {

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
            <table className="tickets-table">
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Titulo</th>
                    <th>Descrição</th>
                    <th>Status</th>
                    <th>Data Abertura</th>
                    <th>Data Fechamento</th>
                    <th>Categoria</th>
                    <th>Técinco</th>
                </tr>

            </thead>
            <tbody>

            </tbody>
          </table>
          </div>
          

        </main>


       </div>

       
    )

}

export default TelaInicial