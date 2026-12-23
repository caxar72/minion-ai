scoreboard players set @s v 0
execute if score #mode v matches 0 as @e[type=!player,tag=!mn,type=!marker,type=!item,type=!experience_orb,type=!armor_stand,type=!snowball,distance=..2.5,limit=1,sort=nearest] run function minion:hit
execute if score #mode v matches 1.. unless entity @s[tag=archer] as @e[type=#minion:danger,tag=!mn,distance=..2.5,limit=1,sort=nearest] run function minion:hit
execute if score #mode v matches 1.. if entity @s[tag=archer] if entity @e[type=#minion:danger,tag=!mn,distance=..12] facing entity @e[type=#minion:danger,tag=!mn,limit=1,sort=nearest] eyes run particle minecraft:crit ^ ^1 ^2 0.1 0.1 0.6 0.3 20
execute if score #mode v matches 1.. if entity @s[tag=archer] as @e[type=#minion:danger,tag=!mn,distance=..12,limit=1,sort=nearest] run function minion:hit
