# VoidGenerator

A lightweight void world generator for [PowerNukkitX](https://github.com/PowerNukkitX/PowerNukkitX) 2.0+.

## Installation

Download the latest JAR from [Releases](../../releases) and place it in your server's `plugins/` folder.

## Usage

### Manual World Config

Set the generator to `void` in your world's `config.json`:

```json
{
  "generators": {
    "0": {
      "name": "void"
    }
  }
}
```

### WorldManager Plugin

Also works with world manager plugins that support custom generators:

```
/world create <worldname> void
```

## Building

```bash
mvn clean package
```

Output: `target/VoidGenerator-1.0.0.jar`