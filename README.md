# WardenRod – Fishing Rods (Paper 1.21.11)

Three single-use fishing rods (1 durability), all in one categorized GUI.

| Rod | What it does when reeled in |
|---|---|
| **Warden Rod** | Summons a Buffed Warden (Strength II, Speed II) at the bobber |
| **Kit Rod** | Wipes your inventory, armor and offhand and gives a full diamond SMP PvP kit |
| **Army Rod** | Summons 48 Piglin Brutes + 10 maxed netherite Zombies (Strength II, Speed II) that never hit you |

## Commands (`/rods`, aliases `/wardenrod`, `/wrod`, `/fishingrods`)
| Command | Who | What |
|---|---|---|
| `/rods` | player | Opens the GUI (pick a category, click the rod) |
| `/rods open <player>` | player or console | Opens the GUI for that player |
| `/rods give <player> <warden\|kit\|army>` | player or console | Gives a rod directly |

## Permissions
- `rods.use` – use the command (default: op)
- `rods.others` – target other players (default: op)

## Tweaks
- Army size: `BRUTE_COUNT` / `ZOMBIE_COUNT` in `ArmySpawner.java`
- Kit contents: `KitGiver.java`
