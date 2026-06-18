# Half-Life DM Skin Changer

This small Java app lets you choose a list of Half-Life Deathmatch skin models and automatically cycles through them at a set interval.

The default skin folder points to the usual Half-Life model path. You can change that path at any time and add extra skins from any folder.

## What it does

- keeps a list of selected skins in the order you add them
- changes skins automatically every few seconds
- uses a default Half-Life skin folder but lets you pick another one
- saves the current skin choice to a small marker file inside the skin folder

## How to use

1. open the app
2. confirm or change the default skin folder
3. click `+` and add skins in the order you want them to rotate
4. set the interval in seconds
5. click `Start` to begin cycling skins

## Build and run

Use Maven to build the app:

```bash
mvn package
```

Then run it with:

```bash
java -jar target/half-life-dm-skin-changer-1.0-SNAPSHOT.jar
```

## Notes

The app is designed for Half-Life Deathmatch model folders. It does not modify the game directly, but it will update the chosen folder with the active skin in a way that is easy to hook into or verify.
