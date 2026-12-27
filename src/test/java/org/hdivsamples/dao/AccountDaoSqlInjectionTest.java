package org.hdivsamples.dao;

import java.util.List;

import org.hdivsamples.bean.Account;
import org.hdivsamples.config.CoreConfig;
import org.hdivsamples.config.SpringWebMvcConfig;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.test.context.web.WebAppConfiguration;

@RunWith(SpringJUnit4ClassRunner.class)
@WebAppConfiguration
@ContextConfiguration(classes = { SpringWebMvcConfig.class, CoreConfig.class })
public class AccountDaoSqlInjectionTest {

	@Autowired
	private AccountDao accountDao;

	@Test
	public void legitimateUserFound() {
		List<Account> users = accountDao.findUsersByUsername("john");
		Assert.assertEquals(1, users.size());
	}

	@Test
	public void injectionPayloadMatchesNothing() {
		List<Account> users = accountDao.findUsersByUsername("nobody' OR '1'='1");
		Assert.assertTrue("payload must be treated as a literal username", users.isEmpty());
	}
}
