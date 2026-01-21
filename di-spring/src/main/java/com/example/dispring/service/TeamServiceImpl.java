package com.example.dispring.service;

import org.springframework.stereotype.Service;

import com.example.dispring.repository.TeamRepository;

// Spring이 Bean 등록
@Service
public class TeamServiceImpl implements TeamService {

	private final TeamRepository teamRepository;

	public TeamServiceImpl(TeamRepository teamRepository) {
		this.teamRepository = teamRepository;
		System.out.println("=== TeamServiceImpl 생성자 주입 완료 (teamRepository) ===");
	}

	@Override
	public void postTeamName(String name) {
		teamRepository.save(name);
	}

	@Override
	public void getTeamName() {
		System.out.println("조회 결과: " + teamRepository.findBTeam());
	}
}
