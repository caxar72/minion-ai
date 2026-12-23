execute if score @s gm matches 401 run scoreboard players set #p0 v 1
execute if score @s gm matches 401 run scoreboard players set #p1 v 1
execute if score @s gm matches 401 run scoreboard players set #p2 v 1
execute if score @s gm matches 401 run scoreboard players set #p3 v 1
execute if score @s gm matches 401 run scoreboard players set #p4 v 1
execute if score @s gm matches 402 run scoreboard players set #p0 v 2
execute if score @s gm matches 402 run scoreboard players set #p1 v 2
execute if score @s gm matches 402 run scoreboard players set #p2 v 2
execute if score @s gm matches 402 run scoreboard players set #p3 v 2
execute if score @s gm matches 402 run scoreboard players set #p4 v 2
execute if score @s gm matches 403 run scoreboard players set #p0 v 3
execute if score @s gm matches 403 run scoreboard players set #p1 v 3
execute if score @s gm matches 403 run scoreboard players set #p2 v 3
execute if score @s gm matches 403 run scoreboard players set #p3 v 3
execute if score @s gm matches 403 run scoreboard players set #p4 v 3
execute if score @s gm matches 101 run scoreboard players set #p0 v 1
execute if score @s gm matches 102 run scoreboard players set #p0 v 2
execute if score @s gm matches 103 run scoreboard players set #p0 v 3
execute if score @s gm matches 104 run scoreboard players set #p0 v 4
execute if score @s gm matches 111 run scoreboard players set #p1 v 1
execute if score @s gm matches 112 run scoreboard players set #p1 v 2
execute if score @s gm matches 113 run scoreboard players set #p1 v 3
execute if score @s gm matches 114 run scoreboard players set #p1 v 4
execute if score @s gm matches 121 run scoreboard players set #p2 v 1
execute if score @s gm matches 122 run scoreboard players set #p2 v 2
execute if score @s gm matches 123 run scoreboard players set #p2 v 3
execute if score @s gm matches 124 run scoreboard players set #p2 v 4
execute if score @s gm matches 131 run scoreboard players set #p3 v 1
execute if score @s gm matches 132 run scoreboard players set #p3 v 2
execute if score @s gm matches 133 run scoreboard players set #p3 v 3
execute if score @s gm matches 134 run scoreboard players set #p3 v 4
execute if score @s gm matches 141 run scoreboard players set #p4 v 1
execute if score @s gm matches 142 run scoreboard players set #p4 v 2
execute if score @s gm matches 143 run scoreboard players set #p4 v 3
execute if score @s gm matches 144 run scoreboard players set #p4 v 4

execute if score @s gm matches 1..3 run kill @e[type=marker,tag=goal]
execute if score @s gm matches 1 run scoreboard players set #mode v 1
execute if score @s gm matches 2 run scoreboard players set #mode v 0
execute if score @s gm matches 3 run scoreboard players set #mode v 0
execute if score @s gm matches 3 run summon marker ~ ~ ~ {Tags:["goal"]}
execute if score @s gm matches 4 run tp @e[type=husk,tag=mn] ~ -200 ~
execute if score @s gm matches 5 run give @s carrot_on_a_stick[item_name='Жезл командира',custom_data={rod:"y"},enchantment_glint_override=true]
execute if score @s gm matches 6 run scoreboard players set #mode v 2
execute if score @s gm matches 201..203 run function minion:shop
function minion:gear
scoreboard players set @s gm 0
