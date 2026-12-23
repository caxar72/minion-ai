execute if block ~ ~ ~ #minecraft:logs run scoreboard players add #wood v 1
execute unless block ~ ~ ~ #minecraft:logs if block ~ ~ ~ #minion:res run scoreboard players add #ore v 1
execute if block ~ ~ ~ #minion:res run setblock ~ ~ ~ air destroy
kill @s
function minion:grow
