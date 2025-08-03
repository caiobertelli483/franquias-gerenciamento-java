# Sistema de Gerenciamento de Franquias

Sistema de gerenciamento de franquias em Java com foco em OOP.

## Estrutura do Projeto

```
src/
├── model/          # Classes de domínio
├── service/        # Lógica de negócio  
├── view/           # Interações via terminal
└── utils/          # Classes auxiliares
```

## Como Executar

```bash
javac -d bin src/model/*.java src/service/*.java
java -cp bin main.SistemaFranquias
```
