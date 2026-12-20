
function Table({tipoUsuario}){

    const tickets = {

        usuario:[
            'ID',
            'Descrição',
            'Status',
            'Data de Abertura',
            'Data de Fechamento',
            'Categoria',
            'Tecnico'
        ],


        tecnico:[
            'ID',
            'Descrição',
            'Status',
            'Data de Abertura'
        ],

        chefe:[
            'ID',
            'Descrição',
            'Status',
            'Data de Abertura',
            'Data de Fechamento',
            'Categoria',
            'Tecnico'
        ],

    }

    return(
        <table className="tickets-table">
            <thead>
                <tr>
                    {tickets[tipoUsuario].map((th) => (
                        <th className="ticket-table" key={th}>{th}</th>
                    ))}
                </tr>
            </thead>
            <tbody>
                
            </tbody>
        </table>    
    )

}

export default Table;