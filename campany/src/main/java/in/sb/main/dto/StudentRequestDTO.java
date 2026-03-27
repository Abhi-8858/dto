package in.sb.main.dto;
import java.time.LocalDate;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class StudentRequestDTO {
      private LocalDate dob;
	 public LocalDate getDob() {
		return dob;
	}

	  public void setDob(LocalDate dob) {
		  this.dob = dob;
	  }

	 @NotBlank(message = "Name is required")
	    private String name;

	    @Email(message = "Invalid email")
	    private String email;

	    @Size(min = 10, max = 10, message = "Phone must be 10 digits")
	    private String phone;

	    @NotBlank(message = "Address is required")
	    private String address;

	    @Size(min = 4, message = "Password must be at least 4 characters")
	    private String password;
	 // getters setters
		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		public String getEmail() {
			return email;
		}

		public void setEmail(String email) {
			this.email = email;
		}

		public String getPhone() {
			return phone;
		}

		public void setPhone(String phone) {
			this.phone = phone;
		}

		public String getAddress() {
			return address;
		}

		public void setAddress(String address) {
			this.address = address;
		}

		public String getPassword() {
			return password;
		}

		public void setPassword(String password) {
			this.password = password;
		}

    
	    
}