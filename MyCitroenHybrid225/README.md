# MyCitroën Hybrid 225

Aplicação Android independente para o Citroën C5 Aircross Hybrid 225 de 2021.

## Estado atual
Base visual de demonstração em Kotlin e Jetpack Compose, com tema escuro tecnológico. Ainda não comunica com o veículo. Os valores de bateria/autonomia são ilustrativos e os comandos remotos estão desativados.

A aplicação oficial MyCitroën não é alterada. Não introduza credenciais Citroën nesta versão.

## Compilar pelo GitHub
1. Abra o separador **Actions** do repositório.
2. Execute o workflow **Build Android APK** (ou faça push de alterações nesta pasta).
3. Aguarde o workflow terminar.
4. Abra a execução concluída e descarregue o artefacto **MyCitroen-Hybrid225-debug-apk**.
5. Extraia o ZIP e instale o APK num dispositivo Android.

O APK é uma compilação de depuração. A instalação poderá exigir autorização para instalar aplicações desta origem.

## Desenvolvimento local
Requisitos: JDK 17, Android SDK 35 e Gradle 8.9. Abra esta pasta no Android Studio ou execute `gradle assembleDebug`.

## Próximas fases
- Integração autenticada para leitura de dados reais.
- Backend seguro para tokens; nunca guardar palavras-passe/PINs em texto simples.
- Comandos remotos individualmente testados, com confirmação explícita.
- Testes no veículo e validação de permissões/serviços Stellantis.

**Não é uma API oficial pública Stellantis.** A integração e os comandos dependem da autenticação, dos direitos da conta e dos serviços remotos ativos.
