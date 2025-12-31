package com.saraung.demo;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Hello {

//    @Autowired  //field injection
    @Qualifier("laptop")
    private Computer comp;

    public Hello(Computer comp){//constructor injection
        this.comp=comp;
    }

//    @Autowired
//    public void setLaptop(Laptop laptop){//with setmethod
//        this.laptop=laptop;
//    }

  public void greet(){
      comp.compile();
      System.out.println("Hello how are you ");
  }
}
