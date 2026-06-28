package com.spring.springsearchengineweb.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.view.RedirectView;

@Controller
@RequestMapping("/SearchEngine")
public class SearchController {
   @GetMapping("/")
    public String home()
    {
        System.out.println("This is home page going");
        return "home";
    }

    @GetMapping("/search")
    public RedirectView search(@RequestParam("querybox") String query)
    {
        System.out.println("saerch method is running");
        String url = "https://www.google.com/search?q="+query;
      RedirectView redirectView =  new RedirectView();
      redirectView.setUrl(url);
        return redirectView;
    }
}
