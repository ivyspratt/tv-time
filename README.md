# TV Time

A program where a user can input a TV show and hours watched, and at the end of each week, gets a summary of their total watch time.

## The Problem

As a big TV enjoyer, sometimes I sit down and watch my favorite TV shows for hours. Kind of like Letterboxd, I wish there was a way that I could log how much time I've spent watching it.

## How It Works

I want to build a program where the user can import all their hours they've watched TV, and at the end of the week (or when the user requests it), the program will give the user the number of hours they've watched that week. 

![System diagram](Flowchart.png)

## Tech Stack

- **Language:** Java
- **Libraries:** LocalDate, ArrayList

## Setup and Run

Requires JDK 25 or later

1. Clone the repo:
   
   git clone https://github.com/ivyspratt/tv-time.git
   
   cd tv-time
4. Compile and run from the repo root:
   
   java src/TVTime.java

## Example Input & Output
`report`: stats for the current week (starting on Monday)

`week`: Stats for any past week (enter date as yyyy-mm-dd)

`clear`: Deletes all entries from every week

`done`: Saves and quits


The user's watch time data is stored in `watchtimes.txt` which is made on the first run.

To test `week`, add a line to `watchtimes.txt` following the yyyy-mm-dd format.

## Roadmap

- [X] User can request statistics from a specific time period
- [ ] Add a rating system
- [ ] Report back what the user’s most highly rated TV was

## Author

Ivy Spratt, https://github.com/ivyspratt
