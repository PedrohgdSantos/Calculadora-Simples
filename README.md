# Calculadora Java

Calculadora desktop com interface gráfica construída com **Java Swing**, sem dependências externas.

---

## Funcionalidades

- Operações básicas: adição, subtração, multiplicação e divisão
- Porcentagem (`%`)
- Troca de sinal (`±`)
- Ponto decimal
- Operações encadeadas — ex.: `2 + 3 + 4 =` resulta em `9`
- Proteção contra divisão por zero

---

## Pré-requisitos

- Java JDK 8 ou superior

Verifique sua instalação com:

```bash
java -version
```

---

## Como executar

Clone o repositório e, dentro da pasta do projeto, rode:

```bash
# 1. Compilar
javac Calculadora.java

# 2. Executar
java Calculadora
```

A janela da calculadora abrirá centralizada na tela.

---

## Como funciona

O projeto é composto por uma única classe, `Calculadora`, que estende `JFrame` e implementa `ActionListener`.

### Interface

| Elemento | Descrição |
|---|---|
| Visor | `JTextField` não editável, alinhado à direita, exibe o número atual |
| Botões | Grade 5×4 gerada dinamicamente a partir de um array de strings |

### Estado interno

| Campo | Tipo | Responsabilidade |
|---|---|---|
| `valorAnterior` | `double` | Primeiro operando da operação pendente |
| `operacao` | `String` | Operador pendente (`+`, `-`, `×`, `÷`) |
| `novoNumero` | `boolean` | Indica se o próximo dígito inicia um número novo |

### Métodos principais

- **`calcular()`** — aplica o operador pendente entre `valorAnterior` e o valor atual do visor e atualiza o display.
- **`formatar(double)`** — remove o `.0` de resultados inteiros (ex.: `4.0` → `4`).

### Exemplo de fluxo: `3 + 5 =`

```
Pressiona 3  →  visor = "3"
Pressiona +  →  valorAnterior = 3, operacao = "+"
Pressiona 5  →  visor = "5"
Pressiona =  →  calcular() → 3 + 5 = 8 → visor = "8"
```

### Operações encadeadas

Ao pressionar um operador enquanto já existe uma operação pendente, `calcular()` é executado automaticamente antes de registrar o novo operador, permitindo sequências como `2 + 3 + 4 = 9`.

---

## Estrutura do Projeto

```
Calculadora_java/
├── Calculadora.java   # Código-fonte
├── Calculadora.class  # Bytecode (gerado após compilação)
└── README.md
```

---

## Tecnologias

- **Java** — linguagem principal
- **Java Swing** — biblioteca de interface gráfica (nativa do JDK)
