package com.Election.entity;

import java.util.List;

import com.Election.entity.ElectionAggregator.ValidationRule;
import com.Election.exception.MalformedVoteRowException;

public class DuplicateEntryRule extends ValidationRule {

	@Override
	protected void validate(List<BoothResult> rows, List<String> audit) throws MalformedVoteRowException {
		// TODO Auto-generated method stub

	}

}
