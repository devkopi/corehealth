# CoreHealth
CoreHealth — a lightweight Spigot plugin to quickly restore player hunger and health with minimal configuration and clear, localizable messages.

---
# Features
- **Commands**: `/feed`, `/heal`, `/corehealth reload`, `/corehealth help`
- **Targeting**: self and other-player support **(configurable)**
- **Localization**: all user-facing strings moved to messages file for easy translation
- **Permissions**: fine-grained permissions for self/others and reload
- **No extra dependencies**: small, easy-to-maintain codebase

---
# Installation
1. Download the plugin from [Spigot](https://www.spigotmc.org/resources/corehealth.130165/) | [Modrinth](https://modrinth.com/plugin/corehealth)
2. Place the plugin in the `plugins` folder of your Spigot server
3. Restart/Start your server

---
# Usage and Commands
- `/feed` - Fill executor hunger to maximum.
- `/heal` - Fill executor health to maximum.
- `/corehealth reload` - Reload the plugin.
- `/corehealth help` - Show the all commands message.

**Behavior summary:** If the command target is the executor, a single self-message confirms the action; if the target is a different player, the executor receives a confirmation that they fed/healed the target and the target receives a message stating they were fed/healed by the executor.

---
# Permissions
- **corehealth.feed** - Allows the executing player to fill their hunger bar to maximum. Any user can run this command by default.
- **corehealth.feed.others** - Allows the executing player to fill another player's hunger bar to maximum. Only players with OP access can run this command by default.
- **corehealth.health** - Allows the executing player to fill their health bar to maximum. Any user can run this command by default.
- **corehealth.health.others** - Allows the executing player to fill another player's health bar to maximum. Only players with OP access can run this command by default.
- **corehealth.reload** - Can be run from the console and is accessible to players who have OP access by default.
---

## License

CoreHealth is released under the GNU Affero General Public License v3.0 (AGPL‑3.0). See the LICENSE file for the full terms.
[![License: AGPL v3](https://img.shields.io/badge/License-AGPL%20v3-blue.svg)](LICENSE)

