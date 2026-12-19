

        function Sidebar({tipoUsuario}){

            const menus = {
                usuario:[
                    'Início',
                    'Chamados',
                    'Novo Chamado',
                    'Meu perfil'
                ],

                tecnico: [
                   'Início',
                   'Meus atendimentos',
                   'Meu perfil'
                ],

                chefe: [
                   'Início',
                   'Todos os chamados',
                   'Técnicos',
                   'Relatórios',
                   'Meu perfil'
                ]


            }

            return(

        <aside className="side-bar">
            <h2 className="sidebar-title">Support-IT</h2>

            <nav className="sidebar-menu">
                
               {menus[tipoUsuario].map((item) => (
                    <a href="#" className="menu-item" key={item}>
                        {item}
                    </a>
                ))}

            </nav>

            <div className="sidebar-footer">
                <a href="#" className="menu-item">
                   <span>⇥
                    Sair
                   </span> 
                </a>
            </div>
        </aside>    

            )

        } 
       

        export default Sidebar;
