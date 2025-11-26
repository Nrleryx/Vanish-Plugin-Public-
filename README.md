# VanishPlugin

Lightweight & modern vanish system with actionbar status and tab hide for Minecraft servers.

## Features

- Toggle vanish mode with `/vanish` or `/v`
- Actionbar status indicator
- Hide from tab list
- Hide from other players
- Prevent damage while vanished
- Prevent mob targeting while vanished
- Permission-based system
- Configurable messages

## Commands

- `/vanish` or `/v` - Toggle vanish mode
- `/vanish <player>` - Vanish another player (requires `vanish.others` permission)

## Permissions

- `vanish.use` - Use the vanish command (default: op)
- `vanish.see` - See vanished players (default: op)
- `vanish.others` - Vanish other players (default: op)
- `vanish.*` - All vanish permissions (default: op)

## Configuration

Edit `config.yml` to customize:

```yaml
actionbar:
  enabled: true
  message: "&7You are vanished"

tab-hide: true
allow-damage: false

messages:
  vanished: "&7You are now vanished"
  unvanished: "&7You are no longer vanished"
```

## Building

```bash
mvn clean package
```

The compiled JAR will be in the `target/` directory.

## Requirements

- Spigot/Paper 1.20.1 or higher
- Java 17+

