package org.hdivsamples.controllers;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

import org.hdivsamples.config.CoreConfig;
import org.hdivsamples.config.SpringWebMvcConfig;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.test.context.web.WebAppConfiguration;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

@RunWith(SpringJUnit4ClassRunner.class)
@WebAppConfiguration
@ContextConfiguration(classes = { SpringWebMvcConfig.class, CoreConfig.class })
public class DashboardControllerSsrfTest {

	@Autowired
	WebApplicationContext wac;

	private MockMvc mockMvc;

	@Before
	public void setup() {
		mockMvc = MockMvcBuilders.webAppContextSetup(wac).build();
	}

	@Test
	public void arbitraryUrlIsNotFetched() throws Exception {
		File f = File.createTempFile("ssrfsecret", ".txt");
		f.deleteOnExit();
		Files.write(f.toPath(), "TOP-SECRET-CONTENT".getBytes(StandardCharsets.UTF_8));

		String body = "";
		try {
			MvcResult r = mockMvc.perform(get("/dashboard/userDetail/creditCardImage").param("url", f.toURI().toURL().toString()))
					.andReturn();
			body = r.getResponse().getContentAsString();
		}
		catch (Exception e) {
			// rejecting by exception is also safe
		}
		Assert.assertFalse("arbitrary URL content was returned", body.contains("TOP-SECRET-CONTENT"));
	}
}
