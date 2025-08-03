# Instruções para Criação do Repositório GitHub

## 1. Criar o Repositório no GitHub

1. Acesse [GitHub.com](https://github.com)
2. Clique em "New repository" ou "+"
3. Preencha os dados:
   - **Repository name**: `franquias-gerenciamento-java`
   - **Description**: `Sistema de gerenciamento de franquias em Java com foco em OOP`
   - **Public** ou **Private** (sua escolha)
   - **NÃO** marque "Initialize this repository with a README"
   - **NÃO** adicione .gitignore (já temos um)
   - **NÃO** escolha uma license ainda

## 2. Comandos Git para o Primeiro Commit

Execute os seguintes comandos no terminal (PowerShell) dentro da pasta do projeto:

```powershell
# Inicializar repositório Git
git init

# Adicionar todos os arquivos
git add .

# Fazer o primeiro commit com a mensagem especificada
git commit -m "feat: estrutura inicial do projeto e funcionalidades básicas do Dono"

# Conectar ao repositório remoto (substitua SEU_USUARIO pelo seu username do GitHub)
git remote add origin https://github.com/SEU_USUARIO/franquias-gerenciamento-java.git

# Fazer push do código
git push -u origin main
```

## 3. Verificar se deu certo

Após executar os comandos, acesse o repositório no GitHub e verifique se:
- Todos os arquivos foram enviados
- A estrutura de pastas está correta
- O README.md está sendo exibido
- O commit tem a mensagem correta

## Estrutura que será enviada:

```
franquias-gerenciamento-java/
├── .gitignore
├── README.md
└── src/
    ├── model/
    │   ├── Usuario.java        # Classe abstrata base
    │   ├── Dono.java          # Representa o dono
    │   ├── Gerente.java       # Representa um gerente
    │   ├── Vendedor.java      # Representa um vendedor
    │   └── Franquia.java      # Representa uma franquia
    ├── service/
    │   └── DonoService.java   # Lógica de negócio do dono
    ├── view/
    │   └── SistemaFranquiasApp.java  # Aplicação principal
    └── utils/                 # Pasta vazia para futuras classes auxiliares
```

## 4. Como testar o projeto

Após clonar o repositório:

```bash
# Compilar
javac -d bin src/model/*.java src/service/*.java src/view/*.java

# Executar
java -cp bin view.SistemaFranquiasApp
```
