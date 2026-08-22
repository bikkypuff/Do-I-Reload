# Do I Reload?

## The fix for MC-267868!

For quite some time, there's been a bug in Minecraft, where if you open the resource pack menu and don't change anything, the textures still get reloaded. The weird thing is this happens only *once* per session.

Minecraft's code actually **checks if you made a change, but doesn't actually use it to not reload if no change was made**

So what I did is add an **if statement** (and restructure the code a bit), so this is no longer an issue.

Check us out on [Modrinth](https://modrinth.com/mod/do-i-reload) and [CurseForge](https://www.curseforge.com/minecraft/mc-mods/do-i-reload)!


