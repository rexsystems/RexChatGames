---
title: RexChatGames
description: Chat games for Paper, Purpur, and Folia.
---

RexChatGames runs a chat round on a timer, or when you start one. Seven types are built in. The first correct answer wins, and the reward runs on that player's scheduler.

Messages use MiniMessage. Legacy `&` codes, `&#RRGGBB`, and `#RRGGBB` also work.

Chat stays chat. Answer attempts show in public chat like any other line, and the game reacts to them. You can hide wrong guesses or winning lines with the `chat` section of `config.yml`.

## Files

```
plugins/RexChatGames/
  config.yml
  words.yml
  trivia.yml
  stats.db
```

A reload that changes `config.yml` writes `config.yml.bak.<timestamp>` first, then adds any keys that were missing. Values you already set stay as they are. `words.yml` and `trivia.yml` are created only when they are missing.

## Next

- [Installation](/rexchatgames/getting-started/installation/)
- [Games](/rexchatgames/configuration/games/)
- [Commands](/rexchatgames/reference/commands/)
