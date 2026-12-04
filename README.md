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
User story 1: As a user who values realism, I want the final generated product to be realistic and transition between different geographic features seamlessly, avoiding nonsensical features like trees above a certain altitude or trees where water already exists and including snow above certain elevations.

User story 2: As an environmental architect, I want to be able to add custom geographic features (e.g. forests, savannahs, swamps, rivers) to the terrain, so that I can visualize what a terrain looks like when terraformed.
### User Story 3
(Add additional user stories as needed.)
---
## Use Cases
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
### Use Case 3
(Add additional use cases as needed.)
---
## Minimal Viable Product (MVP)
| Team Member | MVP Use Case    |
|-------------|-----------------|
| Paanini     | 1: Terrain Cleanup |
| Jonah       | 2: Transform tiles |
| Name        | Use Case        |
---
## Entities TODO
### Entity 1
### Entity 2
(Add additional entities as needed.)
---
## API Usage
**API Name:**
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
