# Sobra Boa

> Conecta comércios com excedente de comida a ONGs e pessoas que precisam.

## 🎯 Problema

Padarias, hortifrútis e restaurantes descartam alimentos bons no fim do dia, enquanto ONGs, abrigos e famílias em vulnerabilidade passam necessidade. Falta uma forma simples e rápida de conectar os dois lados.

## 💡 Solução

Uma aplicação em Java em que o comércio publica o excedente do dia (item, quantidade, horário limite e endereço) e ONGs ou pessoas cadastradas consultam as doações da sua região, reservam e retiram. O doador confirma a retirada e o sistema mantém o histórico.

## ✅ Funcionalidades (MVP)

1. Cadastro e login com dois perfis: **doador** (comércio) e **receptor** (ONG ou pessoa)
2. Publicação de doação com item, quantidade, horário limite de retirada e endereço
3. Listagem das doações disponíveis com filtro por região e reserva (uma doação só pode ser reservada por uma pessoa)
4. Histórico: "minhas doações" para o doador e "minhas reservas" para o receptor, com confirmação de retirada

## 👥 Equipe

- [Victor Chaves] - [Membro]

## 🛠️ Tecnologias

- Linguagem: Java 17 ou superior (testado com Java 21)
- Interface: linha de comando (terminal)
- Persistência: arquivo local (`data/sobraboa.dat`), via serialização Java
- Dependências externas: nenhuma

## 🗂️ Estrutura

```
sobra-boa/
├── README.md
├── .gitignore
└── src/sobraboa/
    ├── Main.java            # menus e interação com o usuário
    ├── Repositorio.java     # regras de negócio e persistência
    ├── Usuario.java         # doador ou receptor (senha guardada como hash SHA-256)
    ├── Doacao.java          # doação e seu status
    ├── TipoUsuario.java     # DOADOR / RECEPTOR
    └── StatusDoacao.java    # DISPONIVEL / RESERVADA / RETIRADA
```

## 🚀 Como Executar

Na pasta do projeto:

```bash
# compilar
javac -encoding UTF-8 -d out src/sobraboa/*.java

# executar
java -cp out sobraboa.Main
```

No Windows, se os acentos aparecerem errados, rode `chcp 65001` antes de executar.

## 🧪 Exemplo de uso

1. Cadastre um **doador** (ex.: uma padaria) e um **receptor** (ex.: uma ONG)
2. Entre como doador e publique uma doação
3. Entre como receptor, veja as doações da sua região e reserve
4. Entre como doador novamente e confirme a retirada

## 🔮 Próximos passos

- Interface gráfica ou web
- Banco de dados em vez de arquivo local
- Notificações de novas doações
- Mapa e avaliação entre usuários
- Testes automatizados

## 📊 Status

🟡 MVP funcional
