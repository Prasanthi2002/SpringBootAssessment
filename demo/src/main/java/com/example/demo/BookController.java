package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BookController {

  @GetMapping(value = "/books", produces = "application/xml")
  @ResponseBody
  public String getBooksXML() {
    return """
      <List>
        <item>
          <bookId>101</bookId>
          <name>Java Tutorials</name>
          <writer>Krishna</writer>
        </item>
        <item>
          <bookId>102</bookId>
          <name>Spring Tutorials</name>
          <writer>Mahesh</writer>
        </item>
        <item>
          <bookId>103</bookId>
          <name>Angular Tutorials</name>
          <writer>Shiva</writer>
        </item>
      </List>
      """;
  }
}