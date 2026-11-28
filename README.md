# TRABALHO_POO

[![Java](https://img.shields.io/badge/Java-JDK%2026-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://openjdk.org/)
[![IDE](https://img.shields.io/badge/IDE-Apache%20NetBeans-1B6AC6?style=for-the-badge&logo=apache-netbeans-ide&logoColor=white)](https://netbeans.apache.org/)
[![Instituição](https://img.shields.io/badge/CEFET--MG-Inform%C3%A1tica-004B8D?style=for-the-badge)](https://www.cefetmg.br/)

Lista de atividades de vetores e matrizes em **Java**, desenvolvida no **Apache NetBeans** para a disciplina de **Programação Orientada a Objetos (POO)** do curso técnico de **Informática** do **CEFET-MG**.

- **Aluno:** Matheus Silva Magri
- **Professor:** MSc. Rodrigo de Lima Cunha

---

## 📋 Atividades

| Atividade | O que faz |
| :---: | :--- |
| **1** | Lê o vetor `A` (10 inteiros) e cria o vetor `B` com `B[i] = A[i] * i` |
| **2** | Lê os vetores `A` e `B` e cria o vetor `C` com a soma de cada posição |
| **3** | Lê 10 inteiros e mostra a soma de todos |
| **4** | Lê 10 inteiros e mostra o percentual de pares e de ímpares |
| **5** | Lê duas notas de 10 alunos, calcula a média e diz se foi aprovado (média >= 7) ou reprovado |
| **6** | Lê 6 inteiros e cria o vetor `B` com `1` para par e `0` para ímpar |
| **7** | Lê 10 inteiros e mostra em ordem crescente (Bubble Sort) |
| **8** | Lê 10 valores `double` e guarda em uma matriz `2x5` |
| **9** | Gera uma matriz `4x4` com números de `0` a `9` e mostra o maior e a posição dele |
| **10** | Lê uma matriz `3x3` de inteiros e conta quantos são pares e quantos são ímpares |
| **Desafio** | Jogo da velha para dois jogadores |

---

## 🛠️ O que precisa

- **Java (JDK)** instalado — o projeto foi desenvolvido com o **JDK 26**.
- **Apache NetBeans**.

---

## 🚀 Como rodar

1. Abra a pasta do projeto no NetBeans (**File > Open Project**).
2. Em **Source Packages**, abra o pacote da atividade (por exemplo, `Atividade1`).
3. Clique com o botão direito no arquivo `.java` e escolha **Run File** (`Shift + F6`).

Cada atividade tem o seu próprio `main` e roda sozinha. O projeto não tem menu, então use **Run File** em vez de **Run Project** (`F6`).

> **⚠️ Atenção à formatação decimal:** Nas notas e nos valores com casas decimais (**Atividades 5 e 8**), use **vírgula**, por exemplo `7,5`. Com ponto (`7.5`) o programa para com erro.

### Regras do Desafio (Jogo da Velha)
- Cada jogador digita a **linha** e a **coluna** (de `1` a `3`).
- O **Jogador 1** é o `X` e o **Jogador 2** é o `O`.
- Se a posição não existir ou já estiver ocupada, o programa avisa e o mesmo jogador joga de novo.
- O jogo termina quando alguém completa uma linha, uma coluna ou uma diagonal, ou quando as 9 casas são preenchidas (**deu velha**).

---

## 🧪 Testes

Cada atividade foi testada com valores de resultado conhecido. Alguns exemplos:

| Atividade | Entrada | Resultado |
| :---: | :--- | :--- |
| **3** | `1 a 10` | Soma `55` |
| **4** | `1 a 10` | `50%` de pares e `50%` de ímpares |
| **7** | `5 3 -2 9 0 3 8 1 7 4` | `-2 0 1 3 3 4 5 7 8 9` |
| **10** | `1 a 9` | `4` pares e `5` ímpares |
| **Desafio** | `X` completa a linha `1` | O jogador 1 (`X`) vence |

A lista completa dos testes está na **seção 4.5** do trabalho.

---

## 📚 Documentação

- **`Trabalho_Cientifico_TRABALHO_POO.docx` e `.pdf`**: O trabalho escrito, no formato de monografia e nas normas da **ABNT**. Contém capa, folha de rosto, folha de aprovação, resumo, abstract, sumário, introdução, referencial teórico, metodologia, resultados, conclusão, referências e um apêndice com o código de cada atividade explicado linha a linha.
- **`Resumao do Trabalho.docx` e `.pdf`**: Resumo para estudar. Para cada exercício mostra o que ele pede, a solução passo a passo, os conceitos usados, um teste de mesa, os erros mais comuns e o código completo.

---

## 📁 Pastas

```text
TRABALHO_POO/
├── src/
│   ├── Atividade1/ ... Atividade10/   # Código de cada atividade
│   └── Desafio/                       # Jogo da velha
├── nbproject/                         # Configuração do projeto no NetBeans
├── build.xml                          # Script do Ant, usado pelo NetBeans para compilar
├── Trabalho_Cientifico_TRABALHO_POO.docx / .pdf
├── Resumao do Trabalho.docx / .pdf
└── README.md
```

As pastas `build/` e `dist/` são criadas pelo NetBeans ao compilar e ficam fora do Git.
