package mss301.edu.vn.configs;

import mss301.edu.vn.pojos.Account;
import mss301.edu.vn.pojos.Role;
import mss301.edu.vn.repositories.AccountRepository;
import mss301.edu.vn.repositories.RoleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {
    private final AccountRepository accountRepository;
    private final RoleRepository roleRepository;

    public DataInitializer(AccountRepository accountRepository, RoleRepository roleRepository) {
        this.accountRepository = accountRepository;
        this.roleRepository = roleRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if(roleRepository.count() > 0 || accountRepository.count() > 0) {
            System.out.println("Data already exists, skipping initialization.");
            return;
        }
        Role adminRole = new Role();
        adminRole.setRoleName("ADMIN");
        roleRepository.save(adminRole);

        Role userRole = new Role();
        userRole.setRoleName("USER");
        roleRepository.save(userRole);

        Account admin = new Account();
        admin.setAccountName("admin");
        admin.setEmail("admin@example.com");
        admin.setPassword("admin123");
        admin.setRole(adminRole);
        accountRepository.save(admin);

        Account user = new Account();
        user.setAccountName("user");
        user.setEmail("user@example.com");
        user.setPassword("user123");
        user.setRole(userRole);
        accountRepository.save(user);

        System.out.println("Data initialized successfully.");


    }

}
