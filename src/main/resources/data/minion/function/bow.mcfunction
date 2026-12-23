tag @e[type=husk,tag=mn,limit=1,sort=random] add archer
execute at @e[type=husk,tag=mn,tag=archer] if block ~1 ~ ~ #minecraft:replaceable run setblock ~1 ~ ~ crafting_table
tellraw @a {text:"Миньон поставил верстак и сделал лук!",color:"green"}
function minion:gear
