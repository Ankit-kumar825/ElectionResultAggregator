package com.Election.entity;

public final class BoothResult {
	
	public final String booth;
	public final String constituency;
	public final String party;
	public final int votes;
	public final int registered;
	public BoothResult(String booth, String constituency, String party, int votes, int registered) {
		super();
		this.booth = booth;
		this.constituency = constituency;
		this.party = party;
		this.votes = votes;
		this.registered = registered;
	}
	


}
		
	


