# Terrain Generator
![UML diagram for apply features package](media/terrain-generator-demo.gif)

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
  - Low-lying tiles become water, high tiles become stone or snow, trees in water or above the tree line are removed, and swamps above the swamp line are removed
  - Other features the user added are kept; remaining tiles become sand or grass based on elevation
  - The cleaned-up map is displayed with a summary of the trees removed
- Extensions:
  - No terrain has been generated yet
    - Alerts user with an error message asking them to generate a terrain first
  - The tree line is not more than 2 above sea level, so there is no room for trees to grow
    - Alerts user with an error message saying the tree line must be higher, and the map is not changed
  - The snow line is below the tree line
    - Alerts user with an error message saying the snow line cannot be below the tree line, and the map is not changed
  - The swamp line is not more than 2 above sea level, so there is no room for swamps
    - Alerts user with an error message saying the swamp line must be higher, and the map is not changed
### Use Case 2: Adding terrain features (lead: Jonah)
- Name: Add a terrain feature
- Primary actor: Environmental architect
- Preconditions: A base terrain already exists
- Trigger: When the "Generate" button is pressed / auto-update, if applicable
- Success outcome: The newly generated map with the added terrain features is displayed on the screen
- Main success scenario:
  - (Optional) The user clicks on the map to select the position of the new feature
    - If not selected, the feature will be placed at (0,0)
  - The user clicks the "Add feature" button 
  - The user changes the parameters of the feature, such as radius and location
  - The terrain view auto-updates with the new features applied. If nothing happens, press "Generate" to force a view update.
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

### Use case 6: Generate terrain (lead: Darwin)
- Name: Generate terrain
- Primary actor: All users
- Preconditions: The seed and parameters are set to valid values
- Trigger: When the "Generate" button is pressed
- Success outcome: The map is updated with the generated terrain
- Main success scenario:
  - The user clicks on "Generate"
  - The terrain is generated based on the current seed and parameters
  - The map gets updated with the new terrain


### Use case 7: Edit generation parameters (lead: Darwin)
- Name: Edit generation parameters
- Primary actor: User who wants to customize the terrain generation
- Preconditions: The user has access to the generation parameters
- Trigger: When the user edits the generation parameters
- Success outcome: The generation parameters are updated with the new values
- Main success scenario:
  - New features are added to the panel for the user to edit
  - The user edits the generation parameters (e.g., tree line, radius, etc.)
  - The generation parameters are updated with the new values

---
## Minimal Viable Product (MVP)
| Team Member | MVP Use Case                      |
|-------------|-----------------------------------|
| Paanini     | Terrain Cleanup (1)               |
| Jonah       | Add terrain features / biomes (2) |
| Sicheng     | Save/Load Maps (3, 4)             |
| Sicheng     | Seed editing (5)                  |
| Darwin      | Generate terrain (6, 7)           |
---
## Entities
| Entity | Description |
|--------|-------------|
| `TerrainMap` | Singleton, matrix of tiles to be displayed |
| `TerrainRules` | Rules for terrain clean-up, i.e. to ensure no unrealistic terrain is generated |
| `Tile` | Basic characteristics of tiles to be displayed, e.g. elevation |
| `TileType` | An enum containing different types of tiles |
| `WorldSetting` | All possible parameters of the world |
| `Parameter` | An abstract class for various types of parameters |
| `ParameterSet` | A list consisting of the parameters taken by each feature |
| `NumberParameter` | A parameter for features requiring a numerical value, with a designated maximum and minimum |
| `BooleanParameter` | A parameter for features requiring a true / false selection |
| `CoordinateParameter` | A parameter for features requiring a 2D coordinate, with designated maximums and minimum for both dimensions |

(Add additional entities as needed.)

---
## API Usage

API Name: JNoise

[Documentation](https://github.com/Articdive/JNoise)

We utilize JNoise here to generate noise for our terrain generation. The noise is used to create realistic terrain features such as mountains, lakes, and forests. The library provides various noise functions that can be used to create different types of terrain, although we primarily use Perlin noise for our terrain generation. This method enables us to control both the amplitude and scale of the noise, allowing for a wide range of terrain features to be generated. The library is also highly customizable, allowing us to adjust the parameters of the noise functions to create unique terrain features.

---
## Design Diagrams
### UML Class Diagram
Apply Features use case
![UML diagram for apply features package](diagrams/apply_features.png)

Generate Terrain use case
![UML diagram for generate terrain package](diagrams/generate_terrain.png)

Save/Load use case
![UML diagram for save/load package](diagrams/save_data.png)

Terrain Cleanup use case
![UML diagram for terrain cleanup package](diagrams/terrain_cleanup.png)

### Sequence Diagrams

## How to Run

### Installation
1. Install JDK (version 17 or later) and a compatible version of JavaFX, which will depend on the version of JDK installed. Below shows a table describing the compatibilities between JDK and JavaFX:

| JavaFX Version | Minimum required JDK | Recommended JDK |
|-|-|-|
| JavaFX 27 | JDK 25 | JDK 27 |
| JavaFX 26 | JDK 25 | JDK 26 |
| JavaFX 25 | JDK 21 | JDK 25 |
| JavaFX 23 - 24 | JDK 21 | JDK 23 - 24 |
| JavaFX 21 | JDK 17 | JDK 21 |

[Installation link for JDK](https://www.oracle.com/ca-en/java/technologies/downloads/)

[Installation link for JavaFX](https://www.oracle.com/java/technologies/downloads/javafx/)

**VSCode only**: Add the following code block to `launch.json` (press Ctrl+P (Windows) / Cmd+P (Mac) and look it up). Change the path to the JavaFX directory as needed.
```
{
  "type": "java",
  "name": "Launch JavaFX App",
  "request": "launch",
  "mainClass": "Main",
  "vmArgs": "--module-path \"C:/Program Files/Java/javafx-sdk-27.0.1.1/lib\" --add-modules javafx.controls,javafx.fxml"
}
```

2. Clone the repo and place it in a suitable local directory, then open the folder in IntelliJ (accept "Load Maven project") or in VS Code with the "Extension Pack for Java" installed.
3. Run "Main". This file is located in `src/main/java/com/terrain/app/Main.java`.
4. If the application loads successfully, then the program is running properly. This may take up to 30 seconds if it is your first time opening the program.

Note: If you get an `Error: JavaFX runtime components are missing, and are required to run this application` error, it most likely means your JDK and JavaFX versions are **not compatible**. If you're using VSCode, press Ctrl+P (Windows) / Cmd+P (Mac) and search for **Java: Configure Java Runtime** and check if a compatible version of JDK is being used.

### Using the program
- A world is generated by default. You may modify the world settings in the left panel.
- Every world starts off with a random seed. To change the seed, press the dice icon for a new random seed, or manually input a new seed in the text box.
- To add a feature, select one from the dropdown and
click the "Add Feature" button. You can specify where the feature will go by clicking on the map to select a tile.
- Changing parameters of a feature should auto-update the terrain view on the right. If it doesn't update, click "Generate" to force it to update.
- Use the "clean up" button if you wish to remove nonsensical / unrealistic terrain features from the map.
- To save or load a map, simply click on the respective buttons. 
  - If save is clicked, a pop-up will appear asking you the name of the map and where to save it. The map data is saved as a `.tmap` binary storage file.
  - If load is clicked, a pop-up will display the file explorer. Click on any `.tmap` file to load it into the application. 

---
## Notes
[Any additional project information.]
