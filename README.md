<h1 align="center">Teak's Tweaks</h1>

<p align="center">
  <strong>150+ configurable tweaks for Minecraft servers.</strong>
</p>

<p align="center">
  <a href="https://github.com/teakivy/teaks-tweaks-stats/blob/master/counts.json">
  <img src="https://img.shields.io/endpoint?url=https%3A%2F%2Fraw.githubusercontent.com%2Fteakivy%2Fteaks-tweaks-stats%2Fmaster%2Fdownloads.json&style=flat-square" alt="Total Downloads">
</a>
  <a href="https://modrinth.com/plugin/teaks-tweaks/versions"><img alt="Latest version" src="https://img.shields.io/modrinth/v/Xdn5t532?style=flat-square&amp;logo=modrinth&amp;logoColor=white&amp;label=Version&amp;color=00AF5C"></a>
  <a href="https://github.com/teakivy/teaks-tweaks/stargazers"><img alt="GitHub stars" src="https://img.shields.io/github/stars/teakivy/teaks-tweaks?style=flat-square&amp;logo=github&amp;logoColor=white&amp;color=E3B341"></a>
  <a href="LICENSE"><img alt="MIT license" src="https://img.shields.io/github/license/teakivy/teaks-tweaks?style=flat-square&amp;color=blue"></a>
  <a href="https://dsc.gg/teakivy"><img alt="Discord" src="https://img.shields.io/badge/Discord-Support-5865F2?style=flat-square&amp;logo=discord&amp;logoColor=white"></a>
</p>

<p align="center">
  <a href="https://modrinth.com/plugin/teaks-tweaks">Download</a> |
  <a href="https://github.com/teakivy/teaks-tweaks/wiki">Wiki</a> |
  <a href="https://dsc.gg/teakivy">Discord</a> |
  <a href="https://github.com/teakivy/teaks-tweaks/issues">Report a bug</a>
</p>

Teak's Tweaks is a modular plugin for [Paper](https://papermc.io/) with over 150 gameplay, quality-of-life, and crafting tweaks.

Originally inspired by [Vanilla Tweaks](https://vanillatweaks.net/), the plugin includes both recreated datapacks and original features. Each tweak can be enabled, disabled, and configured independently, allowing you to customize your server without installing dozens of separate plugins.

No client-side mods are required.

### Why a Plugin?

While datapacks are a great way to customize Minecraft, those that rely on constant checks and repeating commands can introduce unnecessary server lag.

Using Paper's API allows Teak's Tweaks to take advantage of event-driven mechanics, reducing the need for constant checks while providing greater flexibility, more configuration options, and improved player interfaces.

## ✨ Features

- Enable or disable each tweak independently.
- Customize individual features through YAML configuration and additional data files.
- Control access to supported features and commands through permissions.
- Server-side installation.
- Localized messages and PlaceholderAPI integration.

For a complete list of tweaks and their configuration options, see the [Wiki](https://github.com/teakivy/teaks-tweaks/wiki) or browse the [default configuration](src/main/resources/config.yml).

## 📦 Installation

Teak's Tweaks is developed for [Paper](https://papermc.io/). Check the [available versions on Modrinth](https://modrinth.com/plugin/teaks-tweaks/versions) to find a release compatible with your Minecraft version.

1. Download the appropriate `.jar` file from [Modrinth](https://modrinth.com/plugin/teaks-tweaks/versions).
2. Place it in your server's `plugins/` directory.
3. Start the server to generate the configuration files.
4. Open `plugins/TeaksTweaks/config.yml` and enable the tweaks you want.
5. Save the configuration and restart the server.

## ⚙️ Configuration

Gameplay features are listed under `packs`, while recipe changes are listed under `crafting-tweaks`. Change `enabled` to `true` for any tweak you want to use.

For example, to enable mob head drops, configure player head drops, and allow universal dyeing:

```yaml
packs:
  more-mob-heads:
    enabled: true
  player-head-drops:
    enabled: true
    display-killer: true

crafting-tweaks:
  universal-dyeing:
    enabled: true
```

Edit the corresponding entries in your existing configuration rather than replacing the entire file. Many tweaks have additional options, and some can be customized further in the plugin's `data/` directory. Restart the server after making changes.

## 🛠️ Development

Teak's Tweaks is written in Java using the Paper API and built with Gradle (Kotlin DSL). Its modular structure allows individual gameplay mechanics, commands, and recipes to be managed separately.

The current source requires JDK 25. Older releases may use different Java and Minecraft versions.

### Building From Source

```bash
git clone https://github.com/teakivy/teaks-tweaks.git
cd teaks-tweaks
./gradlew build
```

Build artifacts are generated in `build/libs/` by default.

### Running a Development Server

```bash
./gradlew runServer
```

This uses the run-paper Gradle plugin to start a local Paper server for development and testing.

*On Windows, use `gradlew.bat` instead of `./gradlew` (in PowerShell, `./gradlew.bat`).*

## 💬 Support & Contributing

For questions or help with the plugin, join the [Discord server](https://dsc.gg/teakivy). Bugs and feature requests can be submitted through [GitHub Issues](https://github.com/teakivy/teaks-tweaks/issues).

When reporting a bug, please include your Minecraft version, server software and version, Teak's Tweaks version, relevant configuration, and steps to reproduce the issue. Include any relevant errors from the server log, with sensitive information removed.
You can use `/teakstweaks paste` to generate a link containing the plugin's configuration and relevant server logs.

Pull requests and translations are welcome. For larger changes, consider using the [Discord](https://dsc.gg/teakivy) first to discuss the idea/implementation.

## 📄 Credits & License

Developed and maintained by [TeakIvy](https://github.com/teakivy), with thanks to the community for feedback, translations, and contributions.

The original inspiration for the project was [Vanilla Tweaks](https://vanillatweaks.net/). Teak's Tweaks is an independent project and is not affiliated with the Vanilla Tweaks team. Please use the support channels linked above for plugin-related issues.

Teak's Tweaks is licensed under the [MIT License](LICENSE).
