package com.Election.entity;

import java.io.IOException;
import java.nio.file.Path;

import com.Election.exception.MalformedVoteRowException;

public abstract class AggregationJob {
	public abstract void load(Path csv) throws IOException, MalformedVoteRowException;
		public abstract void aggregate();
		public abstract void exportSummaries(Path outCsv, boolean append) throws IOException;
		public abstract void exportWinners(Path outTxt, boolean append) throws IOException;
		public abstract void exportAudit(Path outTxt, boolean append) throws IOException;
		
}

