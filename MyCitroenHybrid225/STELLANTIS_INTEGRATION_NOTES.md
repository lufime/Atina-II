# Integração Stellantis — notas de implementação

## Fonte de referência

A integração comunitária [andreadegiovine/homeassistant-stellantis-vehicles](https://github.com/andreadegiovine/homeassistant-stellantis-vehicles) contém um cliente PSA para Peugeot, Citroën, DS, Opel e Vauxhall. A documentação PSA descreve leitura de estado, wake-up, pré-condicionamento, carregamento e alguns comandos de veículo, sujeitos aos serviços e permissões ativos.

A documentação do projeto declara expressamente que, para PSA, a integração usa os fluxos/API das aplicações móveis e não credenciais B2C oficiais Stellantis disponibilizadas publicamente. Também documenta um serviço remoto de autenticação que simula uma sessão de browser. Esta aplicação Android não deve recolher palavras-passe nem PINs, nem depender automaticamente desse serviço remoto de terceiros.

## O que foi preparado nesta alteração

- Modelos comuns de veículo e telemetria, com campos opcionais.
- Enumeração de marcas Citroën, Peugeot, DS Automobiles, Opel e Vauxhall.
- Contrato `StellantisVehicleProvider` para separar a interface Android do fornecedor de dados.
- Lista explícita de capacidades e comandos remotos possíveis.

## O que ainda NÃO está implementado

- Autenticação PSA/Stellantis.
- Cliente HTTP, endpoints ou renovação de tokens.
- Leitura de dados reais ou sincronização de viagens.
- Envio real de comandos remotos.
- Testes de integração com o C5 Aircross Hybrid 225.

A interface deve continuar a mostrar estado de demonstração até existir um fornecedor autenticado e testado. Campos sem suporte devem permanecer indisponíveis, nunca preenchidos com valores inventados.

## Regras de segurança e compatibilidade

1. Nunca guardar palavras-passe ou PINs em texto simples.
2. Não contornar OTP, consentimento, limites de conta ou controlos de acesso.
3. Não enviar comandos remotos sem confirmação explícita do utilizador.
4. Consultar apenas os dados e comandos disponibilizados para a conta, veículo, país e serviços ativos.
5. Manter a camada PSA separada para que outras famílias Stellantis possam ser adicionadas sem alterar o dashboard.

## Atribuição e licença

O repositório de referência indica licença MIT. Esta alteração prepara uma interface Android independente e não copia diretamente o cliente Python. Antes de portar trechos de código da integração, conservar os avisos de copyright/licença aplicáveis e rever as dependências e serviços externos usados pelo código original.
