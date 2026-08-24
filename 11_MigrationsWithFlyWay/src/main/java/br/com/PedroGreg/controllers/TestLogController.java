package br.com.PedroGreg.controllers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/test/v1")
public class TestLogController {

    private Logger logger = LoggerFactory.getLogger(TestLogController.class.getName());

    @GetMapping
    public String testLog(){
        logger.trace("This is a trace log!");
        logger.debug("This is a debug log!");
        logger.info("This is an info log!");
        logger.warn("This is a warn log!");
        logger.error("This is an error log!");
        return "Logs Generated successfully!";
    }
}
