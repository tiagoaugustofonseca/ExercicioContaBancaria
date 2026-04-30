# 🏦 Conta Bancária com Cheque Especial

Exercício de orientação a objetos em Java simulando operações básicas de uma conta bancária com suporte a cheque especial.

## 📚 Sobre o exercicio

O programa simula uma conta bancária via terminal, com menu interativo onde o usuário pode realizar operações como depósito, saque e pagamento de boleto, respeitando as regras de cheque especial.

## 🛠️ Funcionalidades

- Consultar saldo e limite disponível
- Consultar situação do cheque especial
- Depositar dinheiro (com quitação automática de dívida de cheque especial)
- Sacar dinheiro
- Pagar boleto
- Menu interativo em loop até o usuário escolher sair

## 📒Regras de negócio

- O limite do cheque especial é definido **uma única vez** no momento da criação da conta
- Depósito inicial de até R$ 500,00 → cheque especial de R$ 50,00
- Depósito inicial acima de R$ 500,00 → cheque especial de 50% do valor depositado
- Ao usar o cheque especial, uma taxa de 20% é cobrada sobre o valor utilizado
- A taxa é quitada automaticamente no próximo depósito

 Esse exercício foi retirado do Bootcamp da Globant - Java & Spring Boot AI Developer com parceria com a plataforma de ensino DIO. 

## 💻 Como executar

```bash
javac Main.java ContaBanco.java
java Main
```

## 🚧 Estrutura do projeto

```
├── Main.java        # Menu interativo e ponto de entrada
└── ContaBanco.java  # Classe com os atributos e operações da conta
```

## 📶 Aprendizados e dificuldades

### Construtores em Java

Uma das primeiras dificuldades foi entender a diferença entre um **construtor** e um método comum. O construtor tem o mesmo nome da classe e não tem tipo de retorno (nem `void`). No início o método de inicialização estava declarado como `public void contaBancaria(...)`, o que fazia com que os atributos nunca fossem inicializados ao criar um objeto.

```java
// errado
public void contaBancaria(String titular, double depositoInicial) { }

// certo
public ContaBanco(String titular, double depositoInicial) { }
```

### 🪲 Bug no operador de atribuição

No método `sacar()`, havia um bug sutil ao calcular o valor a ser coberto pelo cheque especial:

```java
// errado — modifica valorSaque antes de usar
double usandoCheque = valorSaque -= saldo;

// certo
double usandoCheque = valorSaque - saldo;
```

### 💭 Lógica do depósito

O bloco que adiciona o valor ao saldo estava dentro do `if (chequeEspecialUsado > 0)`, fazendo com que depósitos normais (sem dívida no cheque) não funcionassem. A solução foi mover o `saldo += valorDeposito` para fora do `if`.
