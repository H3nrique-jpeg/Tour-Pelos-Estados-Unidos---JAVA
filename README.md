# Tour pelos Estados Unidos — Java

Sistema de planejamento de rotas entre cidades dos Estados Unidos, desenvolvido em Java utilizando estruturas de dados, grafos e matriz esparsa.

## Sobre o projeto

Uma agência de viagens deseja ajudar seus clientes a conhecer os Estados Unidos. Para isso, o sistema permite trabalhar com uma rede de cidades conectadas por estradas, considerando as distâncias entre elas.

O objetivo proposto é encontrar percursos que minimizem a distância percorrida, permitindo que o viajante visite as cidades desejadas e retorne à cidade de partida.

Este projeto foi desenvolvido como atividade acadêmica, com foco na aplicação prática de estruturas de dados e algoritmos de grafos.

## Funcionalidades implementadas

- Cadastro e remoção de cidades.
- Cadastro de estradas entre cidades.
- Representação das conexões por meio de um grafo.
- Armazenamento das conexões em uma matriz esparsa.
- Consulta e visualização das cidades e conexões.
- Cálculo do menor caminho entre duas cidades utilizando o algoritmo de Dijkstra.
- Exibição dos trechos e da distância total do percurso.

## Tecnologias e conceitos

- **Java**
- Grafos e arestas ponderadas.
- Listas simplesmente encadeadas.
- Matriz esparsa.
- Algoritmo de Dijkstra.
- Programação genérica.

## Estrutura do projeto

A implementação utiliza classes próprias para representar e manipular as estruturas de dados:

| Classe | Responsabilidade |
|---|---|
| `Grafo` | Gerenciamento dos vértices e arestas. |
| `Vertice` | Representação das cidades. |
| `Aresta` | Representação das estradas e distâncias. |
| `MatrizEsparsa` | Armazenamento das conexões existentes. |
| `ElementoMatriz` | Representação de cada conexão na matriz. |
| `ListaSimplesDesordenada` | Estrutura de lista encadeada. |
| `Percurso` | Cálculo do menor caminho. |
| `Main` | Interface de interação pelo terminal. |

## Objetivo acadêmico

Aplicar conceitos de estruturas de dados e algoritmos para resolver um problema de planejamento de rotas, explorando a representação de grafos, a economia de memória proporcionada por matrizes esparsas e a busca pelo menor caminho.

---

# USA Road Trip — Java

A route-planning system for cities across the United States, developed in Java using data structures, graphs, and sparse matrices.

The project focuses on representing connections between cities and calculating shortest paths using Dijkstra's algorithm.

### Main concepts
- Graphs and weighted edges.
- Singly linked lists.
- Sparse matrices.
- Dijkstra's shortest-path algorithm.
- Generic programming.

**Academic project — Data Structures and Algorithms.**
