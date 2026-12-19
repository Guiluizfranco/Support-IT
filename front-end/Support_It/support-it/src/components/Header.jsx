
function Header(){

    return(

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

    );

}

export default Header;