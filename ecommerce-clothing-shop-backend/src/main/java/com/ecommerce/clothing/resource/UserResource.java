package com.ecommerce.clothing.resource;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import com.ecommerce.clothing.dao.AddressDao;
import com.ecommerce.clothing.dao.OtpVerificationDao;
import com.ecommerce.clothing.dao.UserDao;
import com.ecommerce.clothing.dto.AddUserRequest;
import com.ecommerce.clothing.dto.UserLoginRequest;
import com.ecommerce.clothing.dto.UserResponse;
import com.ecommerce.clothing.dto.UserVerifyRegisterRequest;
import com.ecommerce.clothing.model.Address;
import com.ecommerce.clothing.model.DeliveryAddress;
import com.ecommerce.clothing.model.OtpVerification;
import com.ecommerce.clothing.model.User;
import com.ecommerce.clothing.service.DeliveryAddressService;
import com.ecommerce.clothing.service.EmailService;
import com.ecommerce.clothing.utility.Constants.ProductStatus;
import com.ecommerce.clothing.utility.Helper;
import com.ecommerce.clothing.utility.JwtUtils;

import jakarta.transaction.Transactional;

@Component
@Transactional
public class UserResource {

	@Autowired
	private UserDao userDao;

	@Autowired
	private AddressDao addressDao;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Autowired
	private AuthenticationManager authenticationManager;

	@Autowired
	private JwtUtils jwtUtils;

	@Autowired
	private EmailService emailService;

	@Autowired
	private OtpVerificationDao otpVerificationDao;
	
	@Autowired
	private DeliveryAddressService deliveryAddressService;
	
//	public ResponseEntity<UserResponse> registerUser(AddUserRequest userRequest) {
//		UserResponse response = new UserResponse();
//
//		if (userRequest == null) {
//			response.setResponseMessage("bad request - missing request");
//			response.setSuccess(false);
//
//			return new ResponseEntity<UserResponse>(response, HttpStatus.BAD_REQUEST);
//		}
//
//		if (!AddUserRequest.validate(userRequest)) {
//			response.setResponseMessage("bad request - missing input");
//			response.setSuccess(false);
//
//			return new ResponseEntity<UserResponse>(response, HttpStatus.BAD_REQUEST);
//		}
//
//		if (userRequest.getPhoneNo().length() != 10) {
//			response.setResponseMessage("Enter Valid Mobile No");
//			response.setSuccess(false);
//
//			return new ResponseEntity<UserResponse>(response, HttpStatus.BAD_REQUEST);
//		}
//
//		Address address = new Address();
//		address.setCity(userRequest.getCity());
//		address.setPincode(userRequest.getPincode());
//		address.setStreet(userRequest.getStreet());
//
//		Address addAddress = addressDao.save(address);
//
//		if (addAddress == null) {
//			response.setResponseMessage("Failed to register User");
//			response.setSuccess(false);
//
//			return new ResponseEntity<UserResponse>(response, HttpStatus.INTERNAL_SERVER_ERROR);
//		}
//
//		User user = new User();
//		user.setAddress(addAddress);
//		user.setEmailId(userRequest.getEmailId());
//		user.setFirstName(userRequest.getFirstName());
//		user.setLastName(userRequest.getLastName());
//		user.setPhoneNo(userRequest.getPhoneNo());
//		user.setPassword(passwordEncoder.encode(userRequest.getPassword()));
//		user.setRole(userRequest.getRole());
//		User addUser = userDao.save(user);
//
//		if (addUser == null) {
//			throw new UserSaveFailedException("Failed to register the User");
//		}
//
//		response.setUsers(Arrays.asList(addUser));
//		response.setResponseMessage("User Registered Successful");
//		response.setSuccess(true);
//
//		return new ResponseEntity<UserResponse>(response, HttpStatus.OK);
//	}
	
	public ResponseEntity<UserResponse> registerUser(AddUserRequest userRequest) {
		UserResponse response = new UserResponse();

		if (userRequest == null) {
			response.setResponseMessage("bad request - missing request");
			response.setSuccess(false);

			return new ResponseEntity<UserResponse>(response, HttpStatus.BAD_REQUEST);
		}

		if (!AddUserRequest.validate(userRequest)) {
			response.setResponseMessage("bad request - missing input");
			response.setSuccess(false);

			return new ResponseEntity<UserResponse>(response, HttpStatus.BAD_REQUEST);
		}

		if (userRequest.getPhoneNo().length() != 10) {
			response.setResponseMessage("Enter Valid Mobile No");
			response.setSuccess(false);

			return new ResponseEntity<UserResponse>(response, HttpStatus.BAD_REQUEST);
		}

		Address address = new Address();
		address.setCity(userRequest.getCity());
		address.setPincode(userRequest.getPincode());
		address.setStreet(userRequest.getStreet());

		Address addAddress = addressDao.save(address);

		if (addAddress == null) {
			response.setResponseMessage("Failed to register User");
			response.setSuccess(false);

			return new ResponseEntity<UserResponse>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}

		User user = new User();
		user.setAddress(addAddress);
		user.setEmailId(userRequest.getEmailId());
		user.setFirstName(userRequest.getFirstName());
		user.setLastName(userRequest.getLastName());
		user.setPhoneNo(userRequest.getPhoneNo());
		user.setPassword(passwordEncoder.encode(userRequest.getPassword()));
		user.setRole(userRequest.getRole());
//		User addUser = userDao.save(user);

		String otp = Helper.generateOTP();
		System.out.println("SENT OTP: " + otp);

		OtpVerification otpVerification = new OtpVerification();
		otpVerification.setEmailId(userRequest.getEmailId());
		otpVerification.setOtp(otp);
		otpVerification.setRole(userRequest.getRole());

		otpVerificationDao.save(otpVerification);

		String toEmail = userRequest.getEmailId();
		String subject = "E-commerce Clothing Shopping - Verify Your Email Address for User Registration";
		String message = "User Registration OTP for Ecommerce Clothing: " + otp + ". Please keep it confidential.";

		System.out.println(subject);
		System.out.println(message);

		try {
			this.emailService.sendEmail(toEmail, subject, message);
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

		response.setUsers(Arrays.asList(user));
		response.setResponseMessage("An OTP has been sent to your email. Please verify.");

		response.setSuccess(true);

		return new ResponseEntity<UserResponse>(response, HttpStatus.OK);
	}

	public ResponseEntity<UserResponse> loginUser(UserLoginRequest loginRequest) {
		UserResponse response = new UserResponse();

		if (loginRequest == null) {
			response.setResponseMessage("bad request - missing request");
			response.setSuccess(false);

			return new ResponseEntity<UserResponse>(response, HttpStatus.BAD_REQUEST);
		}

		if (!UserLoginRequest.validateLoginRequest(loginRequest)) {
			response.setResponseMessage("bad request - missing input");
			response.setSuccess(false);

			return new ResponseEntity<UserResponse>(response, HttpStatus.BAD_REQUEST);
		}

		User user = null;
		String jwtToken = null;

		List<GrantedAuthority> authorities = Arrays.asList(new SimpleGrantedAuthority(loginRequest.getRole()));

		try {
			authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequest.getEmailId(),
					loginRequest.getPassword(), authorities));
		} catch (Exception ex) {
			response.setResponseMessage("Invalid email or password.");
			response.setSuccess(false);
			return new ResponseEntity<UserResponse>(response, HttpStatus.BAD_REQUEST);
		}

		jwtToken = jwtUtils.generateToken(loginRequest.getEmailId());

		user = this.userDao.findByEmailIdAndRole(loginRequest.getEmailId(), loginRequest.getRole());

		// user is authenticated
		if (jwtToken != null) {
			response.setJwtToken(jwtToken);
			response.setUsers(Arrays.asList(user));
			response.setResponseMessage("Logged in Successful");
			response.setSuccess(true);

			return new ResponseEntity<UserResponse>(response, HttpStatus.OK);
		}

		else {
			response.setResponseMessage("Failed to login");
			response.setSuccess(false);
			return new ResponseEntity<UserResponse>(response, HttpStatus.BAD_REQUEST);
		}

	}

	public ResponseEntity<UserResponse> getAllDeliveryPersons() {
		UserResponse response = new UserResponse();

		List<User> deliveryPersons = this.userDao.findByRole("Delivery");

		if (CollectionUtils.isEmpty(deliveryPersons)) {
			response.setResponseMessage("No Delivery Person Found");
			response.setSuccess(false);

			return new ResponseEntity<UserResponse>(response, HttpStatus.OK);
		}

		response.setUsers(deliveryPersons);
		response.setResponseMessage("Delivery Persons Fected Success!!!");
		response.setSuccess(true);

		return new ResponseEntity<UserResponse>(response, HttpStatus.OK);
	}

	public ResponseEntity<UserResponse> getAllSuppliers() {
		UserResponse response = new UserResponse();

		List<User> suppliers = this.userDao.findByRole("Supplier");

		if (CollectionUtils.isEmpty(suppliers)) {
			response.setResponseMessage("No Suppliers found!!!");
			response.setSuccess(false);

			return new ResponseEntity<UserResponse>(response, HttpStatus.OK);
		}

		response.setUsers(suppliers);
		response.setResponseMessage("Suppliers Fected Success!!!");
		response.setSuccess(true);

		return new ResponseEntity<UserResponse>(response, HttpStatus.OK);
	}

	public ResponseEntity<UserResponse> getUsersByRole(String role) {

		UserResponse response = new UserResponse();

		if (role == null) {
			response.setResponseMessage("missing role");
			response.setSuccess(false);
			return new ResponseEntity<UserResponse>(response, HttpStatus.BAD_REQUEST);
		}

		List<User> users = new ArrayList<>();

		users = this.userDao.findByRole(role);

		if (users.isEmpty()) {
			response.setResponseMessage("No Users Found");
			response.setSuccess(false);
			return new ResponseEntity<UserResponse>(response, HttpStatus.OK);
		}

		response.setUsers(users);
		response.setResponseMessage("User Fetched Successfully");
		response.setSuccess(true);

		return new ResponseEntity<UserResponse>(response, HttpStatus.OK);
	}
	
	public ResponseEntity<UserResponse> forgetPassword(UserLoginRequest request) {
		UserResponse response = new UserResponse();

		if (request == null) {
			response.setResponseMessage("bad request - missing request");
			response.setSuccess(false);

			return new ResponseEntity<UserResponse>(response, HttpStatus.BAD_REQUEST);
		}

		if (!UserLoginRequest.validateForgetRequest(request)) {
			response.setResponseMessage("bad request - missing input");
			response.setSuccess(false);

			return new ResponseEntity<UserResponse>(response, HttpStatus.BAD_REQUEST);
		}

		User existingCustomer = this.userDao.findByEmailIdAndRole(request.getEmailId(), "Customer");

		if (existingCustomer == null) {
			response.setResponseMessage("User with this email id, Not Exist!!!");
			response.setSuccess(false);

			return new ResponseEntity<UserResponse>(response, HttpStatus.BAD_REQUEST);
		}

		String otp = Helper.generateOTP();
		System.out.println("SENT OTP: " + otp);

		OtpVerification otpVerification = new OtpVerification();
		otpVerification.setEmailId(request.getEmailId());
		otpVerification.setOtp(otp);
		otpVerification.setRole(existingCustomer.getRole());

		otpVerificationDao.save(otpVerification);

		String toEmail = request.getEmailId();
		String subject = "E-commerce Clothing - Verify OTP for Forget Password";
		String message = "Forget Password Verificatoion OTP for Ecommerce Clothing: " + otp + ". Please keep it confidential.";

		System.out.println(subject);
		System.out.println(message);

		try {
			this.emailService.sendEmail(toEmail, subject, message);
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

//		User forgetPassUser = new User();
//		existingCustomer.setId(existingCustomer.getId());
		existingCustomer.setPassword(passwordEncoder.encode(request.getNewPassword()));
		existingCustomer.setEmailId(request.getEmailId());
		existingCustomer.setRole(existingCustomer.getRole());
		
		response.setUsers(Arrays.asList(existingCustomer));

		response.setResponseMessage("An OTP has been sent to your email. Please verify.");
		response.setSuccess(true);

		return new ResponseEntity<UserResponse>(response, HttpStatus.OK);
	}

	public ResponseEntity<?> verifyAndRegister(UserVerifyRegisterRequest request) {
		UserResponse response = new UserResponse();

		List<OtpVerification> otpVerifications = this.otpVerificationDao
				.findByEmailIdAndRoleOrderByIdDesc(request.getUser().getEmailId(), request.getUser().getRole());

		if (CollectionUtils.isEmpty(otpVerifications)) {
			response.setResponseMessage("Failed to Verify the OTP!!!");
			response.setSuccess(false);

			return new ResponseEntity<UserResponse>(response, HttpStatus.OK);
		}

		OtpVerification otpVerification = otpVerifications.get(0);

		User customer = request.getUser();
		
		if (otpVerification.getOtp().equals(request.getOtp())) {
			customer.setPassword(request.getUser().getPassword());
			this.userDao.save(customer);

			this.otpVerificationDao.delete(otpVerification);

			response.setResponseMessage("User Registered Successful!!!");
			response.setSuccess(true);

			return new ResponseEntity<UserResponse>(response, HttpStatus.OK);
		}

		else {
			this.otpVerificationDao.delete(otpVerification);
			response.setResponseMessage("OTP Verification Failed!!!");
			response.setSuccess(false);

			return new ResponseEntity<UserResponse>(response, HttpStatus.OK);
		}
	}

	public ResponseEntity<?> verifyAndChangePassword(UserVerifyRegisterRequest request) {
		UserResponse response = new UserResponse();

		List<OtpVerification> otpVerifications = this.otpVerificationDao
				.findByEmailIdAndRoleOrderByIdDesc(request.getUser().getEmailId(), request.getUser().getRole());

		if (CollectionUtils.isEmpty(otpVerifications)) {
			response.setResponseMessage("Failed to Verify the OTP!!!");
			response.setSuccess(false);

			return new ResponseEntity<UserResponse>(response, HttpStatus.OK);
		}

		OtpVerification otpVerification = otpVerifications.get(0);

		if (otpVerification.getOtp().equals(request.getOtp())) {
			
			Optional<User> optional = this.userDao.findById(request.getUser().getId());
			
			User user = null;
			
			if(optional.isPresent()) {
				user = optional.get();
			}
		
			if(user == null) {
				response.setResponseMessage("OTP Verification Failed!!!");
				response.setSuccess(false);

				return new ResponseEntity<UserResponse>(response, HttpStatus.BAD_REQUEST);
			}
			
			user.setPassword(request.getUser().getPassword());
			
			this.userDao.save(user);

			this.otpVerificationDao.delete(otpVerification);

			response.setResponseMessage("Password Changed Successful!!!");
			response.setSuccess(true);

			return new ResponseEntity<UserResponse>(response, HttpStatus.OK);
		}

		else {
			this.otpVerificationDao.delete(otpVerification);
			response.setResponseMessage("OTP Verification Failed!!!");
			response.setSuccess(false);

			return new ResponseEntity<UserResponse>(response, HttpStatus.OK);
		}
	}
	
	public ResponseEntity<UserResponse> addCustomerDeliveryAddress(DeliveryAddress address) {

		UserResponse response = new UserResponse();

		if (address == null || address.getCustomerId() == 0) {
			response.setResponseMessage("missing input!!!");
			response.setSuccess(false);
			return new ResponseEntity<UserResponse>(response, HttpStatus.BAD_REQUEST);
		}

		User customer = this.userDao.findById(address.getCustomerId()).orElse(null);

		if (customer == null) {
			response.setResponseMessage("customer not found!!!");
			response.setSuccess(false);
			return new ResponseEntity<UserResponse>(response, HttpStatus.BAD_REQUEST);
		}

		address.setUser(customer);
		address.setStatus(ProductStatus.ACTIVE.value());

		DeliveryAddress adddedAddress = this.deliveryAddressService.add(address);

		// deactivating the seller
		if (adddedAddress == null) {
			response.setResponseMessage("Failed to add the address");
			response.setSuccess(false);
			return new ResponseEntity<UserResponse>(response, HttpStatus.BAD_REQUEST);
		}

		User updatedCustomer = this.userDao.findById(address.getCustomerId()).orElse(null);

		response.setUsers(Arrays.asList(updatedCustomer));
		response.setResponseMessage("Delivery Address added successful!!!");
		response.setSuccess(true);

		return new ResponseEntity<UserResponse>(response, HttpStatus.OK);

	}

	public ResponseEntity<UserResponse> getDeliveryAddress(int addressId) {

		UserResponse response = new UserResponse();

		if (addressId == 0) {
			response.setResponseMessage("missing input!!!");
			response.setSuccess(false);
			return new ResponseEntity<UserResponse>(response, HttpStatus.BAD_REQUEST);
		}

		DeliveryAddress deliveryAddress = this.deliveryAddressService.getById(addressId);

		// deactivating the seller
		if (deliveryAddress == null) {
			response.setResponseMessage("Failed to delete the address");
			response.setSuccess(false);
			return new ResponseEntity<UserResponse>(response, HttpStatus.BAD_REQUEST);
		}

		deliveryAddress.setStatus(ProductStatus.DEACTIVATED.value());

		this.deliveryAddressService.add(deliveryAddress);

		User updatedCustomer = this.userDao.findById(deliveryAddress.getUser().getId()).orElse(null);

		response.setUsers(Arrays.asList(updatedCustomer));
		response.setResponseMessage("Delivery Address Deleted successful!!!");
		response.setSuccess(true);

		return new ResponseEntity<UserResponse>(response, HttpStatus.OK);

	}


}
