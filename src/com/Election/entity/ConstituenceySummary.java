package com.Election.entity;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

//builder pattern 
public class ConstituenceySummary {
	
	private final String constituencey;
	private final Map<String, Integer> votesByParty;
	private final int totalVotes;
	private final int totalRegistered;
	private final double turnout;
	private final String winner;
	private final int margin;
	public ConstituenceySummary(Builder b) {
		super();
		this.constituencey = b.constituencey;
		this.votesByParty = Collections.unmodifiableMap(new LinkedHashMap<> (b.votesByParty));
		this.totalVotes = b.totalVotes;
		this.totalRegistered = b.totalRegistered;
		this.turnout = b.turnout;
		this.winner = b.winner;
		this.margin = b.margin;
		
	}
	public String getConstituencey() {
		return constituencey;
	}
	public Map<String, Integer> getVotesByParty() {
		return votesByParty;
	}
	public int getTotalVotes() {
		return totalVotes;
	}
	public int getTotalRegistered() {
		return totalRegistered;
	}
	public double getTurnout() {
		return turnout;
	}
	public String getWinner() {
		return winner;
	}
	public int getMargin() {
		return margin;
	}
	
	public static class Builder {
		private String constituencey;
		private final Map<String, Integer> votesByParty = new LinkedHashMap<>();
		private int totalVotes;
		private int totalRegistered;
		private double turnout;
		private String winner;
		private int margin;
		
		public Builder constituencey(String c) {
			this.constituencey = c;
			return this;
		}
		public Builder partyVotes(String party, int votes) {
			this.votesByParty.merge(party, votes,Integer::sum);
			return this;
		}
		public Builder totals(int votes, int registered) {
			this.totalVotes = votes;
			this.totalRegistered = registered;
			return this;
		}
		public Builder turnout(double t) {
			this.turnout = t;
			return this;
		}
		public Builder winner(String w) {
			this.winner = w;
			return this;
		}
		public Builder margin(int m) {
			this.margin = m;
			return this;
		}
		public ConstituenceySummary build() {
			return new ConstituenceySummary(this);
		}
	}
	
}
