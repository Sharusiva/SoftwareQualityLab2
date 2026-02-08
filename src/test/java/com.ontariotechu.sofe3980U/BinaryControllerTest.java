package com.ontariotechu.sofe3980U;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@RunWith(SpringRunner.class)
@WebMvcTest(BinaryController.class)
public class BinaryControllerTest {

    @Autowired
    private MockMvc mvc;

   
    @Test
    public void getDefault() throws Exception {
        this.mvc.perform(get("/"))//.andDo(print())
            .andExpect(status().isOk())
            .andExpect(view().name("calculator"))
			.andExpect(model().attribute("operand1", ""))
			.andExpect(model().attribute("operand1Focused", false));
    }
	
	@Test
    public void getParameter() throws Exception {
        this.mvc.perform(get("/").param("operand1","111"))
            .andExpect(status().isOk())
            .andExpect(view().name("calculator"))
			.andExpect(model().attribute("operand1", "111"))
			.andExpect(model().attribute("operand1Focused", true));
    }
	@Test
	    public void postParameter() throws Exception {
        this.mvc.perform(post("/").param("operand1","111").param("operator","+").param("operand2","111"))//.andDo(print())
            .andExpect(status().isOk())
            .andExpect(view().name("result"))
			.andExpect(model().attribute("result", "1110"))
			.andExpect(model().attribute("operand1", "111"));
    }
    @Test
        public void postParameterMultiply() throws Exception {
        this.mvc.perform(post("/").param("operand1","11").param("operator","*").param("operand2","10"))//.andDo(print())
            .andExpect(status().isOk())
            .andExpect(view().name("result"))
            .andExpect(model().attribute("result", "110"))
            .andExpect(model().attribute("operand1", "11"));
    }
    @Test
        public void postParameterAnd() throws Exception {
        this.mvc.perform(post("/").param("operand1","1111").param("operator","&").param("operand2","1010"))//.andDo(print())
            .andExpect(status().isOk())
            .andExpect(view().name("result"))
            .andExpect(model().attribute("result", "1010"))
            .andExpect(model().attribute("operand1", "1111"));  
        }
    @Test
        public void postParameterOr() throws Exception {
        this.mvc.perform(post("/").param("operand1","1100").param("operator","|").param("operand2","1010"))//.andDo(print())
            .andExpect(status().isOk())
            .andExpect(view().name("result"))
            .andExpect(model().attribute("result", "1110"))
            .andExpect(model().attribute("operand1", "1100"));  
        }
    
    @Test
    public void postParameterInvalidOperator() throws Exception {
        this.mvc.perform(post("/").param("operand1","111").param("operator","-").param("operand2","111"))//.andDo(print())
            .andExpect(status().isOk())
            .andExpect(view().name("Error"));   
    }

    @Test
    public void postParameterAddWithLeadingZeros() throws Exception {
        // Testing that 0011 + 0001 = 100 (handles leading zero truncation)
        this.mvc.perform(post("/").param("operand1","0011").param("operator","+").param("operand2","0001"))
            .andExpect(status().isOk())
            .andExpect(view().name("result"))
            .andExpect(model().attribute("result", "100"));
    }

    @Test
    public void postParameterEmptyOperand() throws Exception {
        // Testing how the controller handles an empty string (should default to 0 or handle gracefully)
        this.mvc.perform(post("/").param("operand1","").param("operator","+").param("operand2","11"))
            .andExpect(status().isOk())
            .andExpect(model().attribute("result", "11"));
    }

    @Test
    public void postParameterLargeBinary() throws Exception {
        // Stress testing larger bit strings for overflow or logic errors
        this.mvc.perform(post("/").param("operand1","111111").param("operator","+").param("operand2","1"))
            .andExpect(status().isOk())
            .andExpect(model().attribute("result", "1000000"));
    }

}