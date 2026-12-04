# BrainrotTrojan

**A fake trojan created by kidenzz, designed to troll streamers. Harmless, creating chaos on desktop screen.**

Inspired by [MEMZ-Trojan](https://github.com/Leurak/MEMZ), BrainrotTrojan is a Java-based prank program featuring chaotic visual effects, absurd memes, unexpected sounds and a whole lot of brainrots.

> ⚠️ **WARNING: This program is highly disruptive.**
>
> Although created as a prank and not designed to steal data or infect other systems, it interferes with Windows desktop behavior, moves the mouse, creates files, modifies the wallpaper, interacts with the Windows Registry and attempts to interfere with system processes.
> The project resoures (brainrot images, wallpaper, icon...) are available to download here: https://drive.google.com/file/d/1i7Nx_avprDlIG9RAbF8E46AmdlJm7qP9/view?usp=sharing
> Check my another repository exclusive for the reverser.

## Features

- **Visual Chaos** — Screen distortions, graphical glitches and unexpected visual effects.
- **Brainrot Overload** — A collection of absurd memes and internet references.
- **Mouse Interference** — Unexpected cursor movements.
- **Desktop Takeover** — Wallpaper replacement and meme-filled desktop.
- **Audio Effects** — Unexpected sounds and alerts.
- **Browser Spam** — Randomly opens selected websites and searches.
- **Fake System Events** — Simulated chaos involving Windows system behavior.
- **Reverter** — A companion executable designed to perform cleanup after the prank.

## 🛠️ Built With

- **Java 17**
- **Maven** — Dependency management and build automation.
- **JNA** — Access to native Windows APIs.
- **ClassGraph** — Resource scanning.

## Requirements

- Windows operating system.
- Java Development Kit (JDK) 17 or newer.
- Apache Maven.

This project relies on Windows-specific APIs and is not intended to run on Linux or macOS.

## Building

Clone the repository:

```bash
git clone https://github.com/kidenzz/BrainrotTrojan.git
```

Navigate to the Maven project directory:

```bash
cd BrainrotTrojan/BrainrotTrojan
```

Build the project:

```bash
mvn clean package
```

The generated JAR file will be available inside the `target/` directory.

**Important:** You need to download the resources and put it to `src/main/resources/` directory before building. Otherwise, the virus will not work correctly.

## Tips

- You can use Launch4J to convert the .jar file to .exe.
- Put the Java17 JRE into the same folder as the executable or .jar, so you don't have to download the setup and install it before execute.

## ⚠️ Disclaimer

BrainrotTrojan is an experimental prank project created for entertainment and educational purposes.

- It is not intended to cause permanent damage or steal personal information.
- It should only be used on systems you own or have explicit permission to experiment with.
- The program can disrupt normal computer operation and may cause data loss or unexpected behavior.
- The reverter should not be considered a guarantee that every system change will be restored.

The author is not responsible for damage, data loss or other consequences resulting from the use or misuse of this software.

## 📜 License

This project is licensed under the [MIT License](LICENSE).

---

*Made with Java, questionable decisions and an unhealthy amount of brainrot.* 💀
