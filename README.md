<H1 align="center">MojoLauncher (a.k.a. MJLauncher)</H1>

<a href="./README_RU.md">Readme на русском</a>

<img src="./app_mojo/src/main/assets/mojo.png" align="left" width="150" height="150" alt="MojoLauncher logo">

[![Android CI](https://github.com/MojoLauncher/MojoLauncher/workflows/Android%20CI/badge.svg)](https://github.com/MojoLauncher/MojoLauncher/actions)
[![GitHub commit activity](https://img.shields.io/github/commit-activity/m/MojoLauncher/MojoLauncher)](https://github.com/MojoLauncher/MojoLauncher/actions)
[![Discord](https://img.shields.io/discord/1365346109131722753.svg?label=&logo=discord&logoColor=ffffff&color=7389D8&labelColor=6A7EC2)](https://discord.gg/VHdwQFsaGX)

* MojoLauncher is a launcher, based on [PojavLauncher](https://github.com/PojavLauncherTeam/PojavLauncher), that allows you to play Minecraft: Java Edition on your Android device!

* It can run almost every version of Minecraft, allowing you to use .jar only installers to install modloaders such as [Forge](https://files.minecraftforge.net/) and [Fabric](http://fabricmc.net/) and mods like [OptiFine](https://optifine.net).

## Navigation
- [Introduction](#introduction)
- [Getting MojoLauncher](#getting-mojolauncher)
- [Building](#building) 
- [Current roadmap](#current-roadmap) 
- [License](#license) 
- [Contributing](#contributing) 
- [Credits & Third party components and their licenses](#credits--third-party-components-and-their-licenses-if-available)

## Introduction 
* MojoLauncher is a Minecraft: Java Edition launcher for Android based on [PojavLauncher](https://github.com/PojavLauncherTeam/PojavLauncher)
* This launcher can launch almost all available Minecraft versions ranging from rd-132211 to 26.x snapshots (including Combat Test versions). 
* Modding via Forge and Fabric are also supported. 

## Getting MojoLauncher

You can get MojoLauncher via four methods:

1. You can get the prebuilt app from the [releases section](http://github.com/mojolauncher/mojolauncher/releases).

2. You can get it from Google Play by clicking on this badge:
[![Google Play](https://play.google.com/intl/en_us/badges/static/images/badges/en_badge_web_generic.png)](https://play.google.com/store/apps/details?id=git.artdeell.mjlaunch)

3. You can get early builds from [Github Actions](http://github.com/mojolauncher/mojolauncher/actions).

4. You can [build](#building) from source.
## Building   
* Build the launcher (it will automatically download all required components)
```
./gradlew :app_mojo:assembleDebug
```
If you are building on Windows:
* Replace `./gradlew` with `.\gradlew.bat`
* Make sure `mojoexec`, `sdl`, `glfw` are symlinked into `app_mojo/src/main/jni/`

## Current roadmap
- [x] Instance system in favor of profiles
- [x] Out-of-the box 1.21.5 support
- [x] mrpack/CurseForge zip import
- [x] LTW: enable compute shader/image extensions
- [x] LTW: resolve issues with Create
- [ ] LTW: switch to a color-renderable format for framebuffers
- [ ] Modpack/mod management tool
- [ ] MMC-compatible instance import
- [ ] Vintage Story support
- [ ] Implement common native library standard

## Known Issues
- Some physical mice may have very slow mouse speed
- On Holy GL4ES, large texture atlases may be distorted (resulting in stretched/blocky textures in modpacks)
- Probably more, that's why we have a bug tracker ;) 

## License
- MojoLauncher is licensed under [GNU LGPLv3](https://github.com/MojoLauncher/MojoLauncher/blob/v3_openjdk/LICENSE).

## Contributing
Contributions are welcome! We appreciate any type of contribution, not only code. For example, you can help the wiki shape up. You can help the [translation](https://mojolauncher.ru/translate/translator.html) too!


Any code change to this repository should be submitted as a pull request. The description should explain what the code does and give steps to execute it.

## Third party components, licenses and sources (when applicable)
- [PojavLauncher](https://github.com/PojavLauncherTeam/PojavLauncher): [GNU LGPLv3 License](https://github.com/PojavLauncherTeam/PojavLauncher/blob/v3_openjdk/LICENSE)
- Android Support Libraries: [Apache License 2.0](https://android.googlesource.com/platform/prebuilts/maven_repo/android/+/master/NOTICE.txt).
- [Holy GL4ES](https://github.com/artdeell/gl4es_extra_extra/): [MIT License](https://github.com/ptitSeb/gl4es/blob/master/LICENSE).
- [OpenJDK](https://github.com/PojavLauncherTeam/openjdk-multiarch-jdk8u): [GNU GPLv2 License](https://openjdk.java.net/legal/gplv2+ce.html).
- [GLFW](https://github.com/MojoLauncher/glfw): [zlib license](https://github.com/MojoLauncher/glfw/blob/glfw34/LICENSE.md)
- [SDL](https://github.com/MojoLauncher/MojoSDL): [zlib license](https://github.com/MojoLauncher/MojoSDL/blob/main/LICENSE.txt)
- [LWJGL2-GLFW](https://github.com/MojoLauncher/lwjgl2-glfw): 3-Clause BSD license
- [LWJGL3](https://github.com/LWJGL/lwjgl3): [BSD-3 License](https://github.com/LWJGL/lwjgl3/blob/master/LICENSE.md).
- [mojoexec](https://github.com/MojoLauncher/mojoexec): [MIT License](https://github.com/MojoLauncher/mojoexec/blob/master/LICENSE)
- [Mesa 3D Graphics Library](https://gitlab.freedesktop.org/mesa/mesa): [MIT License](https://docs.mesa3d.org/license.html).
- [pro-grade](https://github.com/pro-grade/pro-grade) (Java sandboxing security manager): [Apache License 2.0](https://github.com/pro-grade/pro-grade/blob/master/LICENSE.txt).
- [Authlib-Injector](https://github.com/yushijinhun/authlib-injector) (Used for authorisation via ely.by): [AGPL-3.0](https://github.com/yushijinhun/authlib-injector/blob/develop/LICENSE).
- [alsoft](https://github.com/kcat/openal-soft/) (Audio output library): [GNU Library General Public License](https://github.com/kcat/openal-soft/blob/master/COPYING) and [Modified PFFFT](https://github.com/kcat/openal-soft/blob/master/LICENSE-pffft).
- [oboe](https://github.com/google/oboe): [Apache License 2.0](https://github.com/google/oboe/blob/main/LICENSE).
- Thanks to [Mineskin](https://mineskin.eu/) for providing Minecraft avatars.


## Pixelmon Storm Launcher V2 — par 2

- Adicionada uma apresentação de progresso própria para orientação paisagem, com identidade visual Pixelmon Storm.
- Melhoradas as etapas visíveis da instalação CurseForge: preparação, download/verificação dos arquivos, aplicação de overrides e finalização. O downloader existente continua exibindo MB baixados e velocidade quando essa informação está disponível.
- A instalação continua usando o mecanismo CurseForge já presente no Mojo; esta versão não afirma ter instalado/testado o Forge 36.2.34 nem o OptiFine automaticamente.

**Build e teste:** não executados neste ambiente. Gere o APK pelo workflow do GitHub Actions e valide em um aparelho antes de distribuir.


## Pixelmon Storm Launcher V3 — par 3

- Perfil de instalação CurseForge configurado para Minecraft **1.16.5** e Forge **36.2.34**. Manifestos com outra versão de Minecraft ou outro loader são recusados com mensagem clara, em vez de criar uma instalação incompatível.
- O perfil usa o instalador Forge já integrado ao MojoLauncher e seu agente `forge_installer`; o instalador é iniciado na atividade AWT interna do launcher. A conclusão automática ainda precisa ser confirmada em aparelho real.
- A configuração fornecida do Pixelmon foi integrada como asset e é copiada para `config/pixelmon/config.yml` dentro da pasta da instância durante a importação CurseForge. Uma configuração já existente e não vazia nunca é sobrescrita.
- O arquivo incluído foi comparado byte a byte com o `config.yml` fornecido para este projeto.

**Limitações de validação:** não foi possível executar uma compilação Android completa nem testar Forge/Pixelmon em dispositivo neste ambiente. A configuração é copiada para o caminho definido pelo projeto; a leitura efetiva desse YAML pelo Pixelmon 9.1.13 deve ser confirmada no jogo. OptiFine HD U G8 continua fora deste par e não está sendo declarado compatível.


## Pixelmon Storm Launcher V4 — par 4

- O fluxo de OptiFine foi limitado ao build **HD U G8 para Minecraft 1.16.5**. Outras versões não são apresentadas pelo seletor Pixelmon Storm e a criação do instalador valida novamente o alvo e o URL HTTPS. O download e a instalação continuam usando o instalador OptiFine já existente no MojoLauncher.
- **Importante:** o fluxo original do Mojo cria uma instância separada chamada OptiFine; este par ainda não injeta o OptiFine dentro da instância CurseForge/Forge do Pixelmon Storm. A compatibilidade conjunta com Forge 36.2.34 e Pixelmon 9.1.13 não foi certificada em aparelho.
- Os controles touchscreen fornecidos foram adicionados como layout padrão para instalações novas e como layout selecionável **Pixelmon Storm.json**. Arquivos de controle já existentes nunca são sobrescritos.
- O layout foi validado como JSON e usa o formato de controles versão 8, suportado pelo conversor do MojoLauncher.

**Validação:** ZIP íntegro e JSON válido. A compilação Android e os testes em aparelho ainda precisam ser executados; não há APK validado nesta entrega.
