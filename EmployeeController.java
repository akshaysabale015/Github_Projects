package abc;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tcs.service.EmployeeService;

@RestController
public class EmployeeController {
	
	@Autowired
	private EmployeeService es;
	
	@GetMapping("msg")
	public String hello() {
		return es.hello();
	}
	
	@GetMapping(accept/{msg})
	

}
