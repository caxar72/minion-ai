scoreboard players add @s v 1
particle minecraft:reverse_portal ~ ~1 ~ 0.5 1 0.1 0.02 40 force
execute if score @s v matches 20 run summon husk ~1.5 ~ ~1.5 {Tags:["mn"],IsBaby:1b,PersistenceRequired:1b,Invulnerable:1b,CustomName:"Миньон"}
execute if score @s v matches 35 run summon husk ~-1.5 ~ ~1.5 {Tags:["mn"],IsBaby:1b,PersistenceRequired:1b,Invulnerable:1b,CustomName:"Миньон"}
execute if score @s v matches 50 run summon husk ~1.5 ~ ~-1.5 {Tags:["mn"],IsBaby:1b,PersistenceRequired:1b,Invulnerable:1b,CustomName:"Миньон"}
execute if score @s v matches 65 run summon husk ~-1.5 ~ ~-1.5 {Tags:["mn"],IsBaby:1b,PersistenceRequired:1b,Invulnerable:1b,CustomName:"Миньон"}
execute if score @s v matches 70 run function minion:gear
execute if score @s v matches 100.. run kill @s
execute if score @s v matches 20 run scoreboard players set #mode v 1
