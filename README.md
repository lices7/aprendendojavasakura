# aprendendojavasakura

Repositório de aprendizado de Java — e é uma árvore na verdade! 🌸

## Árvore Binária de Busca (Binary Search Tree)

O arquivo [`src/Arvore.java`](src/Arvore.java) implementa uma **Árvore Binária de Busca** em Java.

Uma árvore é uma estrutura de dados não-linear hierárquica composta por nós, onde cada nó pode ter filhos à esquerda e à direita.

### Funcionalidades

- **Inserir** um valor na árvore
- **Buscar** um valor na árvore
- **Percurso em ordem** (in-order traversal): visita os nós em ordem crescente

### Como executar

```bash
javac src/Arvore.java -d out
java -cp out Arvore
```

### Exemplo de saída

```
Em ordem: 1 3 4 5 6 7 8 
Buscar 4: true
Buscar 9: false
```