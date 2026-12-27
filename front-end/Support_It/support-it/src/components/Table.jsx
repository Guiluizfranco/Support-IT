function Table({ tipoUsuario, chamados }) {

    const tickets = {

        usuario: [
    { nome: 'ID', campo: 'id' },
    { nome: 'Título', campo: 'titulo' },
    { nome: 'Descrição', campo: 'descricao' },
    { nome: 'Status', campo: 'status' },
    { nome: 'Data de Abertura', campo: 'dataAbertura' },
    { nome: 'Data de Fechamento', campo: 'dataFechamento' },
    { nome: 'Categoria ID', campo: 'categoryId' },
    { nome: 'Técnico ID', campo: 'tecnicoId' }
],


        tecnico:[
    { nome: 'ID', campo: 'id' },
    { nome: 'Título', campo: 'titulo' },
    { nome: 'Descrição', campo: 'descricao' },
    { nome: 'Status', campo: 'status' },
    { nome: 'Data de Abertura', campo: 'dataAbertura' },
    { nome: 'Data de Fechamento', campo: 'dataFechamento' },
    { nome: 'Usuario ID', campo: 'userId' }
],

        chefe: [
    { nome: 'ID', campo: 'id' },
    { nome: 'Título', campo: 'titulo' },
    { nome: 'Descrição', campo: 'descricao' },
    { nome: 'Status', campo: 'status' },
    { nome: 'Data de Abertura', campo: 'dataAbertura' },
    { nome: 'Data de Fechamento', campo: 'dataFechamento' },
    { nome: 'Categoria ID', campo: 'categoryId' },
    { nome: 'Técnico ID', campo: 'tecnicoId' }
],

    }

    return(
        <table className="tickets-table">
            <thead>
                <tr>
                    {tickets[tipoUsuario].map((coluna) => (
                       <th className="ticket-table" key={coluna.campo}>
                           {coluna.nome}
                       </th>
                    ))}
                </tr>
            </thead>
            <tbody>
                {chamados.map((chamado) => (
                    <tr key={chamado.id}>

                        {tickets[tipoUsuario].map((coluna) => (
                            <td key={coluna.campo}>
                                {chamado[coluna.campo] ?? '-'}
                            </td>
                        ))}
                        
                    </tr>
                ))}


            </tbody>
        </table>    
    )

}

export default Table;