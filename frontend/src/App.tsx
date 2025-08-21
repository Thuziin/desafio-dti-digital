import React from 'react';
import './App.css';

function App() {
  return (
    <div className="container">
      <header>
        <h1>Notas & Frequências</h1>
        <p className="description">Sistema de gerenciamento de notas e frequência de alunos</p>
      </header>

      <div className="content">
        <section className="form-section">
          <h2 className="form-title">Adicionar aluno</h2>
                <form id="student-form">
                    <div className="form-group">
                        <label>Nome do aluno</label>
                        <input type="text" id="nome" name="nome" required placeholder="Digite o nome completo"/>
                    </div>
                    
                    <div className="form-group">
                        <label>Notas</label>
                        <div className="notas-container">
                            <div>
                                <label>D1</label>
                                <input type="number" id="d1" name="d1" min="0" max="10" step="0.1" placeholder="0-10" required/>
                            </div>
                            <div>
                                <label>D2</label>
                                <input type="number" id="d2" name="d2" min="0" max="10" step="0.1" placeholder="0-10" required/>
                            </div>
                            <div>
                                <label>D3</label>
                                <input type="number" id="d3" name="d3" min="0" max="10" step="0.1" placeholder="0-10" required/>
                            </div>
                            <div>
                                <label>D4</label>
                                <input type="number" id="d4" name="d4" min="0" max="10" step="0.1" placeholder="0-10" required/>
                            </div>
                            <div>
                                <label>D5</label>
                                <input type="number" id="d5" name="d5" min="0" max="10" step="0.1" placeholder="0-10" required/>
                            </div>
                        </div>
                    </div>
                    
                    <div className="form-group">
                        <label >Frequência %</label>
                        <input type="number" id="frequencia" name="frequencia" min="0" max="100" placeholder="0-100" required/>
                    </div>
                    
                    <button type="submit">Salvar</button>
                </form>
        </section>

        <section className="table-section">
          <h2 className="form-title">Registros dos Alunos</h2>
          <table>
            <thead>
              <tr>
                <th>Nome</th>
                <th>Nota D1</th>
                <th>Nota D2</th>
                <th>Nota D3</th>
                <th>Nota D4</th>
                <th>Nota D5</th>
                <th>Média</th>
                <th>Freq.%</th>
              </tr>
            </thead>
              <tbody>

              </tbody>
          </table>
        </section>
      </div>

      <div className="stats">
            <div className="stat-box">
                <h3 className="stat-title">Média da turma em cada disciplina</h3>
            </div>
            
            <div className="stat-box">
                <h3 className="stat-title">Alunos com média acima da média da turma</h3>
            </div>
            
            <div className="stat-box">
                <h3 className="stat-title">Alunos com frequência abaixo de 75%</h3>
            </div>
        </div>
    </div>
  );
}

export default App;