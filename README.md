# B1GZERAA Mecha — Minecraft 1.20.1 / Forge 47

**Código-fonte v0.1.2.** Esta atualização reorganiza a renderização da armadura para usar as partes animadas do modelo do jogador. Capacete acompanha a cabeça; peitoral acompanha o tronco; ombreiras/braços e placas das pernas acompanham os respectivos membros. Isso é uma armadura 3D sobreposta ao jogador, não uma substituição completa da skin por uma entidade robô independente.

## Controles padrão
- **R** — ativar/desativar modo Mecha (resistência, velocidade e salto)
- **G** — canhão (projétil de flecha; recarga de 8 ticks)
- **H** — míssil (bola de fogo; recarga de 40 ticks)
- Controles podem ser remapeados nas configurações do Minecraft.

Armas só funcionam enquanto o modo Mecha está ativado. Os cooldowns são verificados no servidor.

## Requisitos
- Minecraft Java **1.20.1**
- Minecraft Forge **47.4.29**
- JDK **17**
- Gradle compatível com ForgeGradle 6

## Compilar
Na pasta do projeto, execute:
```powershell
C:\Gradle\gradle-8.8\bin\gradle.bat clean build
```
O JAR será criado em `build/libs/`. Copie o JAR para a pasta `mods` da instância Forge 1.20.1.

## Estado do projeto
- [x] Projeto Forge e metadados
- [x] Packet client/server para ações
- [x] Teclas configuráveis (R/G/H)
- [x] Modo de combate e efeitos
- [x] Protótipos de canhão e míssil
- [x] Cooldowns server-side
- [x] Armadura 3D sobreposta e vinculada às partes animadas do jogador (código atualizado; requer teste no jogo)
- [ ] Transformação animada completa e substituição do jogador por um robô independente
- [ ] HUD de energia/munição
- [ ] Armas/modelos próprios, efeitos sonoros, voo e crafting

**Importante:** esta é uma atualização do código-fonte. A compilação e o teste em Minecraft/Forge ainda precisam ser feitos no computador de desenvolvimento; não foi gerado um JAR testado nesta atualização.
