package com.example.dispring.controller;

import org.springframework.stereotype.Component;

import com.example.dispring.service.TeamService;

@Component  // Spring이 Bean 등록
public class TeamController {

	private final TeamService teamService;

	public TeamController(TeamService teamService) {
		this.teamService = teamService;
		System.out.println("=== TeamController 생성자 주입 완료 (teamService) ===");
	}

	public void postTeamName(String name) {
		System.out.println("팀 이름 입력 : " + name);
		teamService.postTeamName(name);
	}

	public void getTeamName() {
		System.out.println("\n=== 팀 조회 ===");
		teamService.getTeamName();
	}
}
