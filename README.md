# B1GZERAA Mecha — Minecraft 1.20.1 / Forge 47

**Código-fonte v0.3.0 (em desenvolvimento).** O projeto agora possui uma entidade de robô independente e montável, com modelo articulado próprio, dimensões maiores que as de um jogador e blindagem usando a textura do mod.

## Controles padrão
- **R** — entrar/sair do mecha
- **WASD** — movimentar o robô
- **Espaço** — salto
- **G** — disparar canhão
- **H** — disparar míssil
- Controles podem ser remapeados nas configurações do Minecraft.

O mecha é criado e controlado no servidor. As armas só funcionam enquanto o jogador estiver pilotando o robô; os cooldowns são verificados no servidor.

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
- [x] Entidade independente de mecha, montável e sincronizada pelo Forge
- [x] Modelo 3D articulado de cabeça, tronco, braços e pernas
- [x] Teclas R/G/H
- [x] Movimento básico do piloto e salto
- [x] Protótipos de canhão e míssil
- [ ] Animação visual de transformação (entrada/saída)
- [ ] Textura militar final revisada no jogo
- [ ] HUD de energia/munição, efeitos sonoros e balanceamento

**Importante:** o código foi atualizado no GitHub, mas ainda precisa passar pela compilação e pelo teste dentro do Minecraft/Forge. Não considere este código um JAR pronto até esses testes terminarem.
