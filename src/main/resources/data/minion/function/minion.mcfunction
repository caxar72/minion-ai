function minion:move
execute at @s if entity @e[type=husk,tag=mn,distance=0.01..0.9] facing entity @e[type=husk,tag=mn,distance=0.01..0.9,limit=1] feet rotated ~ 0 run tp @s ^ ^ ^-0.15 ~ ~
scoreboard players add @s v 1
execute if score @s v matches 12.. at @s run function minion:attack
