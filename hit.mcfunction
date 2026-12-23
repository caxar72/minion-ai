execute as @e[type=husk,tag=mn,sort=nearest,limit=1] at @s run tp @s ~ ~0.5 ~
particle minecraft:sweep_attack ~ ~1 ~
execute if score #e2 v matches 1 run data merge entity @s {Fire:100s}
execute if score #e3 v matches 1 at @s run tp @s ~ ~0.6 ~
execute if score #p4 v matches 1 unless score #e1 v matches 1 run damage @s 6 minecraft:magic
execute if score #p4 v matches 1 if score #e1 v matches 1 run damage @s 10 minecraft:magic
execute if score #p4 v matches 2 unless score #e1 v matches 1 run damage @s 9 minecraft:magic
execute if score #p4 v matches 2 if score #e1 v matches 1 run damage @s 13 minecraft:magic
execute if score #p4 v matches 3 unless score #e1 v matches 1 run damage @s 14 minecraft:magic
execute if score #p4 v matches 3 if score #e1 v matches 1 run damage @s 18 minecraft:magic
execute if score #p4 v matches 4 unless score #e1 v matches 1 run damage @s 2 minecraft:magic
execute if score #p4 v matches 4 if score #e1 v matches 1 run damage @s 6 minecraft:magic
execute if data entity @s {Health:0.0f} run scoreboard players add #bal v 1
execute if score #e4 v matches 1 if data entity @s {Health:0.0f} run scoreboard players add #bal v 1
