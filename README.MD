```markdown
# 🩺 Exercício de LPII – Controle de Consultas Médicas

## 📌 Descrição
Este projeto tem como objetivo desenvolver um sistema para **gerenciar consultas médicas**, utilizando **Programação Orientada a Objetos (POO)**.  
O programa realiza **cadastro, listagem e cálculo do valor final** das consultas com base em regras específicas de **pagamento, duração e turno**.

---

## 📂 Estrutura do Projeto
```

src/
├── Interface/
│    └── JFrmConsulta.java      # Interface gráfica
│
├── Negocio/
│    ├── Consulta.java          # Classe principal de consulta
│    ├── NPago.java              # Lógica para consultas não pagas
│    └── Pago.java               # Lógica para consultas pagas
│
├── Persistencia/
│    └── Consultas.java         # Armazenamento e manipulação de dados
│
└── Util/
└── Diversos.java          # Funções auxiliares

```

---

## 📝 Funcionalidades
- Cadastro de consultas com:
  - Número único
  - Nome do paciente
  - Médico
  - Especialidade
  - Turno
  - Data
  - Valor básico
  - Duração
  - Status de pagamento
- Cálculo automático do valor final seguindo as regras definidas
- Listagem de todas as consultas cadastradas
- Exibição do total arrecadado

---

## 📊 Regras de Cálculo do Valor Final

### 🔹 Caso **NÃO PAGO**
| Condição (Duração)      | Alteração no Valor |
|-------------------------|--------------------|
| > 30 minutos            | **-1,22%**         |
| > 20 minutos            | **+1,01%**         |
| > 10 e ≤ 20 minutos     | **+1%**            |
| ≤ 10 minutos            | **Sem alteração**  |

---

### 🔹 Caso **PAGO**
| Condição (Turno)         | Alteração no Valor |
|--------------------------|--------------------|
| Manhã                    | **+1,11%**         |
| Tarde                    | **+0,91%**         |
| Noite                    | **-0,99%**         |

📌 **Desconto adicional**:  
Se a especialidade for **Neurocirurgia** ou **Pediatria**, aplicar **-0,10%** sobre o valor já calculado.

---

## 🧠 Requisitos Técnicos
- Uso de **POO** com classes, objetos, propriedades e métodos adequados
- Garantir que **o número da consulta seja único**
- Estrutura modular separando **Interface**, **Negócio**, **Persistência** e **Utilitários**

---

## 🚀 Possíveis Melhorias Futuras
- Persistência em banco de dados
- Exportação de relatórios em PDF
- Interface gráfica aprimorada com filtros e ordenação

---

## 👨‍💻 Autor João David Ferreira
Projeto acadêmico desenvolvido para a disciplina de **Linguagem de Programação II**.
```
