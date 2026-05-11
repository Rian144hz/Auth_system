# Sistema de Autenticação com Generics Delimitados

<p align="left">
  <img src="https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white" alt="Java Badge">
  <img src="https://img.shields.io/badge/Ubuntu-E95420?style=for-the-badge&logo=ubuntu&logoColor=white" alt="Ubuntu Badge">
</p>

## Sobre o Projeto
Este projeto foi desenvolvido para praticar a implementação de **Generics Delimitados** em Java. O objetivo é criar um sistema de acesso que valide diferentes entidades (Motoristas e Passageiros) garantindo a segurança de tipos (Type Safety) e aplicando regras de negócio específicas através de polimorfismo.

## Conceitos Aplicados
* **Generics Delimitados (`<T extends Autenticavel>`)**: Restrição de tipos para garantir que apenas classes autorizadas utilizem o serviço.
* **Polimorfismo e Interfaces**: Uso de contratos para padronizar métodos de identificação.
* **Downcasting Seguro**: Uso de `instanceof` para verificar tipos específicos e acessar métodos exclusivos de subclasses.
* **Arquitetura em Camadas**: Separação clara entre modelos, interfaces, serviços e aplicação.

## Estrutura de Pastas
```text
src/
├── application/    # Classe Main para testes
├── interfaces/     # Contrato Autenticavel
├── model/          # Classes de domínio (Motorista, Passageiro, Onibus)
└── service/        # Lógica genérica de acesso
