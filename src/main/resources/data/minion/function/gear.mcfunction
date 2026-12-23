execute if score #p0 v matches 1 as @e[type=husk,tag=mn] run item replace entity @s armor.head with iron_helmet
execute if score #p0 v matches 2 as @e[type=husk,tag=mn] run item replace entity @s armor.head with diamond_helmet
execute if score #p0 v matches 3 as @e[type=husk,tag=mn] run item replace entity @s armor.head with netherite_helmet
execute if score #p0 v matches 4 as @e[type=husk,tag=mn] run item replace entity @s armor.head with air
execute if score #p1 v matches 1 as @e[type=husk,tag=mn] run item replace entity @s armor.chest with iron_chestplate
execute if score #p1 v matches 2 as @e[type=husk,tag=mn] run item replace entity @s armor.chest with diamond_chestplate
execute if score #p1 v matches 3 as @e[type=husk,tag=mn] run item replace entity @s armor.chest with netherite_chestplate
execute if score #p1 v matches 4 as @e[type=husk,tag=mn] run item replace entity @s armor.chest with air
execute if score #p2 v matches 1 as @e[type=husk,tag=mn] run item replace entity @s armor.legs with iron_leggings
execute if score #p2 v matches 2 as @e[type=husk,tag=mn] run item replace entity @s armor.legs with diamond_leggings
execute if score #p2 v matches 3 as @e[type=husk,tag=mn] run item replace entity @s armor.legs with netherite_leggings
execute if score #p2 v matches 4 as @e[type=husk,tag=mn] run item replace entity @s armor.legs with air
execute if score #p3 v matches 1 as @e[type=husk,tag=mn] run item replace entity @s armor.feet with iron_boots
execute if score #p3 v matches 2 as @e[type=husk,tag=mn] run item replace entity @s armor.feet with diamond_boots
execute if score #p3 v matches 3 as @e[type=husk,tag=mn] run item replace entity @s armor.feet with netherite_boots
execute if score #p3 v matches 4 as @e[type=husk,tag=mn] run item replace entity @s armor.feet with air
execute if score #p4 v matches 1 as @e[type=husk,tag=mn] run item replace entity @s weapon.mainhand with iron_sword
execute if score #p4 v matches 2 as @e[type=husk,tag=mn] run item replace entity @s weapon.mainhand with diamond_sword
execute if score #p4 v matches 3 as @e[type=husk,tag=mn] run item replace entity @s weapon.mainhand with netherite_sword
execute if score #p4 v matches 4 as @e[type=husk,tag=mn] run item replace entity @s weapon.mainhand with air
execute if score #e1 v matches 1 as @e[type=husk,tag=mn] run item modify entity @s weapon.mainhand minion:e1
execute if score #e2 v matches 1 as @e[type=husk,tag=mn] run item modify entity @s weapon.mainhand minion:e2
execute if score #e3 v matches 1 as @e[type=husk,tag=mn] run item modify entity @s weapon.mainhand minion:e3
execute if score #e4 v matches 1 as @e[type=husk,tag=mn] run item modify entity @s weapon.mainhand minion:e4
execute as @e[type=husk,tag=mn,tag=archer] run item replace entity @s weapon.mainhand with bow
