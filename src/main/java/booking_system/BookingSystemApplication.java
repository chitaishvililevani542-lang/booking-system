package booking_system;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class BookingSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(BookingSystemApplication.class, args);
	}

	@Bean
	CommandLineRunner loadSampleData(BookingRepository repository) {
		return args -> {
			if (repository.count() == 0) {
				repository.save(new Booking("გიორგი ბერიძე", "555 12 34 56", "კონსულტაცია", "2026-12-01 14:00"));
				repository.save(new Booking("ნინო კვარაცხელია", "599 98 76 54", "სერვისის შეკვეთა", "2026-12-02 11:30"));
				repository.save(new Booking("ლუკა მაისურაძე", "577 11 22 33", "ტექნიკური დახმარება", "2026-12-03 16:00"));
				System.out.println("✅ სატესტო ჯავშნები წარმატებით დაემატა ბაზაში!");
			}
		};
	}
}