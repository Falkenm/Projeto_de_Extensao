# Sobra Boa

**Disciplina:** Projeto de Extensão em Desenvolvimento de Sistemas

**Repositório GitHub:** https://github.com/Falkenm/Projeto_de_Extensao

## Equipe

| Nome do Aluno | Matrícula / RA | Papel Principal |
| --- | --- | --- |
| Victor Chaves | 3026200204 | Membro Único |

## 1. Visão Geral do Projeto (Elevator Pitch)

O Sobra Boa é um sistema em Java que conecta comércios com excedente de comida do dia (padarias, hortifrútis, restaurantes) a ONGs e pessoas que precisam de alimento. O doador publica o que sobrou, com quantidade, horário limite de retirada e endereço. O receptor consulta as doações da sua região, reserva e retira no local. Cada doação segue um fluxo claro (disponível, reservada, retirada), que impede duas reservas do mesmo item e deixa o histórico registrado. O valor central é transformar alimento que seria descartado em refeição, com um processo simples e rastreável.

## 2. O Problema e a Motivação

Comércios de alimentação descartam comida própria para consumo no fim do dia, enquanto ONGs, abrigos e famílias em vulnerabilidade têm dificuldade para obter alimento. Falta um canal simples e rápido que mostre o que sobrou, onde e até que horas pode ser retirado.

As estimativas de desperdício no Brasil variam conforme a fonte: cerca de 20 milhões de toneladas de resíduos alimentares por ano, segundo [reportagem do PNUMA](https://www.unep.org/pt-br/noticias-e-reportagens/reportagem/por-dentro-do-esforco-do-brasil-para-acabar-com-o-desperdicio-de), e 46 milhões de toneladas, ou 30% da produção, segundo dados do IBGE citados pela [CNN Brasil](https://www.cnnbrasil.com.br/nacional/brasil-descarta-30-dos-alimentos-produzidos-diz-onu/). As mesmas reportagens citam 27 milhões de pessoas em insegurança alimentar (estimativa do governo, PNUMA) e 8,7 milhões em insegurança alimentar grave (CNN Brasil). Nenhuma das duas informa o ano de referência dos dados.

**Impacto esperado:** reduzir o descarte em comércios locais e dar às ONGs e às pessoas atendidas um canal direto para saber o que está disponível na sua região, com horário e endereço de retirada.

**Validação com usuários:** [descrever aqui as conversas feitas com comerciantes ou ONGs, se houver].

## 3. Objetivos

- **Objetivo Geral:** facilitar a doação de alimentos excedentes de comércios para ONGs e pessoas em necessidade, de forma rápida e rastreável.
- **Objetivos Específicos:**
    - Permitir que comércios publiquem doações com item, quantidade, horário limite de retirada e endereço.
    - Permitir que receptores consultem as doações disponíveis, filtrem por região e reservem.
    - Garantir que cada doação seja reservada por uma única pessoa, por meio de regras de status.
    - Registrar o histórico de doações de cada doador e de reservas de cada receptor.
    - Guardar os dados de forma persistente e proteger as senhas com hash.

## 4. Análise de Concorrentes / Soluções Existentes

As soluções existentes vendem excedente com desconto, operam com coleta centralizada ou atendem grandes redes; o Sobra Boa propõe a doação direta entre comércio e receptor.

| Solução/Concorrente | Pontos Fortes | Pontos Fracos | Nosso Diferencial |
| --- | --- | --- | --- |
| [Food To Save](https://apps.apple.com/BR/app/id1587808176) | App com mapa que reúne padarias, restaurantes, hortifrútis, mercados e docerias; vende "Sacolas Surpresa" com desconto de até 70%, para retirada ou delivery | Foco em venda com desconto ao consumidor; a página não descreve um fluxo de doação a ONGs | Fluxo pensado para doação a ONGs e pessoas em necessidade |
| [Sesc Mesa Brasil](https://sescmesabrasil.sescsp.org.br/conhecer/o-sesc-mesa-brasil) | Programa nacional desde 2003, com 1.100 empresas doadoras e 1.200 instituições atendidas; oferece capacitações | Coleta e distribuição feitas pelo próprio programa; a página não menciona plataforma digital | Publicação e reserva direta entre comércio e receptor, sem central de coleta (em escala de protótipo) |
| [Connecting Food](https://forbes.com.br/forbes-money/2022/10/connecting-food-desperdicio-de-alimentos-em-gigantes-como-assai/) | Foodtech que atende redes e indústrias como Pão de Açúcar, Assaí e Nestlé, com dados e relatórios; 380 organizações atendidas em 116 cidades (2022) | Serviço cobrado, voltado a grandes redes e indústrias, segundo a matéria | Processo simples e sem custo de uso para o comércio de bairro e para quem recebe |

O Sobra Boa é um protótipo acadêmico e não compete em escala com essas iniciativas; o diferencial está no fluxo direto e simples entre quem doa e quem recebe. As informações dos concorrentes vêm das páginas vinculadas; a da Connecting Food é de 2022.

## 5. Escopo e Limitações

O sistema cobre o ciclo completo de uma doação no terminal, mas não tem interface gráfica, rede nem pagamentos.

### 5.1. O que o sistema FAZ (No Escopo)

- Cadastro e login de doadores e receptores, com senha guardada em hash SHA-256
- Publicação de doações com item, quantidade, horário limite, endereço e região
- Listagem das doações disponíveis, com filtro por região
- Reserva de uma doação por um receptor (cada doação só pode ser reservada uma vez)
- Confirmação de retirada pelo doador
- Histórico: "Minhas doações" para o doador e "Minhas reservas" para o receptor
- Persistência dos dados em arquivo local entre execuções

### 5.2. O que o sistema NÃO FAZ (Fora do Escopo/Limitações)

- Não tem interface gráfica nem versão web ou mobile: funciona no terminal
- Não usa banco de dados nem servidor: os dados ficam em um arquivo local, sem uso simultâneo por vários computadores
- Não valida o formato de e-mail, de horário ou de endereço
- Não expira doações cujo horário limite já passou e não permite cancelar uma reserva
- Não envia notificações, não usa mapa e não calcula distâncias
- Não verifica a identidade de comércios e ONGs nem recupera senhas

## 6. Arquitetura e Tecnologias (Tech Stack)

O Sobra Boa é uma aplicação Java de linha de comando, organizada em três camadas (interface, regras de negócio e dados) e sem dependências externas.

- **Front-end:** interface de linha de comando (terminal), com menus em `Main` e leitura via `Scanner`
- **Back-end:** Java 17 ou superior (testado com Java 21); regras de negócio em `Repositorio`, `Doacao` e `Usuario`
- **Banco de Dados:** arquivo local `data/sobraboa.dat`, gravado por serialização Java
- **Segurança:** hash SHA-256 das senhas (`java.security.MessageDigest`)
- **Ferramentas e DevOps:** Git e GitHub, compilação com `javac`, [IDE usada pela equipe]

| Classe | Papel |
| --- | --- |
| `Main` | Menus e interação com o usuário |
| `Repositorio` | Cadastro, doações, buscas e persistência |
| `Usuario` | Doador ou receptor, com senha em hash |
| `Doacao` | Dados da doação e regras de reserva e retirada |
| `TipoUsuario` | Enum DOADOR e RECEPTOR |
| `StatusDoacao` | Enum DISPONIVEL, RESERVADA e RETIRADA |

## 7. Modelagem do Sistema (UML)

**Diagrama de Casos de Uso.** Dois perfis usam o sistema: o doador publica doações, acompanha as suas e confirma retiradas; o receptor consulta as doações da região, reserva e acompanha as suas reservas. Os dois se cadastram e entram na conta.

```mermaid
flowchart LR
    D(["Doador (comércio)"])
    R(["Receptor (ONG ou pessoa)"])
    subgraph S["Sistema Sobra Boa"]
        UC1(["Cadastrar-se e entrar"])
        UC2(["Publicar doação"])
        UC3(["Ver minhas doações"])
        UC4(["Confirmar retirada"])
        UC5(["Consultar doações por região"])
        UC6(["Reservar doação"])
        UC7(["Ver minhas reservas"])
    end
    D --- UC1
    D --- UC2
    D --- UC3
    D --- UC4
    R --- UC1
    R --- UC5
    R --- UC6
    R --- UC7
```

**Diagrama de Classes.** O `Repositorio` guarda `Usuario` e `Doacao` e cuida da persistência; os enums `TipoUsuario` e `StatusDoacao` definem o perfil e o estado. A `Doacao` refere-se aos usuários pelos ids (`doadorId` e `receptorId`).

```mermaid
classDiagram
    class Main {
        +main(args)
    }
    class Repositorio {
        -List~Usuario~ usuarios
        -List~Doacao~ doacoes
        +cadastrarUsuario(...)
        +login(email, senha)
        +publicarDoacao(...)
        +listarDisponiveis(regiao)
        +doacoesDoDoador(id)
        +reservasDoReceptor(id)
        +totalRetiradas()
        +carregar()
        +salvar()
    }
    class Usuario {
        -int id
        -String nome
        -String email
        -String senhaHash
        -TipoUsuario tipo
        -String regiao
        +senhaConfere(senha)
    }
    class Doacao {
        -int id
        -int doadorId
        -String item
        -String quantidade
        -String horarioLimite
        -String endereco
        -String regiao
        -StatusDoacao status
        -Integer receptorId
        +reservar(receptorId)
        +confirmarRetirada()
    }
    class TipoUsuario {
        <<enumeration>>
        DOADOR
        RECEPTOR
    }
    class StatusDoacao {
        <<enumeration>>
        DISPONIVEL
        RESERVADA
        RETIRADA
    }
    Main ..> Repositorio : usa
    Repositorio o-- Usuario : guarda
    Repositorio o-- Doacao : guarda
    Usuario ..> TipoUsuario : tipo
    Doacao ..> StatusDoacao : status
```

## 8. Dificuldades e Desafios Encontrados

Os principais desafios foram técnicos: guardar dados sem banco de dados, impedir reservas duplicadas, proteger as senhas e exibir acentos no terminal.

| Desafio | Como foi tratado |
| --- | --- |
| Persistir dados sem banco de dados | O `Repositorio` inteiro é gravado em arquivo por serialização Java. Se a estrutura das classes mudar, o arquivo antigo não carrega; nesse caso o programa avisa e começa do zero |
| Duas pessoas reservarem a mesma doação | A regra fica em `Doacao.reservar`, que só aceita a reserva se o status for DISPONIVEL e devolve falso nos demais casos |
| Não guardar senhas em texto puro | A senha é transformada em hash SHA-256 no cadastro e comparada no login; falta ainda o uso de salt |
| Acentos aparecendo errados no terminal | Compilação com `-encoding UTF-8` e, no Windows, uso de `chcp 65001` antes de executar |
| Prazo curto | Escopo reduzido a um MVP em terminal, deixando interface gráfica e banco de dados para uma versão futura |

[Acrescentar aqui as dificuldades reais vividas pela equipe durante o desenvolvimento.]

## 9. Próximos Passos (Melhorias Futuras)

A versão 2.0 priorizaria interface gráfica ou web e banco de dados, que destravam o uso por várias pessoas ao mesmo tempo.

- Interface gráfica (JavaFX ou Swing) ou versão web
- Banco de dados (por exemplo SQLite ou PostgreSQL, via JDBC) no lugar do arquivo local
- Expiração automática de doações após o horário limite e cancelamento de reservas
- Validação de e-mail, horário e endereço; recuperação de senha; salt no hash das senhas
- Notificações de novas doações na região do receptor
- Mapa e cálculo de distância entre doador e receptor
- Avaliação entre usuários e verificação de ONGs e comércios
- Painel de impacto, ampliando o contador de doações concluídas que já existe
- Testes automatizados com JUnit

## 10. Instruções de Execução (Como Rodar o Projeto)

O projeto roda com Java 17 ou superior (testado com Java 21) e Git, sem instalar dependências.

1. Clone o repositório e acesse a pasta do projeto:

```bash
git clone https://github.com/Falkenm/Projeto_de_Extensao.git
cd Projeto_de_Extensao
```

2. Compile o código:

```bash
javac -encoding UTF-8 -d out src/sobraboa/*.java
```

3. Execute o programa:

```bash
java -cp out sobraboa.Main
```

No Windows, se os acentos aparecerem errados, rode `chcp 65001` antes de executar. Na primeira execução, cadastre um doador e um receptor; os dados ficam salvos em `data/sobraboa.dat`.

Roteiro de teste: o doador publica uma doação, o receptor a reserva, e o doador confirma a retirada.
