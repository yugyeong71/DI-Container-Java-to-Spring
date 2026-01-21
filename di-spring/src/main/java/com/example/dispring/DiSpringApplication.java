package com.example.dispring;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.dispring.controller.TeamController;
import com.example.dispring.service.TeamService;

@SpringBootApplication
public class DiSpringApplication {

	public static void main(String[] args) {
		SpringApplication.run(DiSpringApplication.class, args);
	}
	@Bean
	public CommandLineRunner run(TeamController controller, TeamService service) {
		return args -> {
			System.out.println("\n=== DI 컨테이너 초기화 ====\n");

			System.out.println("=== 바인딩 완료 (TeamRepository & TeamRepositoryImpl) ===\n");
			System.out.println("=== 바인딩 완료 (TeamService & TeamServiceImpl) ===\n");

			System.out.println("=== 인스턴스 생성 (의존성 자동 주입) 완료 ===\n");

			System.out.println("========== 싱글톤 확인 ==========\n");
			System.out.println("Spring 모든 Bean 싱글톤 (기본 설정 기준)");

			System.out.println("\n=== 비즈니스 로직 실행 ===");
			controller.postTeamName("A 팀");
			controller.postTeamName("B 팀");
			controller.getTeamName();

			// 직접 서비스 가져와서 사용 (같은 싱글톤)
			System.out.println("\n=== Service 조회 ===");
			service.getTeamName();
		};
	}

}
