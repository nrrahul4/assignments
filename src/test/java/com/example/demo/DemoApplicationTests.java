package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class DemoApplicationTests {

	@Autowired
	private MockMvc mockMvc;

	//Basic functionality with common words of varying lengths
	@Test
	public void testWithCommonWords() throws Exception {
		String string = "Depricated";

		mockMvc.perform(get("/remove").param("element", string))
				.andExpect(status().isOk()).andExpect(content().string("epricate"));
	}

	//Edge cases with 0 to 3-character strings
	@Test
	public void testWithEdgeCase() throws Exception {
		String threeLengthString = "Dep";

		mockMvc.perform(get("/remove").param("element", threeLengthString))
				.andExpect(status().isOk()).andExpect(content().string("e"));
	}

	//Edge cases with 0 to 3-character strings
	@Test
	public void testWithEdgeCase404() throws Exception {
		String threeLengthString = "";

		mockMvc.perform(get("/remove").param("element", threeLengthString))
				.andExpect(status().is4xxClientError());
	}

	//Edge cases with special char
	@Test
	public void testWithEdgeCaseSpecialChar() throws Exception {
		String encodedInput = "123%25qwerty%2B";

		mockMvc.perform(get("/remove").param("element", encodedInput))
				.andExpect(status().isOk()).andExpect(content().string("123%25qwerty%2B"));
	}
}
