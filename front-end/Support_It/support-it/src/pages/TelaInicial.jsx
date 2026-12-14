import '../styles/telaInicialStyle.css';

function TelaInicial() {

    return (

         <div className="telainicial-page">

            <aside className="side-bar">
            <h2 className="sidebar-title">Support-IT</h2>

            <nav className="sidebar-menu">
                <a href="#" id="inicio" className="menu-item active">
                    
                        Início
                    
                </a>

                <a href="#" className="menu-item">
                    
                        Chamados
                    
                </a>

                <a href="#" className="menu-item">
                    
                        Novo Chamado
                    
                </a>

                <a href="#" className="menu-item">
                    
                         Meu perfil
                   
                </a>   
            </nav>

            <div className="sidebar-footer">
                <a href="#" className="menu-item">
                   <span>⇥
                    Sair
                   </span> 
                </a>
            </div>
        </aside>    

        <main className="main-content">

           <header className="topbar">
                <div>
                    <h1>Olá, usuário!</h1>
                    <p>Acompanhe suas solicitações de suporte</p>
                </div>

                <div className="user-area">
                    <button className="notification-button">
                         🔔
                          <span className="notification-count">2</span>
                    </button>

                    <div className="user-avatar">U</div>
                </div>
          </header>  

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