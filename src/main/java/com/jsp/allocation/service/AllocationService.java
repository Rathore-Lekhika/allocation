package com.jsp.allocation.service;



import java.util.List;
import java.util.Map;

public interface AllocationService {

    public void processAllocation(List<Map<String,Object>> grantList);

}