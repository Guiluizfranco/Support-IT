import '../styles/pages/loginStyle.css';
import TelaInicialUser from '../pages/TelaInicialUser';
import { useNavigate } from 'react-router-dom';

function Login() {

  const navigate = useNavigate();

  async function login(){
    
    const email = document.getElementById('email').value;
    const password = document.getElementById('senha').value;

    const data = {email, password};
         

    try{

      const response = await fetch('http://localhost:8080/login',{
        method: 'POST',
        headers: {
          'Content-Type': 'application/json'
        },
        body: JSON.stringify(data)
      });

      if (!response.ok){
        alert('E-mail ou senha incorretos!');
      }

      const resultado = await response.json();
      const perfil = resultado?.message;

      if(perfil === "usuario"){
         navigate('/inicio-usuario');
      
      }else if(perfil === "tecnico"){
        
        navigate('/inicio-tecnico');

      }

    }catch(erro){

      console.error('Falha ao enviar:', erro);

    }
    
  }
  
  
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

            <form onSubmit={(e) => {e.preventDefault();login();}}>
              <div className="input-group">

                <label htmlFor="email">E-mail</label>
                <input type="text" id="email" name="email" placeholder="Digite seu e-mail" required/>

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