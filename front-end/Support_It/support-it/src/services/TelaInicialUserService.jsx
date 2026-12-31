
export async function getUserCalls(id){   

            const response = await fetch(`http://localhost:8080/call/user/${id}?page=0&size=10`,
            {
             method: 'GET'
            }
          );

            if(!response.ok){
                throw new Error(`Erro: ${response.status}`);
            }

            const resultado = await response.json();

            return resultado;

}

