execute if score @s gm matches 201 store result score #roll v run random value 1..4
execute if score @s gm matches 201 if score #roll v matches 1 run tellraw @s {text:"Выпало: Острота V. Нажми Купить",color:"light_purple"}
execute if score @s gm matches 202 if score #roll v matches 1 if score #bal v matches 1.. run scoreboard players set #e1 v 1
execute if score @s gm matches 201 if score #roll v matches 2 run tellraw @s {text:"Выпало: Заговор огня II. Нажми Купить",color:"light_purple"}
execute if score @s gm matches 202 if score #roll v matches 2 if score #bal v matches 1.. run scoreboard players set #e2 v 1
execute if score @s gm matches 201 if score #roll v matches 3 run tellraw @s {text:"Выпало: Отдача II. Нажми Купить",color:"light_purple"}
execute if score @s gm matches 202 if score #roll v matches 3 if score #bal v matches 1.. run scoreboard players set #e3 v 1
execute if score @s gm matches 201 if score #roll v matches 4 run tellraw @s {text:"Выпало: Добыча III. Нажми Купить",color:"light_purple"}
execute if score @s gm matches 202 if score #roll v matches 4 if score #bal v matches 1.. run scoreboard players set #e4 v 1
execute if score @s gm matches 202 unless score #roll v matches 1.. run return run tellraw @s "Сначала крути"
execute if score @s gm matches 202 unless score #bal v matches 1.. run return run tellraw @s "Не хватает убийств"
execute if score @s gm matches 202 run scoreboard players remove #bal v 1
execute if score @s gm matches 202 run scoreboard players set #roll v 0
tellraw @s {text:"Баланс: ",color:"gold",extra:[{score:{name:"#bal",objective:"v"}}]}
