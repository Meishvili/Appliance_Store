package ge.appliancestore.appliance_store;

import org.springframework.boot.SpringApplication;

public class TestApplianceStoreApplication {

	public static void main(String[] args) {
		SpringApplication.from(ApplianceStoreApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
