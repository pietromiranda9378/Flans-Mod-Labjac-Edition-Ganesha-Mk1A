# Flan's Mod - LabJac Edition (Ganesha Mk1A)

> **Decompiled & Reconstructed Open Source Project**  
> Base: Minecraft 1.7.10 Forge Mod (`10.13.4.1614-1.7.10`)  
> Origin: `Flans Mod Labjac Edition Ganesha Mk1A.jar` (TAP GANESHA)

---

## 📖 Visão Geral

Este repositório contém a reconstrução completa do código-fonte e dos recursos do mod **Flan's Mod LabJac Edition (Ganesha Mk1A)**, focado no experimento de registro de tiro (hitreg) estilo TACZ (*Timeless and Classics Zero*), predição de tiro no cliente, governança de performance e fusão de sistemas de facção/armas do HBM/HFR e economia.

### Módulos Integrados no JAR:
1. **Flan's Mod Core (`com.flansmod`)**:
   - Sistema de veículos terrestres, aviões e mechas.
   - Sistema de armas, custom sound looping e raytracing de projéteis.
   - Suporte a modelos e animações em formato GLTF (`com.flansmod.client.model.animation.gltf`).
   - Suporte a realidade virtual (`com.flansmod.client.virtualreality`).
   - **Novo:** `ClientShotPrediction` (predição e compensação de lag no cliente).
   - **Novo:** `ClientPerformanceGovernor` (gestor dinâmico de performance e taxa de quadros).

2. **Austria Hungary Mod / HBM Clowder (`com.hfr`, `com.hbm`)**:
   - Sistema de facções territoriais (Clowder).
   - Mísseis balísticos, lançadores, radares (RVI) e blocos lógicos.
   - Armas pesadas, portas e máquinas integradas.

3. **EconomyPlus (`com.LordWeeder.EconomyPlus`)**:
   - Sistema de economia, sincronização e despacho de pacotes de dados.

4. **CoFH Energy API (`cofh.api`)**:
   - Integração com sistemas de energia Redstone Flux (RF).

---

## 📂 Estrutura do Projeto

```text
minecraft modding/
├── src/
│   └── main/
│       ├── java/          # 989 arquivos fonte Java (.java)
│       │   ├── cofh/      # CoFH API
│       │   └── com/
│       │       ├── flansmod/    # Flan's Mod LabJac Edition
│       │       ├── hbm/         # HBM utilitários
│       │       ├── hfr/         # Austria Hungary / Factions
│       │       └── LordWeeder/  # EconomyPlus
│       └── resources/     # 2.212 arquivos de textura, modelos, GUIs e sons
│           ├── assets/
│           │   ├── flansmod/
│           │   └── hfr/
│           ├── mcmod.info
│           └── pack.mcmeta
├── build.gradle           # Script de compilação ForgeGradle 1.2
├── gradle.properties      # Configurações de JVM para o build
├── LICENSE.txt            # Licença CC BY-NC-SA 3.0 (Flan's Mod)
├── LICENSE-LGPLv3.txt     # Licença LGPLv3 (RedstoneFlux API)
└── README.md
```

---

## 🛠️ Como Compilar

### Pré-requisitos:
- **Java JDK 8** (Minecraft 1.7.10 e ForgeGradle 1.2 exigem Java 8 para compilação).
- **Gradle Wrapper** ou Gradle compatível.

### Passos de Configuração do Ambiente de Desenvolvimento:
1. Clone este repositório.
2. Abra o terminal na raiz do projeto e configure o workspace Forge:
   ```bash
   gradle setupDecompWorkspace
   ```
3. Gere o projeto para sua IDE preferida:
   - Para IntelliJ IDEA:
     ```bash
     gradle idea
     ```
   - Para Eclipse:
     ```bash
     gradle eclipse
     ```
4. Para compilar o arquivo `.jar`:
   ```bash
   gradle build
   ```
   O arquivo compilado estará em `build/libs/`.

---

## 📜 Licença e Créditos

- **Autores Originais:** jamioflan, HbMinecraft, LabJac, Baris, TankBill.
- **Licenciamento:**
  - Código e recursos base do Flan's Mod sob licença **Creative Commons Attribution-NonCommercial-ShareAlike 3.0 Unported** ([LICENSE.txt](LICENSE.txt)).
  - RedstoneFlux API sob licença **GNU Lesser General Public License v3** ([LICENSE-LGPLv3.txt](LICENSE-LGPLv3.txt)).
