package com.ecommerce.clothing;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.ecommerce.clothing.dao.UserDao;
import com.ecommerce.clothing.model.User;
import com.ecommerce.clothing.utility.Constants.UserRole;

@SpringBootApplication
public class EcommerceClothingShopBackendApplication implements CommandLineRunner {

	private final Logger LOG = LoggerFactory.getLogger(EcommerceClothingShopBackendApplication.class);

	@Autowired
	private UserDao userDao;

	@Autowired
	private PasswordEncoder passwordEncoder;

	public static void main(String[] args) {
		SpringApplication.run(EcommerceClothingShopBackendApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

		User admin = this.userDao.findByEmailIdAndRole("demo.admin@demo.com", UserRole.ROLE_ADMIN.value());

		if (admin == null) {

			LOG.info("Admin not found in system, so adding default admin");

			User user = new User();
			user.setEmailId("demo.admin@demo.com");
			user.setPassword(passwordEncoder.encode("123456"));
			user.setRole(UserRole.ROLE_ADMIN.value());

			this.userDao.save(user);

		}

	}

}
