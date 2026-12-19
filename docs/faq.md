---
title: FAQ
description: Rounds, guesses in chat, rewards, and files.
sidebar:
  order: 1
---

## Can players still chat while a round runs?

Yes. Every line stays in public chat, guesses included. If someone types `90` during guess-number, everyone sees `90` and the game answers under it with higher or lower.

For complete, trivia, type, reverse, and unscramble, a line counts as an attempt only when it matches an answer, ignoring capitals. For guess-number and math, the whole line has to be an integer. `see you at 12` is never an attempt.

To hide attempts like older versions did, set `chat.hide-wrong-guesses: true`. `chat.hide-correct-answers: true` hides the winning line too. Players without `rexchatgames.play`, and players in `worlds.disabled`, are never hidden.

## The second correct answer got nothing

The first claim wins. The next correct line is told that someone else was first, and it is not paid. Two answers in the same moment still produce one winner.

## The winner left and nobody got the prize

Rewards run on the winner's player scheduler. If that player is gone before the task runs, the round closes. The plugin does not pick a new winner for that round.

## I toggled games off and still won

`/rexchatgames toggle` hides announcements, the title, the action bar, and sounds. It does not take away `rexchatgames.play`. A correct answer still pays. Your own wrong-answer reply and guess-number hints still reach you.

## Unscramble mixed two words together

It should not. `Jungle Sapling` is scrambled as `Jungle` and `Sapling` separately. The space stays between them. If a phrase in `words.yml` uses a character other than a normal space, that character is not a boundary.

## Can a math round divide by zero?

No. A divisor is chosen from the range, skipping `0`. The dividend is a multiple of that divisor, so the answer is a whole number. A range of only `0` uses `1` as the divisor.

## words.yml did not change after reload

That is intentional. Reload reads the file you have. It does not copy the jar over it, and config auto-update does not write it. The same rule applies to `trivia.yml`. New material names appear in memory only.

## A round never starts

Check `settings.min-players`, `worlds.disabled`, and that at least one game is `enabled` with a `weight` above 0. Word games need a non-empty word list. Trivia needs one question with an answer. The automatic timer waits a full interval after enable or reload.

## `%rexchatgames_wins%` is blank

PlaceholderAPI has to be on the server when RexChatGames enables. The token is per player. A player who has never won shows `0`, not a blank, once the expansion is registered.

## Status says never

`/rexchatgames status` stores the moment a type started, in `stats.db`. A type that has not started since the database was created says never. Wins are separate and show under `/rexchatgames top`.
