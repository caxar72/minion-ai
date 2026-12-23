scoreboard objectives add gm trigger
scoreboard objectives add use minecraft.used:minecraft.carrot_on_a_stick
scoreboard objectives add died deathCount
scoreboard objectives add v dummy
execute unless score #sword v matches 1.. run scoreboard players set #sword v 1
execute unless score #armor v matches 1.. run scoreboard players set #armor v 1
execute unless score #p0 v matches 1.. run scoreboard players set #p0 v 1
execute unless score #p1 v matches 1.. run scoreboard players set #p1 v 1
execute unless score #p2 v matches 1.. run scoreboard players set #p2 v 1
execute unless score #p3 v matches 1.. run scoreboard players set #p3 v 1
execute unless score #p4 v matches 1.. run scoreboard players set #p4 v 1
scoreboard players add #bal v 0
scoreboard players add #wood v 0
scoreboard players add #ore v 0
scoreboard players add #mode v 0
