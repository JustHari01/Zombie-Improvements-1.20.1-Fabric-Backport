# Zombie Improvements (UNOFFICIAL)

Build with Java 17 and Gradle 8.14.3 using `gradle build`. This backport uses the [upstream Fabric source](https://github.com/pajicadvance/zombie-improvements/tree/293b9ea0e9f3f406ff101ec295b19be75c1c180f) and its 1.21.1 renderer.

## Recognize zombie leaders

A red aura marks leaders. When reinforcements arrive, a short sequence of block sounds warns you. Leaders start at their increased maximum health. Reinforcements match the caller's zombie type.

## Customize your world

In config/zombieimprovements.json, toggle the aura and reinforcement sounds. Three extra options are disabled by default. You can restrict calls to leaders, prevent spawners from producing leaders, or disable reinforcement calls from spawner zombies. The leader-only option still respects doMobSpawning.

## Installation

Install on both client and server with Minecraft 1.20.1, Fabric Loader 0.16.14+, Fabric API, Cloth Config 11.1.136+ and Java 17. Mod Menu is optional. The backport uses Cloth Config in place of Fzzy Config. Configure gameplay rules on the server and visuals on the client.

Dedicated server tests covered leader persistence, ordinary husks, leader-only calls, matching husk reinforcements and the mob spawning rule. Client visuals, sound playback and spawner-specific settings remain unverified.

Unofficial MIT backport by JustHari01 of [Zombie Improvements by pajic](https://modrinth.com/mod/zombieimprovements). [Backport source](https://github.com/JustHari01/Zombie-Improvements-1.20.1-Fabric-Backport).

AI tools assisted with porting, testing, icon preparation and documentation.
