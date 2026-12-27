# Configuration

Open the app from the TV launcher. Focus a control with the remote, press Select and choose its value. Open the preview to see the result. Back returns to settings. Existing preferences stay on the TV when the app updates. Every visual control also accepts Random. Randomize visuals on start keeps the saved crackle choice.

## Fire and architecture

The fire runs continuously in a volume shader. Wood logs, glowing embers and modern fuel beds are drawn in the scene. The renderer uses no recorded flame video. The surrounding scene images remain still while the flame volume, sparks, fire lighting and optional camera drift move.

Choose a firebox interior independently of the mantel. Charcoal is the default. Herringbone and brick have visible mortar joints. Slate, steel and ceramic change the wall surface behind the flames. These choices apply to indoor fireboxes. The outdoor campfire keeps its scenic surroundings.

Mantel width changes the opening and surrounding architecture. None removes the surround and expands the firebox. The modern wide fireplace has three opening shapes and six material finishes. Flame size changes the flame volume without resizing the logs.

| Control | Default | Choices |
| --- | --- | --- |
| Scene | gothic | gothic, castle, marble, linear, campfire |
| Mantel thickness | classic | slim, light, classic, deep, grand, none |
| Burn speed | steady | slow, steady, fast |
| Lighting | warm | dim, warm, bright |
| Flame size | medium | small, medium, large |
| Flame color | natural | natural, amber, blue |
| Crackle | off | off, quiet, full |
| Firebox interior | charcoal | charcoal, herringbone, brick, slate, steel, ceramic |
| Fuel bed | scene | scene, wood, embers, gas, glass, stones |
| Flame turbulence | natural | calm, natural, lively |
| Rising sparks | subtle | off, subtle, many |
| Wood arrangement | stacked | stacked, crossed, single |
| Flame detail | balanced | efficient, balanced, high |
| Frame rate | 30 | 24, 30, 60 |
| Camera drift | gentle | off, gentle |
| Modern surround finish | limestone | limestone, travertine, concrete, white, oak, graphite |
| Modern firebox shape | ultrawide | ultrawide, cinema, classic |

Detail controls how many depth samples build the flames. Efficient uses 12, balanced 18 and high 24. Try balanced at 30 FPS first. A high setting can cost more GPU time. The requested cadence is a limit, and does not establish that every TV can maintain it.

## Sound and motion

Crackle stays off unless selected. The sound is synthesized and separate from individual flame events. Camera drift slowly changes the complete view. Rising sparks move independently. Brightness and flame color are artistic controls. Changing them does not simulate a real gas valve, fuel supply or physical combustion.

## Host settings

The app's exported settings provider keeps existing keys valid and adds the controls shown above. Read its schema for exact choice strings. Invalid keys and choices are rejected. The provider exposes visual preferences only.
