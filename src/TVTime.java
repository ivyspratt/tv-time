import java.time.LocalDate;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.BufferedReader;
import java.util.ArrayList;
import java.time.DayOfWeek;

void main(String[] args) {
    ArrayList<WatchEntry> entries = load();

    IO.println("Enter your watch times in hours (type 'report' for stats ('week' to look at a specific week), type 'clear' to clear stats, type 'done' when finished)\n");

    while (true) {
        String line = IO.readln("");
        if (line == null || line.equalsIgnoreCase("done")) {
            break;
        }
        if (line.equalsIgnoreCase("report")) {
            weeklyReport(entries, LocalDate.now().with(DayOfWeek.MONDAY));
            continue;
        }
        if (line.equalsIgnoreCase("clear")) {
            String confirm = IO.readln("Are you sure you want to clear? Type yes to confirm.\n");
            if (confirm != null && confirm.equalsIgnoreCase("yes")) {
                entries.clear();
                save(entries);
                IO.println("All entries cleared");
            } else {
                IO.println("Cancelled");
            }
            continue;
        }
        if (line.equalsIgnoreCase("week")) {
            String dateText = IO.readln("Enter any date in that week (yyyy-mm-dd): \n");
            try {
                LocalDate date = LocalDate.parse(dateText.trim());
                weeklyReport(entries, date.with(DayOfWeek.MONDAY));
            } catch (DateTimeParseException e) {
                IO.println("Invalid date format, please use (yyyy-mm-dd)\n");
            }
            continue;
        }
        try {
            double time = Double.parseDouble(line);
            if (time >= 0) {
                entries.add(new WatchEntry(LocalDate.now(), time));
                save(entries);
            } else {
                IO.println("Please enter a valid number.\n");
            }
        } catch (NumberFormatException e) {
            IO.println("Please enter a valid number.\n");
        }
    }
}

// Saves the new entries that the user inputs in watchtimes.txt
void save(ArrayList<WatchEntry> entries) {
    try (PrintWriter out = new PrintWriter(new FileWriter("watchtimes.txt"))) {
        for (int j = 0; j < entries.size(); j++) {
            out.println(entries.get(j).getDate() + "," + entries.get(j).getHours());
        }
    } catch (IOException e) {
        IO.println("Could not save.");
    }
}

// Loads the previous entries entered, holds every entry
ArrayList<WatchEntry> load() {
    ArrayList<WatchEntry> entries = new ArrayList<>();
    try (BufferedReader in = new BufferedReader(new FileReader("watchtimes.txt"))) {
        String line = "";
        while ((line = in.readLine()) != null) {
            String[] entry = line.split(","); // Formatted like 'date,time'
            try {
                entries.add(new WatchEntry(LocalDate.parse(entry[0]), Double.parseDouble(entry[1])));
            } catch (Exception ex) {
                //Skips a bad line
            }
        }
    } catch (FileNotFoundException ex) {
        // On the first run where there's no saved file, starting with an empty list
    } catch (IOException e) {
        IO.println("Could not load file.");
    }
    return entries;
}

// Calculates the weekly total from the start date, Monday
double weeklyTotal(ArrayList<WatchEntry> entries, LocalDate start) {
    LocalDate end = start.plusDays(7);
    double total = 0;
    for (int j  = 0; j < entries.size(); j++) {
        // Checks that entry is within specified week
        if (!entries.get(j).getDate().isBefore(start) && entries.get(j).getDate().isBefore(end)) {
            total += entries.get(j).getHours();
        }
    }
    return total;
}

void weeklyReport(ArrayList<WatchEntry> entries, LocalDate start) {
    double total  = weeklyTotal(entries, start);

    IO.println("Week of: " + start);
    IO.println("Total watched: " + total + " hours");
    IO.println("Daily Average: " + String.format("%.2f", total/7) + " hours");
}