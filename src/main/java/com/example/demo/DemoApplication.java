package com.example.demo;

import com.example.demo.entities.*;
import com.example.demo.repositories.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalTime;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	@Bean
	public CommandLineRunner loadData(DriverRepository dr, BusRepository br,
			StationRepository sr, LineRepository lr,
			StationLineRepository slr, TravelRepository tr) {
		return args -> {
			// 1. יצירת נהג ואוטובוס
			Driver d = dr.save(new Driver(null, "Israel Israeli", "0501112222", 5));
			Bus b = br.save(new Bus(null, "12-345-67", 50));

			// 2. יצירת תחנות
			Station s1 = sr.save(new Station(null, "Central Station"));
			Station s2 = sr.save(new Station(null, "Mall"));
			Station s3 = sr.save(new Station(null, "Hospital"));
			Station s4 = sr.save(new Station(null, "University"));
			Station s5 = sr.save(new Station(null, "Train Station"));

			// 3. יצירת קו
			Line l = lr.save(new Line(null, "10", "Central Station", "Train Station"));

			// 4. חיבור תחנות לקו (StationLine)
			slr.save(new StationLine(l.getId(), s1.getId(), 1, l, s1));
			slr.save(new StationLine(l.getId(), s2.getId(), 2, l, s2));
			slr.save(new StationLine(l.getId(), s3.getId(), 3, l, s3));
			slr.save(new StationLine(l.getId(), s4.getId(), 4, l, s4));
			slr.save(new StationLine(l.getId(), s5.getId(), 5, l, s5));

			// 5. יצירת נסיעה ב-10:00 בבוקר
			tr.save(new Travel(null, b, d, l, LocalTime.of(10, 0)));

			System.out.println(">>> Data Loaded Successfully!");
		};
	}
}