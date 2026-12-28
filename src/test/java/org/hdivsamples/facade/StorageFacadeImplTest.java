package org.hdivsamples.facade;

import java.io.File;

import org.junit.Assert;
import org.junit.Test;

public class StorageFacadeImplTest {

	@Test
	public void existsRejectsTraversal() {
		StorageFacadeImpl facade = new StorageFacadeImpl();
		Assert.assertTrue(facade.exists("avatar.png"));
		Assert.assertFalse(facade.exists("../creditCards/visa.png"));
	}

	@Test
	public void loadDoesNotEscapeAvatarsDir() throws Exception {
		StorageFacadeImpl facade = new StorageFacadeImpl();
		File base = facade.load("avatar.png").getCanonicalFile().getParentFile();
		File loaded = null;
		try {
			loaded = facade.load("../creditCards/visa.png");
		}
		catch (RuntimeException e) {
			return;
		}
		Assert.assertTrue(loaded.getCanonicalPath().startsWith(base.getCanonicalPath() + File.separator));
	}
}
