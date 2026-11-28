# B1GZERAA Mecha — Protótipo jogável (Minecraft 1.20.1 / Forge 47)

**Código-fonte v0.1.1.** Este protótipo adiciona comandos de transformação e disparo, com efeitos de mobilidade/resistência e ataques server-side. Ainda não possui modelo 3D personalizado: a transformação atual é mecânica (efeitos), não uma troca visual de skin.

## Controles padrão
- **R** — ativar/desativar modo Mecha (resistência, velocidade e salto)
- **G** — canhão (projétil de flecha; recarga de 8 ticks)
- **H** — míssil (bola de fogo; recarga de 40 ticks)
- Controles podem ser remapeados nas configurações do Minecraft.

Armas só funcionam enquanto o modo Mecha está ativado. Os cooldowns são verificados no servidor para evitar spam.

## Requisitos de compilação
- Minecraft Java **1.20.1**
- Minecraft Forge **47.4.29**
- JDK **17**
- Gradle compatível com ForgeGradle 6 (o wrapper ainda não está incluído neste pacote)

## Compilar o JAR
1. Instale JDK 17 e Gradle (ou abra o projeto num IDE que configure Gradle).
2. Na pasta do projeto, execute `gradle build`.
3. O arquivo mod será criado em `build/libs/`.
4. Copie o `.jar` para `%appdata%\.minecraft\mods` e inicie o perfil Forge 1.20.1.

## Estado do projeto
- [x] Projeto Forge e metadados do mod
- [x] Packet client/server para ações
- [x] Teclas configuráveis (R/G/H)
- [x] Ativar/desativar modo de combate
- [x] Canhão e míssil protótipos
- [x] Cooldowns server-side
- [ ] Modelo 3D / renderização do robô e animação de transformação
- [ ] HUD de energia/munição
- [ ] Armas próprias, efeitos sonoros, voo e crafting

**Nota de compilação:** o pacote é código-fonte. A compilação não foi executada neste ambiente, pois Gradle não está instalado e o ambiente está sem acesso à rede para baixar o Gradle/Forge. A correção de registro das teclas foi aplicada, mas ainda precisa ser validada no Forge/JDK 17.
