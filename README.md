# B1GZERAA Mecha — Minecraft 1.20.1 / Forge 47

**Código-fonte v0.2.0.** Esta versão amplia o conjunto visual para formar um mecha de combate preto e vermelho, com silhueta mais larga, cabeça blindada, visor vermelho, peitoral reforçado, mochila de energia, ombreiras, braços e pernas maiores. As peças continuam vinculadas às partes animadas do jogador, então acompanham os movimentos da cabeça, braços e pernas.

**Nota técnica:** nesta etapa o robô é renderizado sobre o jogador em escala ampliada; ainda não é uma entidade independente que anda separada do jogador. A substituição completa por uma entidade própria e a animação de transformação ficam para uma próxima etapa.

## Controles padrão
- **R** — ativar/desativar modo Mecha
- **G** — canhão (projétil; recarga de 8 ticks)
- **H** — míssil (bola de fogo; recarga de 40 ticks)
- Controles podem ser remapeados nas configurações do Minecraft.

As armas só funcionam enquanto o modo Mecha está ativado. Os cooldowns são verificados no servidor.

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
- [x] Mecha ampliado preto/vermelho com peças vinculadas às animações do jogador (código atualizado; requer teste no jogo)
- [ ] Entidade robô independente e transformação animada completa
- [ ] HUD de energia/munição
- [ ] Modelos próprios de armas, efeitos sonoros, voo e crafting

**Importante:** esta atualização altera o código-fonte. A compilação e o teste em Minecraft/Forge ainda precisam ser feitos no computador de desenvolvimento; não foi gerado um JAR testado nesta atualização.
