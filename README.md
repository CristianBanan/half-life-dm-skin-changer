# Half-Life DM Skin Changer

A simple Java app for Half-Life Deathmatch that lets you choose a skin list, set the time between swaps, and watch the app rotate your selected models automatically.

It starts with the usual Half-Life player model folder, but you can point it to any other skin path. Add skins in the order you want them to cycle and the app will step through them with the delay you set.

## What it does

- keeps skins in the order you add them
- automatically changes the active skin every few seconds
- starts with a default Half-Life model path
- lets you choose a different folder if needed
- writes the current skin selection to a small marker file

## How to use

1. open the app
2. check or update the skin folder path
3. click `+` to add skins in the order you want
4. choose the interval in seconds
5. click `Start` to begin the automatic cycle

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

This app is meant for Half-Life Deathmatch skins. It does not patch the game itself, but it keeps your chosen folder up to date with the active skin selection so you can use it with your skin workflow.
