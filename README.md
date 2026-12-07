# Terrain Generator (Working Title)
## Team Information
### Team Members
- Paanini Kartik
- Jonah Kwok
- Sicheng Jiang
- Darwin Rescorla
---
## Project Description
### Domain

Application to generate seeded terrain guided by user input.

### Specification
Terrain Generator is an application which allows for people who want to generate their own terrain, such as D&D players, Minecraft builders, environmentalists, etc.. A base terrain is generated, then a user may add biomes to the terrain as they wish. The terrain also undergoes additional processing to ensure that the resulting terrain is realistic. The application also achieves data persistence through saving and loading .tmap files.

---
## User Stories
1. As a user who values realism, I want the final generated product to be realistic and transition between different geographic features seamlessly, avoiding nonsensical features like trees above a certain altitude or trees where water already exists and including snow above certain elevations.
2. As an environmental architect, I want to be able to add custom geographic features and/or biomes (e.g. forests, savannahs, swamps, rivers) to the terrain, so that I can visualize what a terrain looks like when terraformed.
3. As a user who wants to work on multiple maps at the same time, I would like to be able to save my maps and load them again with the same features and tiles so I can switch between editing my maps.
4. As a user who wants above-and-beyond customization, I would like to be able to edit the seed, or randomly generate a new one if I'm not happy with the current one.
(Add additional user stories as needed.)
---
## Use Cases
### Use Case 1: Terrain cleanup (lead: Paanini)
- Name: Terrain cleanup
- Primary actor: User who values realism
- Preconditions: A terrain has been generated
- Trigger: When the "Clean up" button is pressed
- Success outcome: Every tile has one final, realistic type, and the cleaned-up map is displayed with a summary of what was changed
- Main success scenario:
  - The user clicks "Clean up"
  - Low-lying tiles become water, high tiles become stone or snow, and trees in water or above the tree line are removed
  - Other features the user added are kept; remaining tiles become sand or grass based on elevation
  - The cleaned-up map is displayed with a summary of the trees removed
- Extensions:
  - No terrain has been generated yet
    - Alerts user with an error message asking them to generate a terrain first
  - The tree line is not more than 2 above sea level, so there is no room for trees to grow
    - Alerts user with an error message saying the tree line must be higher, and the map is not changed
  - The snow line is below the tree line
    - Alerts user with an error message saying the snow line cannot be below the tree line, and the map is not changed
### Use Case 2: Adding terrain features (lead: Jonah)
- Name: Add a terrain feature
- Primary actor: Environmental architect
- Preconditions: A base terrain already exists
- Trigger: When the "Generate" button is pressed
- Success outcome: The newly generated map with the added terrain features is displayed on the screen
- Main success scenario:
  - (Optional) The user clicks on the map to select the position of the new feature
    - If not selected, the feature will be placed at (0,0)
  - The user clicks the "Add feature" button 
  - The user changes the parameters of the feature, such as radius and location
  - The user clicks "Generate" to put these features on the map
- Extensions:
  - The feature's position is not set beforehand
    - Feature is placed at (0, 0)
### Use case 3: Save maps (lead: Sicheng)
- Name: Save maps
- Primary actor: User who wants to edit multiple maps
- Preconditions: A base terrain already exists
- Trigger: When the "Save" button is pressed
- Success outcome: A file with all the information needed to reproduce the map is saved on the user's computer
- Main success scenario:
  - The user clicks on "Save"
  - A pop-up asks what the user wants to name the file, and where to save it
  - A file gets saved to that address
- Extensions:
  - If save failed, alerts user with error message
### Use case 4: Load maps (lead: Sicheng)
- Name: Load maps
- Primary actor: User who wants to edit multiple maps
- Preconditions: A .tmap file is on the user's computer
- Trigger: When the "Load" button is pressed
- Success outcome: A map is generated based on the .tmap file the user selects
- Main success scenario:
  - The user clicks on "Load"
  - A pop-up asks what the user what file to load, filtered by .tmap
  - The map gets updated so that, upon "Generate" being clicked, the map displayed is the map the user loaded
- Extensions:
  - If load failed, alerts user with error message
### Use case 5: Set seed (lead: Sicheng)
- Name: Set seed
- Primary actor: Any user
- Preconditions: Input seed is a natural number with 19 digits or lower
- Trigger: When the seed textbox is edited, or when the randomize button is pressed
- Success outcome: The map's seed is changed to what the user inputted, or a new random value
- Main success scenario:
  - The user types a new number in the seed textbox, or clicks the randomize button
  - The textbox ensures new seed is no longer than 19 digits and only numbers
  - If randomize is clicked, new random seed is generated
  - New seed gets saved
(Add additional use cases as needed.)
---
## Minimal Viable Product (MVP)
| Team Member | MVP Use Case                      |
|-------------|-----------------------------------|
| Paanini     | Terrain Cleanup (1)               |
| Jonah       | Add terrain features / biomes (2) |
| Sicheng     | Save/Load Maps (3, 4)             |
| Sicheng     | Seed editing (5)                  |
---
## Entities
| Entity | Description |
|--------|-------------|
| `TerrainMap` | Singleton, matrix of tiles to be displayed |
| `TerrainRules` | rules for terrain clean-up, i.e. to ensure no unrealistic terrain is generated |
| `Tile` | basic characteristics of tiles to be displayed |
| `TileType` | basic characteristics of tiles to be displayed |
| `WorldSetting` | all possible parameters of the world |

(Add additional entities as needed.)

---
## API Usage

API Name: JavaFX

Documentation: https://openjfx.io/javadoc/27/

How it is used in the program: Used for the UI, as well as displaying the tiles of the terrain map using Canvas 
(darwin pls elaborate).

---
## Design Diagrams
### UML Class Diagram
### Sequence Diagrams

## How to Run
Click Generate whenever you want to update the map being displayed. To add a feature, select one from the dropdown and
click the "Add Feature" button. You can specify where the feature will go by clicking on the map to select a tile.
You can change the parameters of the feature after it is added on the scroll pane. To save or load a map, simply click
on the respective buttons. If save is clicked, a pop-up will appear asking you the name of the map and where to save it.
If load is clicked, a pop-up will show your documents filtered by the .tmap file type. The "Clean up" button cleans up
the terrain to get rid of nonsensical features.
[Instructions for running the program.]

---
## Notes
[Any additional project information.]
