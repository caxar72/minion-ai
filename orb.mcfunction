execute unless entity @s[tag=orb] store result entity @s Motion[0] double 0.0004 run data get entity @s Motion[0] 1000
execute unless entity @s[tag=orb] store result entity @s Motion[1] double 0.0004 run data get entity @s Motion[1] 1000
execute unless entity @s[tag=orb] store result entity @s Motion[2] double 0.0004 run data get entity @s Motion[2] 1000
execute unless entity @s[tag=orb] run summon marker ~ ~ ~ {Tags:["om"]}
tag @s add orb
tp @e[type=marker,tag=om,limit=1] ~ ~ ~
scoreboard players add @s v 1
particle minecraft:portal ~ ~ ~ 0.1 0.1 0.1 0.5 10
execute if score @s v matches 9.. run kill @s
