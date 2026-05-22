package com.example;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Main {
    private static final String FILE_NAME = "chef_berlesek_2025.csv";
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public static void main(String[] args) {
        List<Berles> berlesek = loadCsv(FILE_NAME);
        
        if (berlesek.isEmpty()) {
            System.out.println("Nem sikerült adatokat beolvasni a fájlból! Ellenőrizd a fájl helyét.");
            return;
        }
        System.out.printf("Sikeres beolvasás: %d bérlés rögzítve.%n%n", berlesek.size());

        
        try (Scanner scanner = new Scanner(System.in)) {
            
            int month = 0;
            while (month < 1 || month > 12) {
                System.out.print("Kérlek adj meg egy hónapot (1-12): ");
                if (scanner.hasNextInt()) {
                    month = scanner.nextInt();
                    if (month < 1 || month > 12) {
                        System.out.println("Érvénytelen hónap! 1 és 12 közötti számot adj meg.");
                    }
                } else {
                    System.out.println("Kérlek számot adj meg!");
                    scanner.next();
                }
            }
            
            final int selectedMonth = month;
            double monthlyRevenue = berlesek.stream()
                    .filter(b -> b.overlapsWithMonth(selectedMonth))
                    .mapToDouble(Berles::getTotalPrice)
                    .sum();
            System.out.printf("2. Feladat: A(z) %d. hónap bevétele (részben átfedőkkel): %.2f EUR%n", selectedMonth, monthlyRevenue);
            System.out.println("----------------------------------------------------------------");
            
            
            double totalYearlyRevenue = berlesek.stream()
                    .mapToDouble(Berles::getTotalPrice)
                    .sum();
            System.out.printf("3. Feladat: Teljes éves bevétel 2025-ben: %.2f EUR%n", totalYearlyRevenue);
            System.out.println("----------------------------------------------------------------");
            
        
            berlesek.stream()
                    .max(Comparator.comparingDouble(Berles::getTotalPrice))
                    .ifPresent(legdragabb -> System.out.println("4. Feladat: A legdrágább bérlés:\n   " + legdragabb));
            System.out.println("----------------------------------------------------------------");
            
            
            long uniqueChefsCount = berlesek.stream()
                    .map(Berles::getChefId)
                    .distinct()
                    .count();
            System.out.println("5. Feladat: Az év során kibérelt különböző séfek száma: " + uniqueChefsCount);
            System.out.println("----------------------------------------------------------------");
            
            
            Map<String, Long> chefRentalCounts = berlesek.stream()
                    .collect(Collectors.groupingBy(Berles::getName, Collectors.counting()));
            
            chefRentalCounts.entrySet().stream()
                    .max(Map.Entry.comparingByValue())
                    .ifPresent(mostPopular -> System.out.printf("6. Feladat: A leggyakrabban bérelt séf: %s (%d alkalommal)%n",
                            mostPopular.getKey(), mostPopular.getValue()));
            System.out.println("----------------------------------------------------------------");
            
        
            System.out.println("7. Feladat: Bérlések száma konyhatípusonként:");
            Map<String, Long> cuisineCounts = berlesek.stream()
                    .collect(Collectors.groupingBy(Berles::getCuisine, Collectors.counting()));
            
            cuisineCounts.forEach((cuisine, count) -> System.out.printf("   - %s: %d bérlés%n", cuisine, count));
            System.out.println("----------------------------------------------------------------");
            
            
            double averageDuration = berlesek.stream()
                    .mapToDouble(Berles::getDurationInDays)
                    .average()
                    .orElse(0.0);
            System.out.printf("8. Feladat: Átlagos bérlési időtartam 2025-ben: %.2f nap%n", averageDuration);
        }
    }

    private static List<Berles> loadCsv(String path) {
        List<Berles> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            br.readLine(); 
            String line;
            
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                
                String[] data = line.split(",");
                if (data.length >= 7) {
                    int uid = Integer.parseInt(data[0].trim());
                    int chefId = Integer.parseInt(data[1].trim());
                    LocalDate startDate = LocalDate.parse(data[2].trim(), DATE_FORMATTER);
                    LocalDate endDate = LocalDate.parse(data[3].trim(), DATE_FORMATTER);
                    double dailyRate = Double.parseDouble(data[4].trim());
                    String name = data[5].trim();
                    String cuisine = data[6].trim();

                    list.add(new Berles(uid, chefId, startDate, endDate, dailyRate, name, cuisine));
                }
            }
        } catch (IOException e) {
            System.err.println("Hiba történt a fájl olvasása közben: " + e.getMessage());
        }
        return list;
    }
}