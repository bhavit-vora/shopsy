package com.myProject.shopsy.data;

import com.myProject.shopsy.model.User;
import com.myProject.shopsy.model.Role;
import com.myProject.shopsy.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Set;

@Transactional
@Component
@RequiredArgsConstructor
public class DataInitializer implements ApplicationListener<ApplicationReadyEvent> {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;


    @Override
    public void onApplicationEvent(ApplicationReadyEvent event) {
        Set<String> roles = Set.of("ROLE_ADMIN", "ROLE_USER");
        createDefaultRolesIfNotExists(roles);
        createDefaultUsers();
        createDefaultAdmin();
    }

    private void createDefaultUsers() {
        Role userRole = (Role) roleRepository.findByName("ROLE_USER").get();
        for(int i = 1; i <= 5; i++) {
            String email = "user" + i + "@email.com";
            if (!userRepository.existsByEmail(email)) {
                var user = new User();
                user.setFirstName("User" + i);
                user.setLastName("Test" + i);
                user.setEmail(email);
                user.setPassword(passwordEncoder.encode("123456"));
                user.setRoles(Set.of(userRole));
                userRepository.save(user);
                System.out.println("Created default user: " + i);
            }
        }
    }

    private void createDefaultAdmin() {
        Role adminRole = (Role) roleRepository.findByName("ROLE_ADMIN").get();

        for(int i = 1; i <= 2; i++) {
            String email = "admin" + i + "@email.com";
            if (!userRepository.existsByEmail(email)) {
                var user = new User();
                user.setFirstName("Admin" + i);
                user.setLastName("TheBoss" + i);
                user.setEmail(email);
                user.setPassword(passwordEncoder.encode("123456"));
                user.setRoles(Set.of(adminRole));
                userRepository.save(user);
                System.out.println("Created default user: " + i);
            }
        }
    }

    private void createDefaultRolesIfNotExists(Set<String> roles) {
        roles.stream()
                .filter(role -> roleRepository.findByName(role).isEmpty())
                .map(Role::new).forEach(roleRepository::save);
    }
}
