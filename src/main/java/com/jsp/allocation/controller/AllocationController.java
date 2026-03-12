package com.jsp.allocation.controller;


import com.jsp.allocation.service.AllocationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
public class AllocationController {
    @Autowired
    private AllocationService allocationService;

    @RequestMapping(value = "/allocation/{grantList}")
    public void allocation(List<Map<String, Object>> grantList){
        allocationService.processAllocation(grantList);
    }

}
