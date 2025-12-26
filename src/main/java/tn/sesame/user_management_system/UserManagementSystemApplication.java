package tn.sesame.user_management_system;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class UserManagementSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(UserManagementSystemApplication.class, args);
		System.out.println("========================================");
		System.out.println("✅ Application démarrée avec succès!");
		System.out.println("📡 API disponible sur: http://localhost:8081");
		System.out.println("🏥 Health check: http://localhost:8081/api/auth/health");
		System.out.println("========================================");
	}

}
