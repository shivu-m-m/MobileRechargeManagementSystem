package com.mrm.service;

import java.util.List;
import java.util.Optional;

import com.mrm.pojo.Plans;

public class PlansService {
    private final List<Plans> plans = List.of(
        new Plans(1, "Jio", 199.00, 28, "1.5 GB data per day, unlimited calls"),
        new Plans(2, "Jio", 299.00, 28, "2 GB data per day, unlimited calls"),
        new Plans(3, "Airtel", 249.00, 28, "1.5 GB data per day, unlimited calls"),
        new Plans(4, "Airtel", 349.00, 28, "2 GB data per day, unlimited calls"),
        new Plans(5, "VI", 199.00, 28, "1 GB data per day, unlimited calls"),
        new Plans(6, "BSNL", 187.00, 28, "2 GB data per day, unlimited calls")
    );

    public List<Plans> getPlansForOperator(String operator) {
        return plans.stream().filter(plan -> plan.getCompanyName().equalsIgnoreCase(operator)).toList();
    }
    public Plans returnPlan(int id) {
    	for(int i=0;i<plans.size();i++) {
    		if(plans.get(i).getPlanId()==id) {
    			return plans.get(i);
    		}
    	}
    	return null;
    }

    public Optional<Plans> findPlan(int planId, String operator) {
        return plans.stream()
            .filter(plan -> plan.getPlanId() == planId && plan.getCompanyName().equalsIgnoreCase(operator))
            .findFirst();
    }
    public List<Plans> readAllPlans(){
    	return plans;
    }
}
