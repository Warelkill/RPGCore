# RPGCore  ![Java](https://img.shields.io/badge/Java-21-orange) ![Paper](https://img.shields.io/badge/Paper-1.21-blue)
RPGCore is a modern Minecraft made for rpg world, built with Paper and the use of Adventure API.
### Features :
- Players' and Mobs' statistics
- Combat system (in development : 15%)
- Use of Database only. (need to grow the data restriction)
- Custom entities
- Custom items with custom abilities (to create too but have the struct)
- Quests' System (in development : 0%)
- NPCs' System (in development : 0%)
- Parties' System (in development : 0%)

## Compatibility
| Software | Supported |
|---------|-----------|
| Paper | Yes       |
| Spigot | No        |
| Purpur | Untested  |
| Folia | Untested  |

#### Minecraft versions :
- 1.21.x

## How to install ?

1. Download the plugin .jar
2. Put it into the `plugins/` folder
3. Restart / Reload the server
4. Then in the config file add the data needed for the database connection (You can put minecraft as the table name, in order to centralize everything)

## Configuration

```yaml
database:
  url: localhost:3306
  username: root
  password: root
  table_name: rpgcore
```

## Made with
- OpenJDK 26
- Paper API
- Adventure API
- Maven

## More informations
I made this plugin in order to improve in Minecraft Java's plugins' developing.
This project is my first huge solo project of my developing experience, and it's still in development.