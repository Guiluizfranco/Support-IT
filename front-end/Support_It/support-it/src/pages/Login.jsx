import '../styles/pages/loginStyle.css';

function Login() {
  
    return (

      <div className="login-page">

        <div className="login-brand">
          <div className="brand-content"> 
 
            <h1>Support-IT</h1>

            <p>Seu suporte técnico em um só lugar</p>

            <div className="brand-footer">Sistema de gerenciamento de chamados</div>

          </div>
        </div>

        <div className="login-content"> 
          <div className="login-container">

            <h2>Bem-vindo(a)!</h2>

            <p className="login-subtitle">Faça login para acessar o sistema</p>

            <form>
              <div className="input-group">

                <label htmlFor="usuario">Usuário</label>
                <input type="text" id="usuario" name="usuario" placeholder="Digite seu usuário" required/>

              </div>

              <div className="input-group">

                <label htmlFor="senha">Senha</label>
                <input type="password" id="senha" name="senha" placeholder="Digite sua senha" required/>

              </div>

              <button type="submit" className="login-button"> Entrar </button>
              
          

            </form>

          </div>
          

        </div>


        

         

      </div>

      
  );

}

export default Login