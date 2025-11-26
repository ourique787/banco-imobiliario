# Simulador de Jogo de Tabuleiro

Projeto acadêmico de Estrutura de Dados - simulador de jogo similar ao Banco Imobiliário desenvolvido em Java.

## 🎯 Objetivo

Aplicar estruturas de dados (Lista Ligada Circular e ArrayList) em um jogo funcional de tabuleiro com compra/venda de imóveis.

## 📝 Sobre o Jogo

Os jogadores iniciam com saldo predefinido e movimentam-se pelo tabuleiro lançando dados. O objetivo é acumular o maior patrimônio (saldo + valor dos imóveis) através da compra de propriedades e cobrança de aluguéis. O jogo termina quando o número máximo de rodadas é atingido ou resta apenas um jogador não falido.

## 📦 Estruturas de Dados

### Lista Ligada Circular (Tabuleiro)
**Por que circular?** Representa naturalmente o movimento infinito do tabuleiro. O último nó aponta para o primeiro, eliminando a necessidade de cálculos de módulo e facilitando a detecção de volta completa para recebimento de salário.

**Vantagens sobre Array:** Não precisa calcular índices circulares manualmente. O movimento simplesmente segue os ponteiros.

**Vantagens sobre Lista Simples:** Sem ponteiros nulos. O jogador nunca "termina" o tabuleiro, sempre continua em ciclo.

### ArrayList (Jogadores, Imóveis e Propriedades)
**Por que ArrayList?** Para coleções pequenas (máx 6 jogadores, 40 imóveis) com operações predominantes de listagem completa e adição no final, ArrayList é mais eficiente que LinkedList por localidade de cache e menor uso de memória.

**Operações principais:** Listar todos (iteração), adicionar no final (cadastro), buscar por ID. Todas favorecem ArrayList.

## 🎮 Funcionalidades

- CRUD de jogadores e imóveis
- Movimentação com dados (2d6)
- Compra e aluguel de propriedades
- Sistema de imposto (5% do patrimônio)
- Sistema de restituição (10% do salário)
- Detecção automática de volta completa (recebe salário)
- Sistema de falência
- Ranking final por patrimônio

## 🔧 Lógica de Movimentação e Interação

### Movimentação no Tabuleiro
O jogador avança N casas seguindo os ponteiros da lista circular. Dois dados são lançados (1-6 cada), e a soma determina quantas casas avançar. O sistema percorre N nós seguindo os ponteiros "próximo" até alcançar a nova posição.

### Detecção de Volta Completa
Durante a movimentação, o sistema percorre o caminho exato e verifica se o jogador cruzou o nó inicial. Se passou pelo início (mas não começou nele), o salário é creditado automaticamente antes de executar a ação da casa de destino.

### Interação com as Casas
Após mover, o sistema identifica o tipo de casa e executa a ação correspondente via polimorfismo:

**Casa Início:** Marca o ponto de partida. Quando o jogador passa por aqui ao completar uma volta, recebe o salário.

**Casa Imóvel:** 
- Se disponível: oferece compra ao jogador (verifica saldo suficiente)
- Se ocupada por outro: cobra aluguel (transação atômica: remove do jogador, adiciona ao proprietário)
- Se do próprio jogador: nenhuma ação

**Casa Imposto:** Calcula 5% do patrimônio total (saldo + valor dos imóveis) e debita do jogador. Se não tiver saldo suficiente, declara falência.

**Casa Restituição:** Calcula 10% do salário configurado e credita ao jogador como bônus governamental.

## 💰 Gerenciamento Financeiro

**Patrimônio:** Saldo + soma do valor de todos os imóveis

**Aluguel:** Verificação de proprietário → transação atômica (remove de um, adiciona no outro)

**Imposto:** 5% do patrimônio total

**Falência:** Quando não consegue pagar dívida, todos os imóveis são liberados e o jogador é eliminado



## 📋 Requisitos

- Java JDK 8+
- Mínimo 2 jogadores e 10 imóveis para iniciar

---

**Observação:** Versão individual - não inclui casas Sorte/Revés e Prisão conforme enunciado.

Projeto desenvolvido para a disciplina de Estrutura de Dados - ULBRA Campus Torres
