tag @a[scores={died=1..}] remove gp_start
scoreboard players reset @a died
execute as @a[tag=!gp_start,nbt={Health:20.0f}] at @s run function minion:start
scoreboard players enable @a gm
execute as @a[scores={gm=1..}] at @s run function minion:menu
execute as @a[scores={use=1..}] at @s if items entity @s weapon.* carrot_on_a_stick[custom_data~{rod:"y"}] anchored eyes positioned ^ ^ ^ run function minion:aim
scoreboard players set @a use 0
execute as @e[type=snowball,nbt={Item:{components:{"minecraft:custom_data":{orb:"y"}}}}] at @s run function minion:orb
execute as @e[type=marker,tag=om] at @s unless entity @e[type=snowball,tag=orb] run function minion:open
execute as @e[type=marker,tag=portal] at @s run function minion:portal
execute as @e[type=husk,tag=mn] at @s run function minion:minion
