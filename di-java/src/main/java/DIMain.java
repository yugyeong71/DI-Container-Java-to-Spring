import container.DIContainer;
import controller.TeamController;
import repository.TeamRepository;
import repository.TeamRepositoryImpl;
import service.TeamService;
import service.TeamServiceImpl;

public class DIMain {

	public static void main(String[] args) {
		System.out.println("\n=== DI 컨테이너 초기화 ====\n");

		// 컨테이너 생성 및 바인딩
		DIContainer container = new DIContainer();
		container.bind(TeamRepository.class, TeamRepositoryImpl.class);
		container.bind(TeamService.class, TeamServiceImpl.class);

		System.out.println("=== 바인딩 완료 (TeamRepository & TeamRepositoryImpl) ===\n");
		System.out.println("=== 바인딩 완료 (TeamService & TeamServiceImpl) ===\n");

		System.out.println("=== 인스턴스 생성 (의존성 주입) ===\n");
		TeamController controller = container.getInstance(TeamController.class);

		System.out.println("\n=== 싱글톤 여부 확인 ===");
		TeamController controller2 = container.getInstance(TeamController.class);
		System.out.println("동일한 인스턴스인지 확인 : " + (controller == controller2));

		System.out.println("\n=== 비즈니스 로직 실행 ===");
		controller.postTeamName("A 팀");
		controller.postTeamName("B 팀");
		controller.getTeamName();

		System.out.println("\n=== Service 조회 ===");
		TeamService service = container.getInstance(TeamService.class);
		service.getTeamName();
	}
}
