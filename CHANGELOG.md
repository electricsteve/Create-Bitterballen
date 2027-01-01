# Changelog

## 1.1.3

- fix: cheese block not aging

## 1.1.2

- fix: sunflower seeds don't insta break
- some behind the scenes stuff (now published to a maven repo)

## 1.1.1

- speculaas can now be put in the supplementaries jar just like stroopwafels

## 1.1.0

- general code cleanup
- data-generation
  - this is the biggest part of this update
  - all of `data` is now generated
- language key changes
- moved models and textures around
- removed unused shader files
- advancements
  - welcome -> root
  - advancements for all recipes to unlock
- added loot tables for cheese drops
- herrings now drop cooked herring if killed while on fire
- added biome tag #create_bic_bit:herring_ocean where herring can spawn
- cheese oxidization is now powered by data maps
- added block tag #create_bic_bit:cheese for all cheese blocks
- tagged sunflower seeds with #minecraft:chicken_food
- moved #supplementaries:cookies to #supplementaries:jar_cookies
- a lot of other data/resource files got renamed/moved around and contents reordered, shouldn't really affect anything
- added the mod icon

## 1.0.4

- fix: diddy dupe
- tags suggested by @Mickeon
- fix: blockstate definition errors
- unify convention tags and compat recipes; originally suggested by .neptune2004
- bump version + change archive name