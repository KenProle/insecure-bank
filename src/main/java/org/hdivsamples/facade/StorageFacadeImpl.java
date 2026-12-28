package org.hdivsamples.facade;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

import org.springframework.stereotype.Service;

@Service
public class StorageFacadeImpl implements StorageFacade {

	private final String url = avatarsPath();

	private String avatarsPath() {
		java.net.URL avatars = this.getClass().getClassLoader().getResource("avatars");
		if (avatars != null) {
			return avatars.getPath() + "/";
		}
		return this.getClass().getClassLoader().getResource("").getPath() + "/avatars/";
	}

	private File resolve(final String fileName) {
		try {
			File base = new File(url).getCanonicalFile();
			File file = new File(base, fileName).getCanonicalFile();
			if (!file.getPath().startsWith(base.getPath() + File.separator)) {
				throw new IllegalArgumentException("Invalid file name");
			}
			return file;
		}
		catch (IOException e) {
			throw new IllegalArgumentException("Invalid file name", e);
		}
	}

	@Override
	public boolean exists(final String fileName) {
		try {
			return resolve(fileName).exists();
		}
		catch (IllegalArgumentException e) {
			return false;
		}
	}

	@Override
	public File load(final String fileName) {
		return resolve(fileName);
	}

	@Override
	public void save(final InputStream inputStream, final String name) throws IOException {
		File file = resolve(name);
		Files.copy(inputStream, file.toPath(), StandardCopyOption.REPLACE_EXISTING);
	}
}
