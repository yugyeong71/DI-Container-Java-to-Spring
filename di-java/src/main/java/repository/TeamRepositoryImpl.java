package repository;

import java.util.HashMap;
import java.util.Map;

public class TeamRepositoryImpl implements TeamRepository {

	private final Map<String, String> map = new HashMap<>();

	public TeamRepositoryImpl() {
		System.out.println("=== TeamRepository 생성자 주입 완료 ===");
	}

	@Override
	public void save(String teamName) {
		map.put(teamName, teamName);
	}

	@Override
	public String findBTeam() {
		return map.get("B 팀");
	}

}
