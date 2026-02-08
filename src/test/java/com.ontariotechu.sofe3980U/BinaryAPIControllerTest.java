package com.ontariotechu.sofe3980U;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@RunWith(SpringRunner.class)
@WebMvcTest(BinaryAPIController.class)
public class BinaryAPIControllerTest {

    @Autowired
    private MockMvc mvc;

   
    @Test
    public void add() throws Exception {
        this.mvc.perform(get("/add").param("operand1","111").param("operand2","1010"))//.andDo(print())
            .andExpect(status().isOk())
            .andExpect(content().string("10001"));
    }
    @Test
    public void multiply() throws Exception {
        this.mvc.perform(get("/multiply").param("operand1","111").param("operand2","1010"))//.andDo(print())
            .andExpect(status().isOk())
            .andExpect(content().string("1000110")); 
    }
    @Test
    public void and() throws Exception {
        this.mvc.perform(get("/and").param("operand1","111").param("operand2","1010"))//.andDo(print())
            .andExpect(status().isOk())
            .andExpect(content().string("10")); 
    }
    @Test
    public void or() throws Exception {
        this.mvc.perform(get("/or").param("operand1","111").param("operand2","1010"))//.andDo(print())
            .andExpect(status().isOk())
            .andExpect(content().string("1111")); 
    }
    @Test
    public void add_json() throws Exception {
        this.mvc.perform(get("/add_json").param("operand1","111").param("operand2","1010"))//.andDo(print())
            .andExpect(status().isOk())
            .andExpect(content().json("{\"operand1\":\"111\",\"operator\":\"add\",\"operand2\":\"1010\",\"result\":\"10001\"}"));
    }
    @Test
    public void multiply_json() throws Exception {
        this.mvc.perform(get("/multiply_json").param("operand1","111").param("operand2","1010"))//.andDo(print())
            .andExpect(status().isOk())
            .andExpect(content().json("{\"operand1\":\"111\",\"operator\":\"multiply\",\"operand2\":\"1010\",\"result\":\"1000110\"}"));
    }
    @Test
    public void and_json() throws Exception {
        this.mvc.perform(get("/and_json").param("operand1","111").param("operand2","1010"))//.andDo(print())
            .andExpect(status().isOk())
            .andExpect(content().json("{\"operand1\":\"111\",\"operator\":\"and\",\"operand2\":\"1010\",\"result\":\"10\"}"));
    }
    @Test
    public void or_json() throws Exception {
        this.mvc.perform(get("/or_json").param("operand1","111").param("operand2","1010"))//.andDo(print())
            .andExpect(status().isOk())
            .andExpect(content().json("{\"operand1\":\"111\",\"operator\":\"or\",\"operand2\":\"1010\",\"result\":\"1111\"}"));
    }
    @Test
    public void multiplyByZero() throws Exception {
        // Any binary multiplied by 0 should result in 0
        this.mvc.perform(get("/multiply").param("operand1","1010").param("operand2","0"))
            .andExpect(status().isOk())
            .andExpect(content().string("0"));
    }

    @Test
    public void orWithDifferentLengths() throws Exception {
        // Testing bitwise OR where one string is much shorter than the other
        // 1111 | 1 = 1111
        this.mvc.perform(get("/or").param("operand1","1111").param("operand2","1"))
            .andExpect(status().isOk())
            .andExpect(content().string("1111"));
    }

    @Test
    public void and_json_zero_result() throws Exception {
        // Testing bitwise AND where there is no overlap (1100 & 0011 = 0)
        this.mvc.perform(get("/and_json").param("operand1","1100").param("operand2","0011"))
            .andExpect(status().isOk())
            .andExpect(content().json("{\"result\":\"0\"}"));
    }

}