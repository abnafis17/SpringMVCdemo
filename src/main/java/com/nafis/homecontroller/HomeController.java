package com.nafis.homecontroller;

import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.AbstractController;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class HomeController extends AbstractController {

    @Override
    protected ModelAndView handleRequestInternal(HttpServletRequest req,
                                                 HttpServletResponse res) throws Exception {

        ModelAndView mv = new ModelAndView("welcome");
        mv.addObject("message", "Manual Spring MVC Setup Working with Jakarta + AbstractController!");
        
        return mv;
    }
}
