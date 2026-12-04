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
Terrain Generator is an application which allows for people who want to generate their own terrain, such as D&D players, Minecraft builders, environmentalists, etc.. A base terrain is generated, then a user may add biomes to the terrain as they wish. The terrain also undergoes additional processing to ensure that the resulting terrain is realistic. If they wish, a user may also save the generated terrain to a .tmap file.

---
## User Stories
1. As a user who values realism, I want the final generated product to be realistic and transition between different geographic features seamlessly, avoiding nonsensical features like trees above a certain altitude or trees where water already exists and including snow above certain elevations.
2. As an environmental architect, I want to be able to add custom geographic features (e.g. forests, savannahs, swamps, rivers) to the terrain, so that I can visualize what a terrain looks like when terraformed.
3. As a user who wants to work on multiple maps at the same time, I would like to be able to save my maps and load them again with the same features and tiles so I can switch between editing my maps.
4. As a user who wants above-and-beyond customization, I would like to be able to edit the seed, or randomly generate a new one if I'm not happy with the current one.
(Add additional user stories as needed.)
---
## Use Cases
### Final smoothing and logic to resolve conflicting tiling (working title for the seamless transition user story)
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
### Save maps into .tmap file and load them with no loss in information
(Add additional use cases as needed.)
---
## Minimal Viable Product (MVP)
| Team Member | MVP Use Case        |
|-------------|---------------------|
| Paanini     | Terrain Cleanup (1) |
| Jonah       | Transform tiles (2) |
| Sicheng     | Save/Load Maps (3)  |
| Sicheng     | Seed editing (4)    |
---
## Entities
### TerrainMap: matrix of tiles to be displayed
### TerrainRules: rules for terrain clean-up, i.e. to ensure no unrealistic terrain is generated
### Tile: basic characteristics of tiles to be displayed
### TileType: enum of different types of tiles
### WorldSetting: all possible parameters of the world
(Add additional entities as needed.)
---
## API Usage
**API Name:JavaFX**
**Documentation:** [Link]
**How it is used in the program:**
---
## Design Diagrams
### UML Class Diagram
### Sequence Diagrams
---
## How to Run
[Instructions for running the program.]
---
## Notes
[Any additional project information.]
