package com.example.dispring.repository;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Repository;

@Repository  // Spring이 Bean으로 등록
public class TeamRepositoryImpl implements TeamRepository {

	private final Map<String, String> map = new HashMap<>();

	public TeamRepositoryImpl() {
		System.out.println("=== Team Repository 생성자 주입 완료 ===");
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
