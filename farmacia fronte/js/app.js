const apiUrl = 'http://localhost:8084/api/v1/produtos';

document.getElementById('getDataBtn').addEventListener('click', function () {
    const cdProduto = document.getElementById('cdProduto').value;

    if (cdProduto.length !== 0) {
        fetch(`${apiUrl}/${cdProduto}`)
            .then(response => {
                if (!response.ok) {
                    throw new Error("Produto não encontrado, favor inserir um código válido.");
                }
                return response.json();
            })
            .then(data => {
                document.getElementById('result').value = JSON.stringify(data, null, 2);
                document.getElementById('nmProdutoDisplay').value = data.nmProduto;
                document.getElementById('idProdutoDisplay').value = data.cdProduto;
            })
            .catch(error => {
                document.getElementById('result').value = `Erro: ${error.message}`;
            });
    } else {
        fetch(apiUrl)
            .then(response => {
                if (!response.ok) {
                    throw new Error(`Não existe nenhum produto disponível no momento. Código: ${response.status}`);
                }
                return response.json();
            })
            .then(data => {
                document.getElementById('result').value = JSON.stringify(data, null, 2);
                // Aqui, você pode decidir o que mostrar nos campos de texto se vierem vários produtos
                document.getElementById('nmProdutoDisplay').value = '';
                document.getElementById('idProdutoDisplay').value = '';
            })
            .catch(error => {
                document.getElementById('result').value = `Erro: ${error.message}`;
            });
    }
});

// ⚠️ Correções principais abaixo
document.getElementById('sendDataBtn').addEventListener('click', function () {
    const nmProduto = document.getElementById('nmProduto').value;
    const vlProduto = document.getElementById('vlProduto').value;
    const dsBula = document.getElementById('dsBula').value;

    if (nmProduto && vlProduto && dsBula) {
        const payload = {
            nmProduto: nmProduto,
            vlProduto: parseFloat(vlProduto),
            dsBula: dsBula
        };

        fetch(apiUrl, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(payload)
        })
        .then(response => {
            if (!response.ok) {
                throw new Error(`Erro ao enviar dados: ${response.status}`);
            }
            return response.json();
        })
        .then(data => {
            alert('Dados enviados com sucesso!');
            console.log('Resposta da API:', data);
        })
        .catch(error => {
            alert(`Erro: ${error.message}`);
        });
    } else {
        alert('Por favor, preencha todos os campos.');
    }
});
