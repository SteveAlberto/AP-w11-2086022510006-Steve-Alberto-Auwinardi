package restoran.database_restoran;

import org.springframework.boot.SpringApplication;

public class TestDatabaseRestoranApplication {

	public static void main(String[] args) {
		SpringApplication.from(DatabaseRestoranApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
