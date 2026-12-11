# CMSC133 Final Project - Music System Organization

## Project Overview

For this project, my goal was to create a music organization system/library. The goal was to have the Library that manages the music and playlists. Music can be singles or albums and playlists are a collection of songs that have already been added to the main media library.

## Instructions

To compile and run the program, open up the files with Eclipse and you should just be able to run the tests. There's a chance you will need to make sure your path includes `JUnit` and `Java.desktop` to properly run the tests since that's what `TestingSupport` requires.

## List of Classes and their roles

- Library: Holds an ArrayList for MediaItems and Playlists. Allows users to add to either
- Playlist: Holds an ArrayList of songs and lets users add songs only if they don't already exist in the playlist
- Album: Hold a list of Songs and other MediaItem details
- Single: Extends song but allows the option for a release date
- Song: Represents a song with a title, artist, and a duration in seconds
- MediaItem: Abstract class that Album and Song extend. Has a release date title, and artist. This is what Library has an ArrayList of
- Printable: an interface with a method `printTree(depth)` used in Library to recursively print through the Library with proper indentation

## Description of Features

- Media Hierarchy & Polymorphism
- Playlists can only add songs that already exist in the Library
- Recursive Tree Printing
- The library can save a file of itself in a form that could later be easily loaded back into a new Library

## Challenges Faced & What I Learned

The main challenges in this project were the design. It took me a long time to think of how to organize the class hierarchy and what I needed everything to be able to do. I also tried to make each class make sense in the context of the project/my goal and only do what it needed to. That made it pretty difficult to have a clean system but I made a lot of different diagrams for the classes and figured it out. From this project I learned how much work goes into the pseudo-code and planning rather than just writing the code.
