execute if entity @s[distance=..40] if block ~ ~ ~ #minecraft:replaceable positioned ^ ^ ^0.5 run return run function minion:aim
kill @e[type=marker,tag=goal]
execute positioned ^ ^ ^-0.5 run summon marker ~ ~ ~ {Tags:["goal"]}
particle minecraft:happy_villager ~ ~ ~ 0.3 0.3 0.3 0 30 force
scoreboard players set #mode v 0
