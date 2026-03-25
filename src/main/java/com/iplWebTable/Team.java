package com.iplWebTable;

public class Team {
private String pos;
private String teamName;
private double nrr;
private int points;
public Team(String pos, String team, double nrr, int points) {
	super();
	this.pos = pos;
	this.teamName = team;
	this.nrr = nrr;
	this.points = points;
}
public String getPos() {
	return pos;
}
public void setPos(String pos) {
	this.pos = pos;
}
public String getTeam() {
	return teamName;
}
public void setTeam(String team) {
	this.teamName = team;
}
public double getNrr() {
	return nrr;
}
public void setNrr(double nrr) {
	this.nrr = nrr;
}
public int getPoints() {
	return points;
}
public void setPoints(int points) {
	this.points = points;
}
@Override
public String toString() {
	return "Team [pos=" + pos + ", team=" + teamName + ", nrr=" + nrr + ", points=" + points + "]";
}



}
